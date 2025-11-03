package lotto;

import static lotto.LottoConstants.*;

import java.text.NumberFormat;
import java.util.Locale;

public enum Rank {
    NONE(LOTTO_PRIZE_NONE, "미당첨"),
    FIFTH(LOTTO_PRIZE_FIFTH, String.format("%d개 일치 (%s원)",
            LOTTO_HIT_FIFTH, NumberFormat.getInstance(Locale.KOREA).format(LOTTO_PRIZE_FIFTH))),
    FOURTH(LOTTO_PRIZE_FOURTH, String.format("%d개 일치 (%s원)",
            LOTTO_HIT_FOURTH, NumberFormat.getInstance(Locale.KOREA).format(LOTTO_PRIZE_FOURTH))),
    THIRD(LOTTO_PRIZE_THIRD, String.format("%d개 일치 (%s원)",
            LOTTO_HIT_THIRD, NumberFormat.getInstance(Locale.KOREA).format(LOTTO_PRIZE_THIRD))),
    SECOND(LOTTO_PRIZE_SECOND, String.format("%d개 일치, 보너스 볼 일치 (%s원)",
            LOTTO_HIT_SECOND, NumberFormat.getInstance(Locale.KOREA).format(LOTTO_PRIZE_SECOND))),
    FIRST(LOTTO_PRIZE_FIRST, String.format("%d개 일치 (%s원)",
            LOTTO_HIT_FIRST, NumberFormat.getInstance(Locale.KOREA).format(LOTTO_PRIZE_FIRST)));


    public final int prize;
    public final String message;

    Rank(int prize, String message) {
        this.prize = prize;
        this.message = message;
    }

    public static Rank getRank(int hit, boolean bonus) {
        if (hit == LOTTO_HIT_FIRST) {
            return FIRST;
        }
        if (hit == LOTTO_HIT_SECOND && bonus) {
            return SECOND;
        }
        if (hit == LOTTO_HIT_THIRD) {
            return THIRD;
        }
        if (hit == LOTTO_HIT_FOURTH) {
            return FOURTH;
        }
        if (hit == LOTTO_HIT_FIFTH) {
            return FIFTH;
        }
        return NONE;
    }
}
