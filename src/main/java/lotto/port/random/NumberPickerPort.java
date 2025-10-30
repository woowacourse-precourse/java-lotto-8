package lotto.port.random;

import java.util.List;

public interface NumberPickerPort {
    // 1..45 중 서로 다른 6개
    List<Integer> pickSixUnique();
}