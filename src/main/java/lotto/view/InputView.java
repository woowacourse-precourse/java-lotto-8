package lotto.view;

import camp.nextstep.edu.missionutils.Console;

public class InputView {
    public int inputPrice(){
        System.out.println("구입금액을 입력해 주세요.");
        try {
            return Integer.parseInt(Console.readLine());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 금액은 숫자여야 합니다.");
        }
    }
}
