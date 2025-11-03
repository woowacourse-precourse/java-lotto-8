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
			throw new IllegalArgumentException(ErrorMessage.IF_PURCHASE_IS_ZERO.toString());
		}

		if (!purchase.matches("^-?[0-9]+$")) {
			throw new IllegalArgumentException(ErrorMessage.ENTERED_NON_NUMERIC_VALUE.toString());
		}

		int amount = Integer.parseInt(purchase);

		if (amount < 0) {
			throw new IllegalArgumentException(ErrorMessage.NEGATIVE_NUMBER_NOT_ALLOWED.toString());
		}

		if (amount < 1000) {
			throw new IllegalArgumentException(ErrorMessage.PURCHASE_IS_LESS_THAN_1000.toString());
		}

		if (amount % 1000 != 0) {
			throw new IllegalArgumentException(ErrorMessage.IF_ENTER_AN_AMOUNT_OTHER_THAN_1000.toString());
		}
		System.out.println(amount);
		return amount;
	}

	public List<Integer> readInputGoalNumber() {
		System.out.println(InputMessage.INPUT_WINNING_MESSAGE);
		String goal = Console.readLine();

		if (goal == null || goal.isEmpty()) {
			throw new IllegalArgumentException(ErrorMessage.IF_GOAL_NUMBER_IS_EMPTY.toString());
		}

		// 쉼표 외 다른 문자(공백 포함) 있으면 예외
		if (goal.contains(" ")) {
			throw new IllegalArgumentException(ErrorMessage.INVALID_DELIMITER.toString());
		}

		if (!goal.matches("^[0-9,]+$")) {
			throw new IllegalArgumentException(ErrorMessage.ENTERED_NON_NUMERIC_VALUE.toString());
		}

		String[] parts = goal.split(",");

		List<Integer> goalNumbers = new ArrayList<>();
		for (String token : parts) {
			if (token.isEmpty()) {
				throw new IllegalArgumentException(ErrorMessage.INVALID_DELIMITER.toString());
			}

			int number = Integer.parseInt(token);

			// 1~45 범위 확인
			if (number < 1 || number > 45) {
				throw new IllegalArgumentException(ErrorMessage.OUT_OF_RANGE_NUMBER.toString());
			}

			// 중복 확인
			if (goalNumbers.contains(number)) {
				throw new IllegalArgumentException(ErrorMessage.DUPLICATE_NUMBER.toString());
			}

			goalNumbers.add(number);
		}

		// 총 6개인지 확인
		if (goalNumbers.size() != 6) {
			throw new IllegalArgumentException(ErrorMessage.MORE_TEHN_SIX.toString());
		}

		System.out.println(goalNumbers);
		return goalNumbers;
	}

	//보너스 번호 입력
	public int readInputBonus(List<Integer> goalNumbers) {
		System.out.println(InputMessage.INPUT_BONUS_MESSAGE);
		String bonusNumber = Console.readLine();

		if (bonusNumber == null || bonusNumber.isEmpty()) {
			throw new IllegalArgumentException(ErrorMessage.IF_PURCHASE_IS_ZERO.toString());
		}

		if (!bonusNumber.matches("^[0-9]+$")) {
			throw new IllegalArgumentException(ErrorMessage.ENTERED_NON_NUMERIC_VALUE.toString());
		}

		int bonus = Integer.parseInt(bonusNumber);

		if (bonus < 1 || bonus > 45) {
			throw new IllegalArgumentException(ErrorMessage.OUT_OF_RANGE_NUMBER.toString());
		}

		if (goalNumbers.contains(bonus)) {
			throw new IllegalArgumentException(ErrorMessage.BONUS_DUPLICATE_WITH_GOAL.toString());
		}

		System.out.println(bonus);
		return bonus;
	}


}
