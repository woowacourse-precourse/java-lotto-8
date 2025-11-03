package lotto.domain.lotto;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public enum LottoGrade {
    FIRST_GRADE(6, false, new BigDecimal("2000000000"), 5),
    SECOND_GRADE(5, true, new BigDecimal("30000000"), 4),
    THIRD_GRADE(5, false, new BigDecimal("1500000"), 3),
    FOURTH_GRADE(4, false, new BigDecimal("50000"), 2),
    FIFTH_GRADE(3, false, new BigDecimal("5000"), 1),
    MISS_GRADE(0, false, BigDecimal.ZERO, 99);

    private static final DecimalFormat PRICE_FORMATTER = new DecimalFormat("###,###");
    private static final String BONUS_MESSAGE = ", 보너스 볼 일치";

    private final int matchCount;
    private final boolean requireBonus;
    private final BigDecimal prize;
    private final int order;


    LottoGrade(int matchCount, boolean requireBonus, BigDecimal prize, int order) {
        this.matchCount = matchCount;
        this.requireBonus = requireBonus;
        this.prize = prize;
        this.order = order;
    }

    public static LottoGrade valueOf(int matchCount, boolean bonus) {
        if (checkBonus(matchCount, bonus)) {
            return SECOND_GRADE;
        }
        return Arrays.stream(values())
            .filter(grade -> !grade.requireBonus)
            .filter(e -> e.matchCheck(matchCount))
            .findFirst()
            .orElse(MISS_GRADE);
    }

    private static boolean checkBonus(int matchCount, boolean bonus) {
        return matchCount == THIRD_GRADE.matchCount && bonus;
    }

    private boolean matchCheck(int matchCount) {
        return this.matchCount == matchCount;
    }

    public static Map<LottoGrade, Integer> getInitalGradeMap() {
        Map<LottoGrade, Integer> resultMap = new HashMap<>();
        for (LottoGrade lottoGrade : values()) {
            resultMap.put(lottoGrade, 0);
        }
        return resultMap;
    }

    public BigDecimal getGradePrice(Integer count) {
        return this.prize.multiply(new BigDecimal(count));
    }

    public String getStatisticMessage(int numberOfCount) {
        StringBuilder sb = new StringBuilder();
        sb.append(matchCount).append("개 일치");
        if (this.requireBonus) {
            sb.append(BONUS_MESSAGE);
        }
        String formattedPrize = PRICE_FORMATTER.format(prize);
        sb.append(" (").append(formattedPrize).append("원) - ").append(numberOfCount).append("개");

        return sb.toString();
    }

    public int getOrder() {
        return order;
    }
}
