package lotto.controller;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.domain.Lotto;
import lotto.domain.LottoWinningNumbers;
import lotto.domain.LottoWinningStatistics;
import lotto.domain.Lottos;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import static lotto.domain.constant.LottoConfig.LOTTO_PRICE;
import static lotto.domain.constant.LottoConfig.LOTTO_SIZE;
import static lotto.domain.constant.LottoConfig.MAXIMUM_LOTTO_NUMBER;
import static lotto.domain.constant.LottoConfig.MINIMUM_LOTTO_NUMBER;
import static lotto.exception.ErrorMessage.INVALID_NUMBER_FORMAT;
import static lotto.exception.ErrorMessage.INVALID_PURCHASE_AMOUNT;
import static lotto.exception.ErrorMessage.INVALID_WINNING_NUMBER_FORMAT;

/**
 * 로또 게임 전체 흐름을 담당하는 컨트롤러.
 */
public class LottoController {

    private static final String DELIMITER = ",";

    /**
     * 로또 게임을 실행한다.
     */
    public void run() {
        int purchaseMoney = readPurchaseMoney();
        Lottos lottos = buyLottos(purchaseMoney);
        OutputView.printLottos(lottos);

        LottoWinningNumbers winningNumbers = readTotalWinningNumbers();
        LottoWinningStatistics winningStatistics = lottos.calculateWinningStatistics(winningNumbers);
        OutputView.printWinningResult(winningStatistics, purchaseMoney);
    }

    /**
     * 구입 금액을 입력받는다.
     * 잘못된 입력이 들어오면 예외 메시지를 출력하고 다시 입력받는다.
     *
     * @return 검증된 구입 금액
     */
    private int readPurchaseMoney() {
        while (true) {
            try {
                String purchaseMoneyInput = InputView.readPurchaseMoney();
                return parsePurchaseMoney(purchaseMoneyInput);
            } catch (IllegalArgumentException e) {
                OutputView.printError(e.getMessage());
            }
        }
    }

    /**
     * 입력받은 문자열을 구입 금액으로 파싱하고 검증한다.
     *
     * @param purchaseMoneyInput 입력받은 문자열
     * @return 파싱된 구입 금액
     * @throws IllegalArgumentException 숫자 형식이 아니거나 1000원 단위가 아닌 경우
     */
    private int parsePurchaseMoney(String purchaseMoneyInput) {
        int purchasedMoney = parseNumber(purchaseMoneyInput);
        validatePurchaseMoney(purchasedMoney);
        return purchasedMoney;
    }

    /**
     * 문자열을 정수로 파싱한다.
     *
     * @param purchaseMoneyInput 입력받은 문자열
     * @return 파싱된 정수
     * @throws IllegalArgumentException 숫자 형식이 아닌 경우
     */
    private int parseNumber(String purchaseMoneyInput) {
        try {
            return Integer.parseInt(purchaseMoneyInput.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(INVALID_NUMBER_FORMAT);
        }
    }

    /**
     * 구입 금액이 1000원 단위인지 검증한다.
     *
     * @param purchasedMoney 구입 금액
     * @throws IllegalArgumentException 1,000원 단위가 아닌 경우
     */
    private void validatePurchaseMoney(int purchasedMoney) {
        if (purchasedMoney % LOTTO_PRICE != 0) {
            throw new IllegalArgumentException(INVALID_PURCHASE_AMOUNT);
        }
    }

    /**
     * 구입 금액만큼 로또를 구매한다.
     *
     * @param purchasedMoney 구입 금액
     * @return 구매한 로또들
     */
    private Lottos buyLottos(int purchasedMoney) {
        int count = Lottos.calculateLottoCount(purchasedMoney);
        List<Lotto> lottos = new ArrayList<>(count);

        for (int i = 0; i < count; i++) {
            List<Integer> numbers = Randoms.pickUniqueNumbersInRange(
                MINIMUM_LOTTO_NUMBER,
                MAXIMUM_LOTTO_NUMBER,
                LOTTO_SIZE
            );
            lottos.add(Lotto.from(numbers));
        }

        return Lottos.from(lottos);
    }

    /**
     * 당첨 번호와 보너스 번호를 입력받는다.
     * 잘못된 입력이 들어오면 예외 메시지를 출력하고 다시 입력받는다.
     *
     * @return 검증된 당첨 번호
     */
    private LottoWinningNumbers readTotalWinningNumbers() {
        List<Integer> winningNumbers = readWinningNumbers();
        int bonusNumber = readBonusNumber();
        return LottoWinningNumbers.of(winningNumbers, bonusNumber);
    }

    /**
     * 당첨 번호 6개를 입력받는다.
     *
     * @return 당첨 번호 리스트
     */
    private List<Integer> readWinningNumbers() {
        while (true) {
            try {
                String winningNumbersInput = InputView.readWinningNumbers();
                return parseWinningNumbers(winningNumbersInput);
            } catch (IllegalArgumentException e) {
                OutputView.printError(e.getMessage());
            }
        }
    }

    /**
     * ',' 기호로 구분된 당첨 번호 문자열을 파싱한다.
     *
     * @param winningNumbersInput 입력받은 문자열
     * @return 파싱된 당첨 번호 리스트
     * @throws IllegalArgumentException 형식이 올바르지 않은 경우
     */
    private List<Integer> parseWinningNumbers(String winningNumbersInput) {
        try {
            return Arrays.stream(winningNumbersInput.split(DELIMITER))
                         .map(String::trim)
                         .map(Integer::parseInt)
                         .collect(Collectors.toList());
        } catch (IllegalArgumentException e) {
            throw new RuntimeException(INVALID_WINNING_NUMBER_FORMAT);
        }
    }

    /**
     * 보너스 번호를 입력받는다.
     *
     * @return 검증된 보너스 번호
     */
    private int readBonusNumber() {
        while (true) {
            try {
                String bonusNumberInput = InputView.readBonusNumbers();
                return parseNumber(bonusNumberInput);
            } catch (IllegalArgumentException e) {
                OutputView.printError(e.getMessage());
            }
        }
    }
}
