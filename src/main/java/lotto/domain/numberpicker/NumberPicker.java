package lotto.domain.numberpicker;

import java.util.List;

public interface NumberPicker {

    List<Integer> pickUniqueNumbersInRange(
            final int startInclusive,
            final int endInclusive,
            final int count
    );
}
