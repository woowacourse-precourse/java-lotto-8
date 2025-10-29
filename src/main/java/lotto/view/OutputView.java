package lotto.view;

public class OutputView {

    private static final String RESULT_TITLE = "당첨 통계";
    private static final String HEADER_LINE = "---";

    private OutputView() {
    }

    public static void printLottoResultHeader() {
        System.out.println();
        System.out.println(RESULT_TITLE);
        System.out.println(HEADER_LINE);
    }
}
