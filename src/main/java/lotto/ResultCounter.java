package lotto;


import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.EnumMap;
import java.util.Map;


public class ResultCounter {
    private final Map<Rank, Integer> table = new EnumMap<>(Rank.class);


    private ResultCounter() {
        for (Rank r : Rank.ordered()) {
            table.put(r, 0);
        }
    }


    public static ResultCounter from(Tickets tickets, WinningNumbers target) {
        ResultCounter c = new ResultCounter();
        for (Lotto l : tickets.asList()) {
            int match = (int) l.matchCount(target.normals());
            boolean bonus = l.contains(target.bonus());
            Rank r = Rank.of(match, bonus);
            if (r != null) {
                c.table.put(r, c.table.get(r) + 1);
            }
        }
        return c;
    }


    public int count(Rank r) {
        return table.get(r);
    }


    public long totalPrize() {
        long sum = 0L;
        for (Rank r : Rank.ordered()) {
            sum += r.prize() * table.get(r);
        }
        return sum;
    }


    public String profitRate(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("금액은 양의 정수여야 합니다.");
        }
        BigDecimal income = new BigDecimal(totalPrize());
        BigDecimal spent = new BigDecimal(amount);
        BigDecimal rate = income.multiply(BigDecimal.valueOf(100)).divide(spent, 1, RoundingMode.HALF_UP);
        return "총 수익률은 " + rate.stripTrailingZeros().toPlainString() + "%입니다.";
    }
}