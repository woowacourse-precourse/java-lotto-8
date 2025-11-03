package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import lotto.global.ErrorMessage;

public class InputView {

    public int getLottoPrice() {
        System.out.println("구입금액을 입력해 주세요.");

        String price = Console.readLine();

        if (!price.matches("\\d+")) throw new IllegalArgumentException(ErrorMessage.of("구입 금액은 숫자만 입력할 수 있습니다."));

        return Integer.parseInt(price);
    }

    public String getWinningNumber() {
        System.out.println("\n당첨 번호를 입력해 주세요.");

        return Console.readLine();
    }

    public int getBonusNumber() {
        System.out.println("\n보너스 번호를 입력해 주세요.");

        return Integer.parseInt(Console.readLine());
    }
}