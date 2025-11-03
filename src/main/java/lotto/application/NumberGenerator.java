package lotto.application;

import java.util.List;

public interface NumberGenerator {
    List<Integer> generate(); // 길이 6, 1~45, 중복 없음 기대
}
