package lotto.Controller;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.stream.IntStream;

import static lotto.LottoNumber.getLottoNumber;
import static lotto.LottoNumber.getPickUpNumbers;
import static org.assertj.core.api.Assertions.*;

class LottoRandomNumberDrawTest {

    @Test
    void pickUpNumber_생성된_티켓_크기와_숫자_유효성_검증() {
        // given
        LottoRandomNumberDraw draw = new LottoRandomNumberDraw();

        // when
        draw.pickUpNumber();
        int[][] tickets = getPickUpNumbers(); // 저장된 값 반환 (int[][])


        // then: 각 티켓(행) 검증
        for (int i = 0; i < tickets.length; i++) {
            int[] row = tickets[i];

            // 길이 6
            assertThat(row)
                    .as("티켓 #%d 은(는) 6개 숫자여야 함", i)
                    .hasSize(6);

            // 1~45 범위
            boolean allInRange = IntStream.of(row).allMatch(n -> 1 <= n && n <= 45);
            assertThat(allInRange)
                    .as("티켓 #%d 의 모든 숫자는 1~45 범위여야 함: %s", i, Arrays.toString(row))
                    .isTrue();

            // 중복 없음
            long distinctCount = IntStream.of(row).distinct().count();
            assertThat(distinctCount)
                    .as("티켓 #%d 은(는) 중복 없는 6개 숫자여야 함: %s", i, Arrays.toString(row))
                    .isEqualTo(6);
        }
    }
}
