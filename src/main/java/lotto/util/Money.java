package lotto.util;

import java.text.DecimalFormat;
public final class Money {
    private Money() {}
    private static final DecimalFormat DF = new DecimalFormat("#,###");


    public static String won(long amount) {
        return DF.format(amount) + "원";
    }
}
