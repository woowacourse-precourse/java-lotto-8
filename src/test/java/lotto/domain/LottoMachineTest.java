package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LottoMachineTest {

    private final LottoMachine lottoMachine = new LottoMachine();

    @DisplayName("구입 금액이 0원 이하이면 예외가 발생한다")
    @Test
    void 구입_금액이_0원_이하이면_예외가_발생한다() {
        assertThatThrownBy(() -> lottoMachine.buyLottos(0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("0원보다 커야");
    }

    @DisplayName("구입 금액이 20억을 초과하면 예외가 발생한다")
    @Test
    void 구입_금액이_20억을_초과하면_예외가_발생한다() {
        assertThatThrownBy(() -> lottoMachine.buyLottos(2_000_000_001))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("20억 이하");
    }

    @DisplayName("구입 금액이 1000원 단위가 아니면 예외가 발생한다")
    @Test
    void 구입_금액이_1000원_단위가_아니면_예외가_발생한다() {
        assertThatThrownBy(() -> lottoMachine.buyLottos(1500))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("1000원 단위");
    }

    @DisplayName("유효한 금액을 입력하면 예외가 발생하지 않는다")
    @Test
    void 유효한_금액을_입력하면_예외가_발생하지_않는다() {
        assertThatCode(() -> lottoMachine.buyLottos(3000))
                .doesNotThrowAnyException();
    }

    @DisplayName("구입 금액에 따라 로또 개수가 정확히 생성된다")
    @Test
    void 구입_금액에_따라_로또_개수가_정확히_생성된다() {
        // Given
        int amount = 5000;

        // When
        List<Lotto> lottos = lottoMachine.buyLottos(amount);

        // Then
        assertThat(lottos).hasSize(5);
    }

    @DisplayName("생성된 모든 로또는 1부터 45 사이의 6개의 고유한 번호를 가진다")
    @Test
    void 생성된_모든_로또는_1부터_45_사이의_6개의_고유한_번호를_가진다() {
        // Given
        int amount = 5000;

        // When
        List<Lotto> lottos = lottoMachine.buyLottos(amount);

        // Then
        assertThat(lottos)
                .allSatisfy(lotto -> {
                    assertThat(lotto.getNumbers()).hasSize(6);
                    assertThat(lotto.getNumbers()).doesNotHaveDuplicates();
                    assertThat(lotto.getNumbers())
                            .allMatch(num -> num >= 1 && num <= 45);
                });
    }
}
