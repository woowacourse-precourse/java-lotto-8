package controller;

import constant.Constant;
import domain.Winning;
import parser.LottoParser;
import validator.Validator;
import view.InputView;

import java.util.HashSet;
import java.util.List;

public class Controller {

    public void run() {
        int purchaseAmount = getValidPurchaseAmount();
        int lottoCount = purchaseAmount / Constant.GameRuleConstants.LOTTO_PRICE;
        Winning winning = getWinningInfo();
    }

    private int getValidPurchaseAmount() {
        while (true) {
            try {
                int amount = Integer.parseInt(InputView.inputPurchaseAmount().trim());
                Validator.validatePurchaseAmount(amount);
                return amount;
            } catch (NumberFormatException e) {
                System.out.println(Constant.ErrorConstants.PURCHASE_WORD_INPUT_ERROR);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private Winning getWinningInfo() {
        while (true) {
            try {
                List<Integer> nums = LottoParser.parseWinningNumbers(InputView.inputWinningNumbers());
                Validator.validateWinningNumbers(nums);

                int bonus = LottoParser.parseBounsNumber(InputView.inputBonusNumber());
                Validator.validateBonusNumber(bonus, new HashSet<>(nums));

                return new Winning(nums, bonus);
            } catch (NumberFormatException e) {
                System.out.println(Constant.ErrorConstants.WINNING_NUMBER_NOT_NUMERIC_ERROR);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
