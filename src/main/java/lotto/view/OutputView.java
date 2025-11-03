package lotto.view;


import lotto.domain.LottoResult;
import lotto.domain.lotto.Lotto;

import java.text.DecimalFormat;
import java.util.List;

import static java.lang.System.*;

public class OutputView {
    private static final String LOTTO_COUNTS_MESSAGE = "개를 구매했습니다.";
    private static final String RATE_OF_RETURN_MESSAGE = "총 수익률은 %s%%입니다.";
    private static final String RATE_FORMAT_PATTERN = "###.0";

    public static void printLottos (int lottoCount, List<Lotto> lottos) {
        out.println();
        out.println(lottoCount + LOTTO_COUNTS_MESSAGE);
        lottos.forEach(lotto -> out.println(lotto.getNumbers()));
    }

    public static void printResult(LottoResult lottoResult) {
        out.println();
        out.println(lottoResult);
    }

    public static void printRateOfReturn(double rateOfReturn) {
        DecimalFormat formatter = new DecimalFormat(RATE_FORMAT_PATTERN);
        String formattedRate = formatter.format(rateOfReturn);

        System.out.println(String.format(RATE_OF_RETURN_MESSAGE, formattedRate));
    }
}
