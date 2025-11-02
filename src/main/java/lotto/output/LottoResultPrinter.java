package lotto.output;

import lotto.domain.LottoResult;

public class LottoResultPrinter {

    public static void print(LottoResult lottoResult) {
        System.out.println();
        System.out.println("당첨 통계");
        System.out.println("---");
        System.out.println(lottoResult);
    }
}
