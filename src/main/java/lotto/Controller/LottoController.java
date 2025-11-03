package lotto.Controller;

import java.util.List;
import lotto.Model.Lotto;
import lotto.Model.Lottos;
import lotto.Model.Rank;
import lotto.Model.WinningLotto;
import lotto.Utils.ErrorMessages;
import lotto.Utils.InputParser;
import lotto.Utils.InputValidator;
import lotto.View.ConsoleView;
import static lotto.Constant.LottoConstant.*;

public class LottoController {
    private final ConsoleView view;
    private final InputParser parser;
    private final InputValidator validator;

    private final String LINE_SEPERATOR = System.lineSeparator();
    private final String COMMA_SEPERATOR = ",";
    private final String lottoPrompt = "구입금액을 입력해 주세요.";
    private final String winningNumberPrompt = LINE_SEPERATOR + "당첨 번호를 입력해 주세요.";
    private final String bonusNumberPrompt = "보너스 번호를 입력해 주세요.";
    private final String resultMessage = "당첨 통계" + LINE_SEPERATOR + "---";

    private int money;
    private Lottos lottos;
    private List<Integer> winningNumbers;
    private int bonusNumber;
    private WinningLotto winningLotto;

    public LottoController(
        ConsoleView view,
        InputParser parser,
        InputValidator validator
    ) {
        this.view = view;
        this.parser = parser;
        this.validator = validator;
    }

    private void retryOnError(Runnable func) {
        try {
            func.run();
        } catch (IllegalArgumentException e) {
            view.printError(e.getMessage());
            retryOnError(func);
        }
    }

    private void getMoneyInput() {
        String moneyInput = view.printAndGetInput(lottoPrompt);
        isDivisibleByLottoPrice(moneyInput);
        this.money = parser.parseInt(moneyInput);
    }

    private void isDivisibleByLottoPrice(String money) {
        validator.validatePositiveInt(money);
        if (Integer.parseInt(money) % LOTTO_PRICE.getValue() != 0) {
            throw new IllegalArgumentException(ErrorMessages.INVALID_PURCHASE_AMOUNT);
        }
    }

    private Lottos exchangeMoneyToLottos(int money) {
        int lottoCount = calculateLottoCount(money);

        return new Lottos(lottoCount);
    }

    private int calculateLottoCount(int money) {
        return money / LOTTO_PRICE.getValue();
    }

    private void printPurchasedLottos(Lottos lottos) {
        view.printText( LINE_SEPERATOR +
            String.format("%d개를 구매했습니다." + LINE_SEPERATOR, lottos.getLottos().size())
        );
        for (Lotto lotto : lottos.getLottos()) {
            printLottoNumbers(lotto);
        }
    }

    private void printLottoNumbers(Lotto lotto) {
        view.printText(lotto.getNumbers().toString() + LINE_SEPERATOR);
    }

    private void getWinningLottoInput() {
        String winningNumbersInput = view.printAndGetInput(winningNumberPrompt);
        validator.validateMultiplePositiveInt(winningNumbersInput, COMMA_SEPERATOR);

        this.winningNumbers = parser.parseMultipleInt(
            winningNumbersInput, COMMA_SEPERATOR);
    }

    private void getBonusNumberInput() {
        String bonusNumberInput = view.printAndGetInput(LINE_SEPERATOR + bonusNumberPrompt);
        validator.validatePositiveInt(bonusNumberInput);

        this.bonusNumber = parser.parseInt(bonusNumberInput);
    }

    private void createWinningLotto() {
        this.winningLotto = new WinningLotto(
            this.winningNumbers, this.bonusNumber);
    }

    private void printLottoResult() {
        view.printText(LINE_SEPERATOR + resultMessage);
        printLottoRanks();
        printLottoEarningsRate();
    }

    private void printLottoRanks() {
        lottos.getRanks(
            winningNumbers,
            bonusNumber
        ).forEach((rank, count) -> {
            if (rank == Rank.MISS) {
                return;
            }
            String rankMessage = generateRankMessage(rank, count);
            view.printText(LINE_SEPERATOR + rankMessage);
        });
    }

    private String generateRankMessage(Rank rank, int count) {
        return String.format(
            "%s개 일치%s (%s원) - %d개",
            rank.getMatchCount(),
            rank.getMatchBonus() ? ", 보너스 볼 일치" : "",
            rank.getPrizeMoneyFormatted(),
            count
        );
    }

    private void printLottoEarningsRate() {
        double earningsRate = lottos.getEarningRate(
            lottos.getRanks(
                winningNumbers,
                bonusNumber
            ));
        String earningsRateMessage = String.format(
            "총 수익률은 %.1f%%입니다.", earningsRate);
        view.printText(LINE_SEPERATOR + earningsRateMessage);
    }

    public void run() {
        retryOnError(this::getMoneyInput);

        retryOnError(() -> {
            this.lottos = exchangeMoneyToLottos(this.money);
        });

        printPurchasedLottos(this.lottos);

        retryOnError(() -> {
            getWinningLottoInput();
            getBonusNumberInput();
            createWinningLotto();
        });

        printLottoResult();
    }
}
