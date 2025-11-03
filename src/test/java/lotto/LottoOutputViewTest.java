package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class LottoOutputViewTest {
    private final LottoOutputView outputView = new LottoOutputView();

    @DisplayName("로또 번호를 올바른 형식으로 포맷팅한다.")
    @Test
    void 로또_번호를_올바른_형식으로_포맷팅한다() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        String formatted = outputView.formatLottoNumbers(lotto);
        assertThat(formatted).isEqualTo("[1, 2, 3, 4, 5, 6]");
    }

    @DisplayName("로또 번호 포맷팅이 오름차순으로 정렬되어 있다.")
    @Test
    void 로또_번호_포맷팅이_오름차순으로_정렬되어_있다() {
        Lotto lotto = new Lotto(List.of(45, 1, 30, 15, 20, 10));
        String formatted = outputView.formatLottoNumbers(lotto);
        assertThat(formatted).isEqualTo("[1, 10, 15, 20, 30, 45]");
    }
}

