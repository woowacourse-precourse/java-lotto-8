package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("LottoGenerator 단위 테스트")
public class LottoGeneratorTest {
    private final LottoGenerator lottoGenerator = new LottoGenerator();

    @Test
    @DisplayName("generate 메서드는 구입 금액만큼 정확한 개수의 로또를 생성한다.")
    void generate_Success_CorrectCount() {
        int purchaseAmount = 8000;

        List<Lotto> lottos = lottoGenerator.generate(purchaseAmount);

        assertThat(lottos).hasSize(8);
    }

    @Test
    @DisplayName("generate 메서드는 구입 금액이 0원일 경우 빈 리스트를 반환한다.")
    void generate_ZeroAmount_ReturnsEmptyList() {
        int purchaseAmount = 0;

        List<Lotto> lottos = lottoGenerator.generate(purchaseAmount);

        assertThat(lottos).isEmpty();
    }
}
