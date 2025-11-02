package lotto.controller;

import java.util.Arrays;
import java.util.List;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import lotto.domain.AnswerLotto;
import lotto.domain.Lotto;
import lotto.domain.LottoMachine;
import lotto.domain.LottoResult;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoController {
    private final InputView inputView;
    private final OutputView outputView;
    private final LottoMachine lottoMachine;

    public LottoController(InputView inputView, OutputView outputView, LottoMachine lottoMachine) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.lottoMachine = lottoMachine;
    }

    public void run() {
        int purchaseAmount = getPurchaseAmount();
        List<Lotto> lottoList = lottoMachine.issueLottoList(purchaseAmount);
        outputView.printLottoList(lottoList);

        AnswerLotto answerLotto = defineWinningLotto();

        LottoResult lottoResult = new LottoResult(lottoList, answerLotto);

        outputView.printStatistics(lottoResult, purchaseAmount);
    }

    private <T> T retryOnException(Supplier<T> operation) {
        while (true) {
            try {
                return operation.get();
            } catch (IllegalArgumentException e) {
                outputView.printMessage(e.getMessage());
            }
        }
    }

    private AnswerLotto defineWinningLotto() {
        Lotto answerLotto = getWinningLotto();
        int bonusNumber = getBonusNumber();
        return new AnswerLotto(answerLotto, bonusNumber);
    }

    private Lotto getWinningLotto() {
        return retryOnException(() -> {
            String input = inputView.readWinningNumbers();
            List<Integer> numbers = parseWinningNumbers(input);
            return new Lotto(numbers);
        });
    }

    private int getBonusNumber() {
        return retryOnException(() -> {
            String input = inputView.readBonusNumber();
            return parseBonusNumber(input);
        });
    }

    public int parseBonusNumber(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 숫자여야 합니다.");
        }
    }

    private List<Integer> parseWinningNumbers(String input) {
        try {
            return Arrays.stream(input.split(","))
                    .map(String::trim)
                    .map(Integer::parseInt)
                    .collect(Collectors.toList());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 쉼표(,)를 기준으로 구분된 숫자 6개를 입력해주세요.");
        }
    }

    private int getPurchaseAmount() {
        return retryOnException(() -> {
            String inputAmount = inputView.readPurchaseAmount();
            int parsedAmount = parseAmount(inputAmount);
            lottoMachine.validate(parsedAmount);
            return parsedAmount;
        });
    }

    public int parseAmount(String inputAmount) {
        try {
            return Integer.parseInt(inputAmount);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 유효한 숫자 형식이 아닙니다.");
        }
    }
}
