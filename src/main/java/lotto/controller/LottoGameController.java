package lotto.controller;

import lotto.domain.*;
import lotto.domain.Lotto;
import lotto.utils.LottoGenerator;
import lotto.views.InputView;
import lotto.views.OutputView;

import java.util.Arrays;
import java.util.List;

public class LottoGameController {
    private final InputView inputView = new InputView();
    private final OutputView outputView = new OutputView();
    private final LottoService lottoService = new LottoService();

    public void run() {
        int money = createMoney();
        int lottoCount = money / LottoConfig.LOTTO_PRICE;
        outputView.printLottoCount(lottoCount);

        List<lotto.domain.Lotto> lottos = LottoGenerator.createLottos(lottoCount);
        outputView.printLottos(lottos);

        Lotto winningNumbers = createWinningNumbers();
        WinningLotto winningLotto = createWinningLotto(winningNumbers);

        int totalPrize = lottoService.evaluateResults(lottos, winningLotto);
        outputView.printStatisticHeader();
        outputView.printResult(Counter.getInstance());
        outputView.printYield(totalPrize, money);
    }

    private int createMoney() {
        while (true) {
            try {
                String moneyInput = inputView.readMoneyInput();
                int money = parseInput(moneyInput);
                validateMoney(money);
                return money;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private Lotto createWinningNumbers() {
        while (true) {
            try {
                String winningNumbersInput = inputView.readWinningNumbersInput();
                return createLottoFromInput(winningNumbersInput);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private WinningLotto createWinningLotto(Lotto winningNumbers) {
        while (true) {
            try {
                String bonusNumberInput = inputView.readBonusNumberInput();
                int bonusNumber = parseInput(bonusNumberInput);
                return new WinningLotto(winningNumbers, bonusNumber);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private int parseInput(String input) {
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 숫자만 입력 가능합니다.");
        }
    }

    private void validateMoney(int money) {
        if (money < LottoConfig.LOTTO_PRICE) {
            throw new IllegalArgumentException("[ERROR] 금액이 너무 적습니다.");
        }
        if (money % LottoConfig.LOTTO_PRICE != 0) {
            throw new IllegalArgumentException("[ERROR] 로또 구입 금액은 1,000원 단위여야 합니다.");
        }
    }

    private Lotto createLottoFromInput(String input) {
        String[] tokens = splitByComma(input);
        validateTokens(tokens);

        List<Integer> numbers = Arrays.stream(tokens)
                .map(this::parseInput)
                .toList();

        return new Lotto(numbers);
    }

    private String[] splitByComma(String input) {
        if(!input.contains(",")) {
            throw new IllegalArgumentException(String.format("[ERROR] 로또 번호는 콤마(,)로 정확히 구분된 %d개의 숫자여야 합니다.", LottoConfig.LOTTO_NUMBER_COUNT));
        }
        return input.split(",");
    }

    private void validateTokens(String[] tokens) {
        if (tokens.length != LottoConfig.LOTTO_NUMBER_COUNT) {
            throw new IllegalArgumentException(String.format("[ERROR] 로또 번호는 %d개여야 합니다.", LottoConfig.LOTTO_NUMBER_COUNT));
        }
        for (String token: tokens) {
            String trimmed = token.trim();
            subValidateToken(trimmed.toCharArray());
        }
    }

    private void subValidateToken(char[] trimmedArray) {
        for (char c: trimmedArray) {
            if (c < '0' || c > '9') {
                throw new IllegalArgumentException("[ERROR] 로또 번호는 숫자와 콤마(,)만 입력 가능합니다.");
            }
        }
    }
}