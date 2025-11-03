package lotto.view;

import camp.nextstep.edu.missionutils.Console;


public class InputView {

    public int inputPrice() {
        System.out.println("구입금액을 입력해 주세요.");
        return inputInt("[ERROR] 금액은 숫자여야 합니다.");
    }

    public String inputWinningNumbers() {
        System.out.println();
        System.out.println("당첨 번호를 입력해 주세요.");
        return Console.readLine();
    }

    public int inputBonusNumber() {
        System.out.println();
        System.out.println("보너스 번호를 입력해 주세요.");
        return inputInt("[ERROR] 보너스 번호는 숫자여야 합니다.");
    }

    private int inputInt(String errorMessage) {
        try {
            return Integer.parseInt(Console.readLine());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(errorMessage);
        }
    }
}
