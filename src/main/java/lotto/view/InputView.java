package lotto.view;

import camp.nextstep.edu.missionutils.Console;

public class InputView {

    // 금액 입력
    public int inputAmount() {
        while (true) {
            try {
                return readAmount();
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private int readAmount() {
        System.out.println("구입금액을 입력해 주세요.");
        String input = Console.readLine();

        validateEmpty(input, "[ERROR] 구입금액이 비어 있습니다.");
        int amount = parseToInt(input);
        validateAmount(amount);

        return amount;
    }

    private void validateAmount(int amount) {
        if (amount < 1000 || amount % 1000 != 0) {
            throw new IllegalArgumentException("[ERROR] 1000원 단위의 금액을 입력해야 합니다.");
        }
    }

    // 당첨 번호 입력
    public String inputNumbers() {
        System.out.println();
        while (true) {
            try {
                return readNumbers();
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private String readNumbers() {
        System.out.println("당첨 번호를 입력해 주세요.");
        String input = Console.readLine();

        validateEmpty(input, "[ERROR] 당첨 번호가 비어 있습니다.");
        validateLottoFormat(input);

        return input;
    }

    private void validateLottoFormat(String input) {
        if (!input.matches("^[0-9,\\s]+$")) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 숫자와 쉼표(,)만 포함해야 합니다.");
        }
    }

    // 보너스 번호 입력
    public int inputBonusNumber() {
        System.out.println();
        while (true) {
            try {
                return readBonusNumber();
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private int readBonusNumber() {
        System.out.println("보너스 번호를 입력해 주세요.");
        String input = Console.readLine();

        validateEmpty(input, "[ERROR] 보너스 번호가 비어 있습니다.");
        int bonusNumber = parseToInt(input);
        validateBonusRange(bonusNumber);

        return bonusNumber;
    }

    private void validateBonusRange(int bonusNumber) {
        if (bonusNumber < 1 || bonusNumber > 45) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
    }

    // 공통
    private void validateEmpty(String input, String message) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException(message);
        }
    }

    private int parseToInt(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 숫자만 입력해야 합니다.");
        }
    }
}