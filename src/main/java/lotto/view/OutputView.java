package lotto.view;

public class OutputView {
    private static final String RESULT_PURCHASED_LOTTO_MESSAGE = "%d개를 구매했습니다.";

    // == 출력 메서드 == //
    public void printPurchasedLottoCount(int count) {
        System.out.println(formatPurchasedLottoCount(count));
    }

    // == 포멧팅 메서드 == //
    private String formatPurchasedLottoCount(int count) {
        return String.format(RESULT_PURCHASED_LOTTO_MESSAGE, count);
    }
}
