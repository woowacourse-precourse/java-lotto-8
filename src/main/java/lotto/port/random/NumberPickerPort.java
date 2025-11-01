package lotto.port.random;

import java.util.List;

public interface NumberPickerPort {
    /** 1..45 중 중복 없는 6개 정수 */
    List<Integer> pickSix();
}
