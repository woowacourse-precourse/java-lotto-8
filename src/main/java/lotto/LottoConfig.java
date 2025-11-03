package lotto;

import java.util.HashSet;
import java.util.List;

public enum LottoConfig {
    DEFAULT(1000, 1, 45, 6);

    private final int price;
    private final int rangeStart;
    private final int rangeEnd;
    private final int size;

    LottoConfig(int price, int rangeStart, int rangeEnd, int size) {
        this.price = price;
        this.rangeStart = rangeStart;
        this.rangeEnd = rangeEnd;
        this.size = size;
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
}
