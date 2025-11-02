package lotto.controller;

import lotto.domain.draw.Rank;
import lotto.domain.draw.WinningLotto;
import lotto.domain.generator.RandomNumberGenerator;
import lotto.domain.service.LottoMachine;
import lotto.domain.service.LottoResult;
import lotto.domain.ticket.Lottos;
import lotto.validation.Validator;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class LottoController {

    private final InputView inputView;
    private final OutputView outputView;
    private final Validator validator;

    public LottoController(InputView inputView, OutputView outputView, Validator validator) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.validator = validator;
    }

    public void run() {
        while (true) {
            try {
                int purchaseAmount = readPurchaseAmount();
                LottoMachine machine = new LottoMachine(new RandomNumberGenerator());
                Lottos lottos = machine.purchase(purchaseAmount);
                outputView.printPurchasedLottos(lottos);

                WinningLotto winningLotto = readWinningLotto();

                List<Rank> ranks = lottos.tickets().stream()
                        .map(lotto -> winningLotto.match(lotto.getNumbers()))
                        .collect(Collectors.toList());

                LottoResult result = new LottoResult(ranks);
                outputView.printResult(result, purchaseAmount);
                break; // 정상 종료
            } catch (IllegalArgumentException e) {
                outputView.printError(e.getMessage());
            }
        }
    }

    private int readPurchaseAmount() {
        String input = inputView.readPurchaseAmount();
        validator.validatePurchaseAmount(input);
        return Integer.parseInt(input);
    }

    private WinningLotto readWinningLotto() {
        String winningNumbersInput = inputView.readWinningNumbers();

        List<Integer> winningNumbers = Arrays.stream(winningNumbersInput.split(","))
                .map(String::trim)
                .map(Integer::parseInt)
                .collect(Collectors.toList());

        validator.validateWinningNumbers(winningNumbers);

        String bonusInput = inputView.readBonusNumber();
        int bonusNumber = Integer.parseInt(bonusInput.trim());

        validator.validateBonusNumber(bonusNumber, winningNumbers);

        return new WinningLotto(winningNumbers, bonusNumber);
    }
}
