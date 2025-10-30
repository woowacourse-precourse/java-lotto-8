package lotto.infrastructure.provider;

import lotto.application.port.outbound.Provider;
import lotto.domain.lotto.BonusNumber;
import lotto.domain.lotto.WinningLotto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;


class WinningLottoProviderTest {
    private Provider<WinningLotto> winningLottoProvider;

    @BeforeEach
    void init() {
        winningLottoProvider = new WinningLottoProvider();
    }

    @Test
    @DisplayName("저장 및 조회 테스트")
    void 저장_및_조회_테스트() {
        // give
        WinningLotto winningLotto = WinningLotto.of(List.of(1, 2, 3, 4, 5, 6)).with(new BonusNumber(45));
        winningLottoProvider.save(winningLotto);

        // when
        WinningLotto actual = winningLottoProvider.get();

        // then
        assertThat(actual).isNotNull();
        assertThat(actual).isEqualTo(winningLotto);
    }

    @Test
    @DisplayName("중복 저장 및 조회 테스트")
    void 중복_저장_및_조회_테스트() {
        // give
        WinningLotto original = WinningLotto.of(List.of(1, 2, 3, 4, 5, 6)).with(new BonusNumber(45));
        winningLottoProvider.save(original);
        WinningLotto cover = WinningLotto.of(List.of(1, 2, 3, 4, 5, 6)).with(new BonusNumber(45));
        winningLottoProvider.save(cover);

        // when
        WinningLotto actual = winningLottoProvider.get();

        // then
        assertThat(actual).isNotNull();
        assertThat(actual).isEqualTo(cover);
    }

}
