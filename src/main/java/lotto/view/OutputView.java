package lotto.view;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import lotto.model.LottoResult;
import lotto.model.LottoResultCount;
import lotto.model.Lottos;

public class OutputView {

    public static final String FORMAT_REVENUE = "총 수익률은 %s%%입니다.";
    public static final String FORMAT_PURCHASE = "%d개를 구매했습니다.";
    private static final DecimalFormat DECIMAL_FORMAT_MONEY = new DecimalFormat("###,##0");
    private static final DecimalFormat DECIMAL_FORMAT_REVENUE = new DecimalFormat("###,##0.0");
    public static final String TITLE_RESULT = "당첨 통계";
    public static final String MESSAGE_SEPARATOR = "---";

    private final Printer printer = new Printer();
    public void printPurchasedLotto(Lottos lottos) {
        printer.printMessageUsingFormat(FORMAT_PURCHASE, lottos.getSize());;
        lottos.getLottos().forEach(lotto -> printer.printMessage(lotto.toString()));
        System.out.println();
    }

    public void printResults(LottoResultCount results) {
        printer.printMessage(TITLE_RESULT);
        printer.printMessage(MESSAGE_SEPARATOR);

        for (LottoResult result : LottoResult.values()) {
            int count = results.getCounts().getOrDefault(result, 0);
            String money = DECIMAL_FORMAT_MONEY.format(result.getPrize());

            if(result == LottoResult.LOSE){
                continue;
            }

            StringBuilder sb = new StringBuilder();
            sb.append(result.getSameCount()).append("개 일치");

            // 2등(SECOND)일 경우만 보너스 볼 메시지 추가
            if (result == LottoResult.SECOND) {
                sb.append(", 보너스 볼 일치");
            }

            sb.append(" (").append(money).append("원) - ").append(count).append("개");
            printer.printMessage(sb.toString());
        }

        printer.printMessage("");
    }

    public void printRevenue(BigDecimal revenue) {
        printer.printMessageUsingFormat(FORMAT_REVENUE, DECIMAL_FORMAT_REVENUE.format(revenue));
    }
}
