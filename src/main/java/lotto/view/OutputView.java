package lotto.view;

public class OutputView {
    static void printBuyAmountRequest() {
        System.out.println("구입금액을 입력해 주세요.");
    }

    public static void printBuyAmount(int amount) {
        System.out.println(String.format("%d개를 구매했습니다.", amount));
    }

}
