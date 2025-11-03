package lotto.controller;

import lotto.model.Lotto;
import lotto.model.LottoRank;
import lotto.service.*; // 필요한 서비스 임포트
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.ArrayList; // List로 변경 권장
import java.util.List;
import java.util.Map;

public class LottoController {

    private final InputView inputView;
    private final OutputView outputView;
    private final InputValidator inputValidator;
    private final LottoValidator lottoValidator;
    private final BonusNumberValidator bonusNumberValidator;
    private final CalculateRank calculateRank;

    public LottoController() {
        this.inputView = new InputView();
        this.outputView = new OutputView();
        this.inputValidator = new InputValidator();
        this.lottoValidator = new LottoValidator();
        this.bonusNumberValidator = new BonusNumberValidator();
        this.calculateRank = new CalculateRank();
    }

    public void runLotto() {
        int money = getPurchaseAmount();
        int count = money / 1000;
        List<Lotto> lottos = purchaseLottos(count);
        printPurchaseResult(count, lottos);

        Lotto winningLotto = getWinningLotto();
        int bonusNumber = getBonusNumber(winningLotto);

        List<LottoRank> ranks = calculateRank.matchLotto(new ArrayList<>(lottos), winningLotto, bonusNumber);
        long totalPrize = calculateRank.calculateLottoReturn(ranks);
        double profitRate = calculateRank.calculateReturnRate(totalPrize, money);
        Map<LottoRank, Long> stats = calculateRank.calculateStats(ranks);

        outputView.printStatistics(stats, profitRate);
    }

    private int getPurchaseAmount() {
        while (true) {
            try {
                inputView.printInputMoney();
                String inputValue = inputView.getMoney();
                int money = inputValidator.parseNumber(inputValue);
                inputValidator.isMinus(money);
                inputValidator.validateAmountUnit(money);
                return money;
            } catch (IllegalArgumentException e) {
                outputView.printError(e.getMessage());
            }
        }
    }

    private List<Lotto> purchaseLottos(int count) {
        List<Lotto> lottos = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            lottos.add(LottoGenerator.generateLotto()); // (LottoGenerator의 generateLotto가 static이 아니라고 가정)
        }
        return lottos;
    }

    private void printPurchaseResult(int count, List<Lotto> lottos) {
        outputView.printAmount(count);
        outputView.printLottos(new ArrayList<>(lottos)); // (OutputView가 ArrayList를 받는다면)
    }

    private Lotto getWinningLotto() {
        while (true) {
            try {
                inputView.printInputLottoNumber();
                String winningInput = inputView.getLottoNumber();
                List<Integer> numbers = lottoValidator.validateLottoNumber(winningInput);
                return new Lotto(numbers);
            } catch (IllegalArgumentException e) {
                outputView.printError(e.getMessage());
            }
        }
    }

    private int getBonusNumber(Lotto winningLotto) {
        while (true) {
            try {
                inputView.printInputBonusNumber();
                String bonusInput = inputView.getBonusNumber();
                return bonusNumberValidator.validateBonusNumber(bonusInput, winningLotto);
            } catch (IllegalArgumentException e) {
                outputView.printError(e.getMessage());
            }
        }
    }
}