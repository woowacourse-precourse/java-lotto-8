package lotto.domain;

import java.util.List;

public interface NumberGenerator {
    List<Integer> generateNonDuplicated(int min, int max, int count);
}
