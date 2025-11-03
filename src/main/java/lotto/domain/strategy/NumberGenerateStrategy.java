package lotto.domain.strategy;

import java.util.List;

public interface NumberGenerateStrategy {

    public static final int LOTTO_NUMBER_COUNT = 6;

    List<Integer> generateNumbers();

    Integer generateNumber();
}
