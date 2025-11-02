package lotto.domain;

import java.util.Arrays;

public enum PrizeInfo {
    FIRST("6개 일치", 2_000_000_000L) {
        @Override
        public boolean matches(int matchCount, boolean bonus) {
            return matchCount == 6;
        }
    },
    SECOND("5개 일치, 보너스 볼 일치", 30_000_000L) {
        @Override
        public boolean matches(int matchCount, boolean bonus) {
            return matchCount == 5 && bonus;
        }
    },
    THIRD("5개 일치", 1_500_000L) {
        @Override
        public boolean matches(int matchCount, boolean bonus) {
            return matchCount == 5 && !bonus;
        }
    },
    FOURTH("4개 일치", 50_000L) {
        @Override
        public boolean matches(int matchCount, boolean bonus) {
            return matchCount == 4;
        }
    },
    FIFTH("3개 일치", 5_000L) {
        @Override
        public boolean matches(int matchCount, boolean bonus) {
            return matchCount == 3;
        }
    },
    MISS("낙첨", 0L) {
        @Override
        public boolean matches(int matchCount, boolean bonus) {
            return matchCount < 3;
        }
    };

    private final String label;
    private final long prize;

    PrizeInfo(String label, long prize) {
        this.label = label;
        this.prize = prize;
    }

    public abstract boolean matches(int matchCount, boolean bonus);

    public static PrizeInfo from(int matchCount, boolean bonus) {
        return Arrays.stream(values())
                .filter(prizeInfo -> prizeInfo.matches(matchCount, bonus))
                .findFirst()
                .orElse(MISS);
    }

    public String getLabel() {
        return label;
    }

    public long getPrize() {
        return prize;
    }
}
