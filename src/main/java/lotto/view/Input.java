package lotto.view;

import java.util.ArrayList;
import java.util.List;

import camp.nextstep.edu.missionutils.Console;
import lotto.message.ErrorMessage;
import lotto.message.InputMessage;

public class Input {
	//구입 금액 입력
	public int readInputPurchase() {
		System.out.println(InputMessage.INPUT_PURCHASE_MESSAGE);
		String purchase = Console.readLine();

		if (purchase == null || purchase.isEmpty()) {
			throw new IllegalArgumentException(ErrorMessage.IF_PURCHASE_IS_ZERO.getMessage());
		}

		if (!purchase.matches("^-?[0-9]+$")) {
			throw new IllegalArgumentException(ErrorMessage.ENTERED_NON_NUMERIC_VALUE.getMessage());
		}

		int amount = Integer.parseInt(purchase);

		if (amount < 0) {
			throw new IllegalArgumentException(ErrorMessage.NEGATIVE_NUMBER_NOT_ALLOWED.getMessage());
		}

		if (amount < 1000) {
			throw new IllegalArgumentException(ErrorMessage.PURCHASE_IS_LESS_THAN_1000.getMessage());
		}

		if (amount % 1000 != 0) {
			throw new IllegalArgumentException(ErrorMessage.IF_ENTER_AN_AMOUNT_OTHER_THAN_1000.getMessage());
		}
		System.out.println(amount);
		return amount;
	}

	public List<Integer> readInputGoalNumber() {
		System.out.println(InputMessage.INPUT_WINNING_MESSAGE);
		String goal = Console.readLine();

		if (goal == null || goal.isEmpty()) {
			throw new IllegalArgumentException(ErrorMessage.IF_GOAL_NUMBER_IS_EMPTY.getMessage());
		}

		// 쉼표 외 다른 문자(공백 포함) 있으면 예외
		if (goal.contains(" ")) {
			throw new IllegalArgumentException(ErrorMessage.INVALID_DELIMITER.getMessage());
		}

		if (!goal.matches("^[0-9,]+$")) {
			throw new IllegalArgumentException(ErrorMessage.ENTERED_NON_NUMERIC_VALUE.getMessage());
		}

		String[] parts = goal.split(",");

		List<Integer> goalNumbers = new ArrayList<>();
		for (String token : parts) {
			if (token.isEmpty()) {
				throw new IllegalArgumentException(ErrorMessage.INVALID_DELIMITER.getMessage());
			}

			int number = Integer.parseInt(token);

			// 1~45 범위 확인
			if (number < 1 || number > 45) {
				throw new IllegalArgumentException(ErrorMessage.OUT_OF_RANGE_NUMBER.getMessage());
			}

			// 중복 확인
			if (goalNumbers.contains(number)) {
				throw new IllegalArgumentException(ErrorMessage.DUPLICATE_NUMBER.getMessage());
			}

			goalNumbers.add(number);
		}

		// 총 6개인지 확인
		if (goalNumbers.size() != 6) {
			throw new IllegalArgumentException(ErrorMessage.MORE_TEHN_SIX.getMessage());
		}

		System.out.println(goalNumbers);
		return goalNumbers;
	}

	//보너스 번호 입력
	public int readInputBonus(List<Integer> goalNumbers) {
		System.out.println(InputMessage.INPUT_BONUS_MESSAGE);
		String bonusNumber = Console.readLine();

		if (bonusNumber == null || bonusNumber.isEmpty()) {
			throw new IllegalArgumentException(ErrorMessage.IF_PURCHASE_IS_ZERO.getMessage());
		}

		if (!bonusNumber.matches("^[0-9]+$")) {
			throw new IllegalArgumentException(ErrorMessage.ENTERED_NON_NUMERIC_VALUE.getMessage());
		}

		int bonus = Integer.parseInt(bonusNumber);

		if (bonus < 1 || bonus > 45) {
			throw new IllegalArgumentException(ErrorMessage.OUT_OF_RANGE_NUMBER.getMessage());
		}

		if (goalNumbers.contains(bonus)) {
			throw new IllegalArgumentException(ErrorMessage.BONUS_DUPLICATE_WITH_GOAL.getMessage());
		}

		System.out.println(bonus);
		return bonus;
	}


}
