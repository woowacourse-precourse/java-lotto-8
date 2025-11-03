package lotto.presentation;

import lotto.domain.Lotto;
import lotto.domain.WinningGrade;
import lotto.domain.WinningResult;
import lotto.domain.dto.BonusNumberDto;
import lotto.domain.dto.PurchaseAmountDto;
import lotto.domain.dto.WinningNumbersDto;
import lotto.io.InputReader;
import lotto.io.OutputWriter;
import lotto.service.WinningService;
import lotto.util.LottoConstant;

import java.util.List;

public class LottoController {

    private final InputReader inputReader;
    private final OutputWriter outputWriter;
    private final WinningService winningService;

    public LottoController() {
        this.inputReader = new InputReader();
        this.outputWriter = new OutputWriter();
        this.winningService = new WinningService();
    }

    public void run() {
        outputWriter.printMessage(LottoConstant.MESSAGE_ENTER_PURCHASE_AMOUNT);

        PurchaseAmountDto purchaseAmount = getPurchaseAmount();

        displayPurchasedLottoCount(purchaseAmount.getCount());

        List<Lotto> lottos = Lotto.generateLottos(purchaseAmount.getCount());

        displayLottos(lottos);

        outputWriter.printMessage(LottoConstant.MESSAGE_ENTER_WINNING_NUMBERS);
        WinningNumbersDto winningNumbers = getWinningNumbers();

        outputWriter.printMessage(LottoConstant.MESSAGE_ENTER_BONUS_NUMBER);
        BonusNumberDto bonusNumber = getBonusNumber(winningNumbers);

        WinningResult winningResult =
            winningService.calculateWinningResult(lottos, winningNumbers.getNumbers(), bonusNumber.getBonusNumber());

        displayStatistics(winningResult);
        displayProfitRate(winningResult, purchaseAmount.getAmount());
    }

    private PurchaseAmountDto getPurchaseAmount() {
        try {
            return inputReader.readPurchaseAmount();
        } catch (IllegalArgumentException e) {
            outputWriter.printMessage(e.getMessage());
            return getPurchaseAmount();
        }
    }

    private void displayPurchasedLottoCount(int count) {
        outputWriter.printMessage(LottoConstant.MESSAGE_PURCHASE_RESULT, count);
    }

    private void displayLottos(List<Lotto> lottos) {
        for (Lotto lotto : lottos) {
            outputWriter.printLottoNumbers(lotto.getNumbers());
        }
    }

    private WinningNumbersDto getWinningNumbers() {
        try {
            return inputReader.readWinningNumbers();
        } catch (IllegalArgumentException e) {
            outputWriter.printMessage(e.getMessage());
            return getWinningNumbers();
        }
    }


    private BonusNumberDto getBonusNumber(WinningNumbersDto winningNumbers) {
        try {
            BonusNumberDto bonusNumber = inputReader.readBonusNumber();
            validateBonusNumber(bonusNumber, winningNumbers);
            return bonusNumber;
        } catch (IllegalArgumentException e) {
            outputWriter.printMessage(e.getMessage());
            return getBonusNumber(winningNumbers);
        }
    }

    private void validateBonusNumber(BonusNumberDto bonusNumber, WinningNumbersDto winningNumbers) {
        if (winningNumbers.getNumbers().contains(bonusNumber.getBonusNumber())) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }

    private void displayStatistics(WinningResult winningResult) {
        outputWriter.printMessage(LottoConstant.MESSAGE_RESULT_STATISTICS);
        printWinningDetail(winningResult, WinningGrade.FIFTH);
        printWinningDetail(winningResult, WinningGrade.FOURTH);
        printWinningDetail(winningResult, WinningGrade.THIRD);
        printWinningDetail(winningResult, WinningGrade.SECOND);
        printWinningDetail(winningResult, WinningGrade.FIRST);
    }

    private void printWinningDetail(WinningResult winningResult, WinningGrade grade) {
        String description = grade.getDescription();
        long prize = grade.getPrize();
        int count = winningResult.getCount(grade);
        outputWriter.printMessage(LottoConstant.MESSAGE_RANK_STATISTICS, description, prize, count);
    }

    private void displayProfitRate(WinningResult winningResult, int purchaseAmount) {
        long totalPrize = winningResult.calculateTotalPrize();
        double profitRate = winningService.calculateProfitRate(totalPrize, purchaseAmount);
        String formattedProfitRate = formatProfitRate(profitRate);
        outputWriter.printMessage(LottoConstant.MESSAGE_FINAL_RESULT, formattedProfitRate);
    }

    private String formatProfitRate(double profitRate) {
        if (profitRate == (long) profitRate) {
            return String.valueOf((long) profitRate);
        }
        String formatted = String.format("%.1f", profitRate);
        return formatted.replaceAll("\\.0+$", "");
    }

}
