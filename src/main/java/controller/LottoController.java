package controller;

import data.LottoBatch;
import utils.Judge;
import view.InputView;
import view.OutputView;

import java.util.ArrayList;
import java.util.List;

public class LottoController {
    private InputView inputHandler = new InputView();
    private OutputView outputHandler = new OutputView();

    private LottoBatch batch;
    private Judge results;

    public void runLotto() {
        this.batch = getBatchFromUserPriceInput();
        outputHandler.printLottoDraftResult(batch.getBatchAsMatrix());
        System.out.println();

        this.results = getJudgeFromUserInput();
        printResults();
    }

    private void printResults() {
        List<List<Integer>> lottoBatchMatrix = batch.getBatchAsMatrix();
        List<Integer> winningNumberCountPerLotto = results.winningNumberCountsOfBatch(lottoBatchMatrix);
        List<Integer> bonusNumbersPerLotto= results.bonusNumberCountsOfBatch(lottoBatchMatrix );

        outputHandler.printResult(winningNumberCountPerLotto , bonusNumbersPerLotto);
        outputHandler.printYield(winningNumberCountPerLotto , bonusNumbersPerLotto);
    }

    private LottoBatch getBatchFromUserPriceInput() {
        while (true) {
            int inputMoney = receivePriceUntilNoError();
            try {
                return new LottoBatch(inputMoney);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private int receivePriceUntilNoError() {
        while (true) {
            try {
                return inputHandler.receivePrice();
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
                continue;
            }
        }
    }

    private List<Integer> receiveWinningNumberUntilNoError() {
        while (true) {
            try{
                List<Integer> winningNumber = inputHandler.receiveWinningNumbers();
                Judge.validateWinningNumber(winningNumber);
                return winningNumber;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
                continue;
            }

        }
    }

    private Judge getJudgeFromUserInput() {
        List<Integer> winningNumber = receiveWinningNumberUntilNoError();

        while(true) {
            int bonusNumber = receiveBonusNumberUntilNoError();

            try {
                return new Judge(winningNumber, bonusNumber);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private int receiveBonusNumberUntilNoError() {
        while (true) {
            try {
                return inputHandler.receiveBounusNumbers();
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
