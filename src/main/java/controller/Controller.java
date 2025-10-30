package controller;

import view.InputView;
import validator.Validator;
import constant.Constant;

import java.util.InputMismatchException;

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
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
