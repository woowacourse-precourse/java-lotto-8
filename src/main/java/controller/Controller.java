package controller;

import view.InputView;
import validator.Validator;
import constant.Constant;
import domain.Winning;
import constant.Constant;
import parser.LottoParser;

import java.util.HashSet;
import java.util.List;

public class Controller {
    public void run() {
        int purchaseAmount = getValidPurchaseAmount();
    }

    private int getValidPurchaseAmount() {
        while (true) {
            try {
                String input = InputView.inputPurchaseAmount();
                int amount = Integer.parseInt(input);
                Validator.validatePurchaseAmount(amount);
                return amount;
            } catch (NumberFormatException e) {
                System.out.println(Constant.ErrorConstants.PURCHASE_WORD_INPUT_ERROR);
                // TODO : 추후 리팩토링 통한 제거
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

                int bouns = LottoParser.parseBounsNumber(InputView.inputBonusNumber());
                Validator.validateBonusNumber(bouns, new HashSet<Integer>(nums));

                return new Winning(nums, bouns);
            } catch (NumberFormatException e) {
                System.out.println(Constant.ErrorConstants.PURCHASE_WORD_INPUT_ERROR);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
