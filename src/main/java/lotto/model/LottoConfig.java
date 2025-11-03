package lotto.model;

import java.util.HashSet;
import java.util.List;

public enum LottoConfig {
    DEFAULT(1000, 1, 45, 6,
            new int[]{0, 2_000_000_000, 30_000_000, 1_500_500, 50_000, 5000});

    private final int price;
    private final int rangeStart;
    private final int rangeEnd;
    private final int size;
    private final int[] winnings;

    LottoConfig(int price, int rangeStart, int rangeEnd, int size, int[] winnings) {
        this.price = price;
        this.rangeStart = rangeStart;
        this.rangeEnd = rangeEnd;
        this.size = size;
        this.winnings = winnings;
    }

    public int getPrice() {
        return price;
    }
    public int getRangeStart() {
        return rangeStart;
    }
    public int getRangeEnd() {
        return rangeEnd;
    }
    public int getSize() {
        return size;
    }
    public int[] getWinnings() {
        return winnings;
    }

    public boolean isValidPrice (int money) {
        return money >= 1000 && money % 1000 == 0;
    }

    public boolean isValidNumber (List<Integer> numbers) {
        for (Integer number : numbers) {
            if (number < rangeStart || number > rangeEnd)
                return false;
        }
        return true;
    }

    public boolean isValidNumber (int number) {
        return number >= rangeStart && number <= rangeEnd;
    }

    public boolean isValidSize (List<Integer> numbers) {
        return numbers.size() == this.size;
    }

    public boolean isUnique (List<Integer> numbers) {
        return new HashSet<>(numbers).size() == this.size;
    }

    public int rank(int matchCount, boolean bonus) {
        if (matchCount == 6) {
            return 1;
        }
        if (matchCount == 5 && bonus) {
            return 2;
        }
        if (matchCount == 5) {
            return 3;
        }
        if (matchCount == 4) {
            return 4;
        }
        if (matchCount == 3) {
            return 5;
        }
        return 0;
    }
}
