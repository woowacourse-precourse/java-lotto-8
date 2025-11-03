package lotto;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import lotto.model.Lotto;
import lotto.util.LottoGenerator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class LottoGeneratorTest {
    @DisplayName("요청한 개수만큼 로또를 생성한다")
    @Test
    void 요청한_개수만큼_생성한다() {
        List<Lotto> lottos = LottoGenerator.generate(10);
        assertThat(lottos).hasSize(10);
    }

    @DisplayName("각 로또는 중복되지 않는 6개의 숫자(1~45)를 가진다")
    @Test
    void 각_로또는_중복되지_않는_6개의_숫자_1부터_45까지를_가진다() {
        List<Lotto> lottos = LottoGenerator.generate(20);

        for (Lotto lotto : lottos) {
            List<Integer> nums = lotto.numbers();
            assertThat(nums).hasSize(6);
            assertThat(nums).allMatch(n -> n >= 1 && n <= 45);
            Set<Integer> set = new HashSet<>(nums);
            assertThat(set).hasSize(6);
        }
    }

    @DisplayName("0개 요청 시 빈 리스트를 반환한다")
    @Test
    void 빈_요청_시_빈_리시트를_반환한다() {
        assertThat(LottoGenerator.generate(0)).isEmpty();
    }
}
