package lotto.support;
import camp.nextstep.edu.missionutils.Console;
import lotto.view.InputView;

public class MoneyValidator {
    private MoneyValidator() {}
    /** 최소 1,000 & 1,000원 단위 체크 */
    public static void validatePurchaseUnit(int money) {
        if (money < 1000) throw error("최소 금액은 1,000원입니다.");
        if (money % 1000 != 0) throw error("구입 금액은 1,000원 단위여야 합니다.");
    }

    private static IllegalArgumentException error(String msg) {
        return new IllegalArgumentException("[ERROR] " + msg);
    }
}
