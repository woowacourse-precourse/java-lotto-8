package lotto.controller;

import lotto.model.*;
import lotto.util.InputParser;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.List;

/**
 * 전체 애플리케이션의 흐름을 제어하는 클래스입니다.
 */
public class LottoController {

    private final InputView inputView;
    private final OutputView outputView;

    /**
     * View 역할을 하는 클래스를 생성합니다.
     */
    public LottoController() {
        this.inputView = new InputView();
        this.outputView = new OutputView();
    }

    /**
     * View와 Model 단위 클래스간 정보 교환을 진행합니다.
     * 구매 금액 입력, 로또 발행, 당첨 번호와 보너스 번호 입력, 결과 출력순으로 진행됩니다.
     *
     * @throws IllegalArgumentException 모든 입력의 형식 오류, 값 오류로 발생합니다.
     */
    public void run() {
        Amount validAmount = getValidAmount();
        Lottos myLottos = new Lottos(validAmount.buy());

        issueLottos(myLottos);
        printMyLottos(validAmount.buy(), myLottos);

        Lotto winningLotto = getValidWinningLotto();
        Bonus validBonus = getValidBonus(winningLotto);

        Result lottoResult = new Result(Rank.valueOf(myLottos.matchNumbersAll(winningLotto),
                myLottos.matchBonusAll(validBonus)));
        printResults(lottoResult);
    }

    /**
     * 사용자로부터 유효한 구매 금액을 입력받는 클래스입니다.
     * 유효한 구매 금액이 입력될 때까지 재시도합니다.
     * 형식 오류는 InputParser에서, 값 오류는 Amount 클래스에서 판별합니다.
     *
     * @return 유효성 검사가 완료된 Amount 객체
     * @throws IllegalArgumentException 입력이 양수인 단일 숫자로만 이루어지지 않은 경우,
     *                                  1000원 단위로 나누어떨어지지 않는 경우 발생합니다.
     */
    private Amount getValidAmount() {
        while (true) {
            try {
                String amountInput = inputView.readAmount();
                int validAmount = InputParser.getSingleInt(amountInput);
                return new Amount(validAmount);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    /**
     * 사용자로부터 유효한 당첨 로또 번호를 입력받는 클래스입니다.
     * 유효한 로또 번호가 입력될 때까지 재시도합니다.
     * 형식 오류는 InputParser에서, 값 오류는 Lotto 클래스에서 판별합니다.
     *
     * @return 유효성 검사가 완료된 Lotto 객체
     * @throws IllegalArgumentException 입력이 숫자와 쉼표로만 구성되지 않은 경우, 쉼표의 잘못된 사용이 존재하는 경우,
     *                                  6개가 아닌 로또 번호, 중복된 로또 번호, 로또 번호 범위 오류가 있는 경우 발생합니다.
     */
    private Lotto getValidWinningLotto() {
        while (true) {
            try {
                String lottoInput = inputView.readLotto();
                List<Integer> validLotto = InputParser.getMultiInt(lottoInput);
                return new Lotto(validLotto);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    /**
     * 사용자로부터 유효한 보너스 번호를 입력받는 클래스입니다.
     * 유효한 보너스 번호가 입력될 때까지 재시도합니다.
     * 형식 오류는 InputParser에서, 값 오류는 Bonus 클래스에서 판별합니다.
     *
     * @param winningLotto 당첨 로또
     * @return 유효성 검사가 완료된 Bonus 객체
     * @throws IllegalArgumentException 입력이 양수인 단일 숫자로만 이루어지지 않은 경우, 로또 번호와 중복되는 경우,
     *                                  유효하지 않은 숫자 범위에 속한 경우 발생합니다.
     */
    private Bonus getValidBonus(Lotto winningLotto) {
        while (true) {
            try {
                String bonusInput = inputView.readBonus();
                int validBonus = InputParser.getSingleInt(bonusInput);
                return new Bonus(validBonus, winningLotto);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private void issueLottos(Lottos lottos) {
        NumberGenerator randomGenerator = new RandomGenerator();
        lottos.issueLottos(randomGenerator);
    }

    private void printMyLottos(int amount, Lottos lottos) {
        outputView.printLottosHeader(amount);
        outputView.printLottos(lottos.getNumbersAll());
    }

    private void printResults(Result lottoResult) {
        outputView.printResultHeader();
        outputView.printLottosResults(Rank.getCategory(), lottoResult.getResults());
        outputView.printProfitRate(lottoResult.profitRate());
    }

}
