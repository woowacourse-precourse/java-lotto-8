package lotto.view;

public class OutputView {
    public void requestPurchaseAmount() {
        System.out.println("구입금액을 입력해 주세요.");
    }

    public void printError(IllegalArgumentException e) {
        System.out.println(e.getMessage());
        ;
    }
}
