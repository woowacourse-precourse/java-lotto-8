package lotto;

import java.text.NumberFormat;
import java.util.Locale;

public enum Rank {
    NONE(0, "미당첨"),
    FIFTH(5_000, "3개 일치"),
    FOURTH(50_000, "4개 일치"),
    THIRD(1_500_000, "5개 일치"),
    SECOND(30_000_000, "5개 일치, 보너스 볼 일치"),
    FIRST(2_000_000_000, "6개 일치");


    public final int prize;
    public final String message;

    Rank(int prize, String message) {
        this.prize = prize;
        this.message = String.format("%s (%s원)", message, NumberFormat.getInstance(Locale.KOREA).format(prize));
    }

    public static Rank getRank(int hit, boolean bonus) {
        if (hit == 6) {
            return FIRST;
        }
        if (hit == 5 && bonus) {
            return SECOND;
        }
        if (hit == 5) {
            return THIRD;
        }
        if (hit == 4) {
            return FOURTH;
        }
        if (hit == 3) {
            return FIFTH;
        }
        return NONE;
    }
}
