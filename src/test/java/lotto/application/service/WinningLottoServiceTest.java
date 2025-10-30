package lotto.application.service;

import lotto.application.port.inbound.WinningLottoUseCase;
import lotto.application.port.outbound.LottoNumberGenerator;
import lotto.application.port.outbound.Provider;
import lotto.domain.lotto.WinningLotto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class WinningLottoServiceTest {
    private static final LottoNumberGenerator FIXED_GENERATOR = () -> List.of(1, 2, 3, 4, 5, 6);
    private Provider<WinningLotto> winningLottoProvider;
    private WinningLottoUseCase winningLottoUseCase;

    @BeforeEach
    void init() {
        winningLottoProvider = new MockWinningLottoProvider();
        winningLottoUseCase = new WinningLottoService(winningLottoProvider);
    }

    @Test
    @DisplayName("우승 로또 생성 및 조회")
    void 우승_로또_생성_및_조회() {
        // give
        winningLottoUseCase.registerWinningLotto(FIXED_GENERATOR.generate());

        // when
        WinningLotto winningLotto = winningLottoUseCase.getWinningLotto();

        // then
        assertThat(winningLotto).isNotNull();
        assertThat(winningLotto).isEqualTo(winningLottoProvider.get());
    }

    @Test
    @DisplayName("보너스 번호 포함 우승 로또 번호 생성 및 조회(기존 값에 보너스 번호를 넣어 새로 생성)")
    void 보너스_번호_포함_우승_로또_번호_생성_및_조회() {
        // give
        winningLottoUseCase.registerWinningLotto(FIXED_GENERATOR.generate());
        WinningLotto winningLotto = winningLottoProvider.get();

        // when
        winningLottoUseCase.registerBonusNumber(7);
        WinningLotto winningLottoIncludeBonusNumber = winningLottoUseCase.getWinningLotto();

        // then
        assertThat(winningLotto).isNotNull();
        assertThat(winningLottoIncludeBonusNumber).isNotNull();

        assertThat(winningLotto).isNotEqualTo(winningLottoIncludeBonusNumber);
        assertThat(winningLottoIncludeBonusNumber).isEqualTo(winningLottoProvider.get());
    }


    private static final class MockWinningLottoProvider implements Provider<WinningLotto> {
        private WinningLotto winningLotto;

        @Override
        public void save(WinningLotto winningLotto) {
            this.winningLotto = winningLotto;
        }

        @Override
        public WinningLotto get() {
            return winningLotto;
        }
    }

}
