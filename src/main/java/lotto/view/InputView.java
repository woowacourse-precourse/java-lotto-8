package lotto.view;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

import lotto.domain.Lotto;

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

	public Lotto inputWinningLotto() {
		System.out.println("당첨 번호를 입력해주세요");
		String input = scanner.nextLine().trim();
		List<Integer> numbers = parseWinningNumbers(input);
		return new Lotto(numbers);
	}

	private List<Integer> parseWinningNumbers(String input) {
		List<Integer> numbers = Arrays.stream(input.split(","))
			.map(String::trim)
			.map(this::parseNumber)
			.collect(Collectors.toList());
		validateWinningNumbers(numbers);
		return numbers;
	}

	private int parseNumber(String input) {
		try {
			return Integer.parseInt(input);
		} catch (NumberFormatException e) {
			throw new IllegalArgumentException("[ERROR] 로또 번호는 숫자여야합니다.");
		}
	}

	private void validateWinningNumbers(List<Integer> numbers) {
		if (numbers.size() != 6) {
			throw new IllegalArgumentException("[ERROR] 당첨 번호는 6개여야 합니다.");
		}
		if (new HashSet<>(numbers).size() != 6) {
			throw new IllegalArgumentException("[ERROR] 당첨 번호는 중복될 수 없습니다.");
		}
		if (numbers.stream().anyMatch(n -> n < 1 || n > 45)) {
			throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
		}
	}

	public int inputBonusNumber(Lotto winningLotto) {
		System.out.println("보너스 번호를 입력해 주세요");
		String input = scanner.nextLine().trim();
		int bonusNumber = parseBonusNumber(input);
		validateBonusNumber(bonusNumber, winningLotto);
		return bonusNumber;
	}

	private int parseBonusNumber(String input) {
		try {
			return Integer.parseInt(input);
		} catch (NumberFormatException e) {
			throw new IllegalArgumentException("[ERROR] 숫자를 입력해주세요.");
		}
	}

	private void validateBonusNumber(int bonusNumber, Lotto winningLotto) {
		if (bonusNumber < 1 || bonusNumber > 45) {
			throw new IllegalArgumentException("ERROR] 보너스 번호는 1부터 45 사이여야 합니다.");
		}
		if (winningLotto.getNumbers().contains(bonusNumber)) {
			throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
		}
	}
}
