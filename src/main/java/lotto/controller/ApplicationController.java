package lotto.controller;

import lotto.service.LottoService;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.util.List;

public class ApplicationController {

    InputView inputView = new InputView();
    OutputView outputView = new OutputView();
    InputValidator userInputValidator = new InputValidator();
    InputParser inputParser = new InputParser();
    LottoService lottoService = new LottoService();

    public void runApplication() {

        purchaseAmountInput();
        bonusNumberInput(winnerNumberInput());

        outputView.printLottoNumber(lottoService);

        lottoService.makeResult();

        outputView.winningStatistics(lottoService);
    }

    void purchaseAmountInput() {
        int parsedPurchaseAmount;

        while(true) {
            String purchaseAmount = inputView.readPurchaseAmount();

            try {
                parsedPurchaseAmount = inputParser.parseNumberInput(purchaseAmount);

                if (userInputValidator.validatePurchaseAmount(parsedPurchaseAmount)) {
                    int lottoCount = parsedPurchaseAmount / 1000;
                    lottoService.generateLottoList(lottoCount);
                    break;
                }
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

    }

    List<Integer> winnerNumberInput() {
        List<Integer> parsedWinnerNumber;

        while(true) {

            String winnerNumber = inputView.readWinnerNumber();

            try {
                parsedWinnerNumber = inputParser.parseWinnerNumber(winnerNumber);

                if (userInputValidator.validateWinnerNumber(parsedWinnerNumber)) {
                    break;
                }
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        return parsedWinnerNumber;
    }

    void bonusNumberInput(List<Integer> parsedWinnerNumber) {
        Integer parsedBonusNumber;

        while(true) {
            String bonusNumber = inputView.readBonusNumber();

            try {
                parsedBonusNumber = inputParser.parseNumberInput(bonusNumber);

                if (userInputValidator.validateBonusNumber(parsedBonusNumber)) {
                    lottoService.generateWinnerNumber(parsedWinnerNumber, parsedBonusNumber);
                    break;
                }
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
