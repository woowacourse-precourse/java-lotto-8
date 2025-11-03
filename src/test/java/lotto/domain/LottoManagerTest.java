package lotto.domain;

import lotto.dto.MatchCount;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class LottoManagerTest {

    @Test
    @DisplayName("[SUCCESS] 구입 금액에 비례해 로또 개수가 생성된다")
    void lotto_count_is_purchase_amount_divided_by_1000() {
        // given
        long purchaseAmount = 3_000L;

        // when
        LottoManager lottoManager = new LottoManager(purchaseAmount);

        // then
        assertThat(lottoManager.getLottoNum()).isEqualTo(3L);
    }

    @Test
    @DisplayName("[SUCCESS] 구입 금액이 0원이면 로또를 생성하지 않는다")
    void lotto_count_is_zero_when_purchase_amount_is_zero() {
        // given
        long purchaseAmount = 0L;

        // when
        LottoManager lottoManager = new LottoManager(purchaseAmount);

        // then
        assertThat(lottoManager.getLottoNum()).isEqualTo(0L);
        assertThat(lottoManager.toString()).isEmpty();
    }

    @Test
    @DisplayName("[SUCCESS] toString은 생성된 로또 개수만큼 줄바꿈을 포함한다")
    void to_string_contains_lines_equal_to_lotto_count() {
        // given
        long purchaseAmount = 5_000L;

        // when
        LottoManager lottoManager = new LottoManager(purchaseAmount);
        String output = lottoManager.toString();

        // then
        long lineCount = output.lines().count(); // Java 11+
        assertThat(lineCount).isEqualTo(lottoManager.getLottoNum());
    }

    @Test
    @DisplayName("[SUCCESS] check는 생성된 로또 개수와 동일한 크기의 MatchCount 리스트를 반환한다")
    void check_returns_match_count_list_with_size_equal_to_lotto_count() {
        // given
        long purchaseAmount = 4_000L;
        LottoManager lottoManager = new LottoManager(purchaseAmount);
        WinningNumber winningNumber = new WinningNumber(
                List.of(1, 2, 3, 4, 5, 6),
                7
        );

        // when
        List<MatchCount> results = lottoManager.check(winningNumber);

        // then
        assertThat(results).hasSize((int) lottoManager.getLottoNum());
    }
}
