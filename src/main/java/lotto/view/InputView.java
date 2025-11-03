package lotto.view;

import java.util.Scanner;

public class InputView {
	private static Scanner scanner = new Scanner(System.in);

	public int inputPurchaseAmount() {
		System.out.println("구입금액을 입력해 주세요");
		String input = scanner.nextLine();
		int amount = Integer.parseInt(input);
		validateAmount(amount);
		return amount;
	}

	private int parseAmount(String input) {
		try {
			return Integer.parseInt(input);
		} catch (NumberFormatException e) {
			throw new IllegalArgumentException("[ERROR] 숫자를 입력해주세요.");
		}
	}

	private void validateAmount(int amount) {
		if (amount <= 0) {
			throw new IllegalArgumentException("[ERROR] 구입 금액은 0원보다 커야 합니다.");
		}
		if (amount % 1000 != 0) {
			throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 단위여야 합니다.");
		}
	}
}
