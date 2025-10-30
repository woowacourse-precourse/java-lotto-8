package lotto;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import lotto.common.snapshot.LottoListSnapshot;
import lotto.model.Lotto;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class LottoListSnapshotTest {
    @DisplayName("로또 리스트 스냅샷이 올바른 포맷으로 문자열을 반환한다")
    @Test
    void formattedList_returnsFormattedString() {
        Lotto lotto1 = new Lotto(List.of(1, 5, 10, 20, 30, 40));

        Lotto lotto2 = new Lotto(List.of(3, 8, 13, 21, 25, 33));

        LottoListSnapshot snapshot = new LottoListSnapshot(List.of(lotto1, lotto2));

        String result = snapshot.formattedList();

        assertThat(result).isEqualTo("""
                [1, 5, 10, 20, 30, 40]
                [3, 8, 13, 21, 25, 33]
                """.trim());
    }
}
