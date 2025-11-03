package lotto.domain;

import lotto.domain.model.Lotto;
import lotto.domain.model.RankCount;
import lotto.domain.model.RankRule;
import lotto.domain.repository.LottoRepository;
import lotto.presentation.dto.LottoNumbersDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

class LottoRepositoryTest {

    LottoRepository repository;

    @BeforeEach
    void setUp() {
        repository = LottoRepository.getInstance();
        repository.getStoredLotto().clear(); // 기존 데이터 초기화 (싱글톤이므로)
    }

    @Nested
    @DisplayName("싱글톤 인스턴스 테스트")
    class SingletonTest {

        @Test
        @DisplayName("getInstance()는 항상 동일한 객체를 반환한다")
        void 싱글톤_인스턴스_확인() {
            LottoRepository instance1 = LottoRepository.getInstance();
            LottoRepository instance2 = LottoRepository.getInstance();

            assertThat(instance1).isSameAs(instance2);
        }
    }


    @Nested
    @DisplayName("당첨 결과 계산 테스트")
    class ResultCalculationTest {

        @BeforeEach
        void setupStoredLottos() {
            repository.getStoredLotto().clear();
            repository.getStoredLotto().add(new Lotto(List.of(1, 2, 3, 4, 5, 6)));
            repository.getStoredLotto().add(new Lotto(List.of(7, 8, 9, 10, 11, 12)));
            repository.getStoredLotto().add(new Lotto(List.of(1, 2, 3, 7, 8, 9)));
            repository.getStoredLotto().add(new Lotto(List.of(1, 2, 3, 4, 5, 9)));

        }

        @Test
        @DisplayName("보너스 번호를 제외한 일치 개수를 정확히 계산한다")
        void 일반_당첨_결과_계산() {
            LottoNumbersDTO lottoNumbersDTO = new LottoNumbersDTO(List.of(1, 2, 3, 4, 5, 6), 7);

            RankCount rankCount = repository.countMatchLotto(lottoNumbersDTO, RankRule.FIRST);
            assertThat(rankCount.count()).isEqualTo(1); // 첫 번째 로또만 6개 일치
        }

        @Test
        @DisplayName("5개 일치 + 보너스 번호 포함 시 보너스 당첨으로 처리된다")
        void 보너스_번호_일치_결과_계산() {
            LottoNumbersDTO lottoNumbersDTO = new LottoNumbersDTO(List.of(1, 2, 3, 4, 5, 8), 9);

            RankCount rankCount = repository.countMatchLottoWithBonus(lottoNumbersDTO, RankRule.SECOND);
            assertThat(rankCount.count()).isEqualTo(1); // 세 번째 로또가 5개 + 보너스 일치
        }

        @Test
        @DisplayName("5개 일치 + 보너스 번호 미포함 시 3등이며 2등이 되어서는 안 된다")
        void 보너스_번호_미포함_이등아님_검증() {
            LottoNumbersDTO lottoNumbersDTO =
                    new LottoNumbersDTO(List.of(1, 2, 3, 4, 5, 8), 9);
            repository.getStoredLotto().clear();
            repository.getStoredLotto().add(new Lotto(List.of(1, 2, 3, 4, 5, 7))); // 5개 일치, 보너스 X

            RankCount second = repository.countMatchLottoWithBonus(lottoNumbersDTO, RankRule.SECOND);

            assertThat(second.count()).isEqualTo(0); // 2등 아님
        }

        @Test
        @DisplayName("5개 일치 + 보너스 번호 포함 시 3등으로 처리되어서는 안 된다")
        void 보너스_번호_포함시_삼등아님_검증() {
            LottoNumbersDTO lottoNumbersDTO =
                    new LottoNumbersDTO(List.of(1, 2, 3, 4, 5, 8), 9);
            repository.getStoredLotto().clear();
            repository.getStoredLotto().add(new Lotto(List.of(1, 2, 3, 4, 5, 9)));

            RankCount third = repository.countMatchLotto(lottoNumbersDTO, RankRule.THIRD);

            assertThat(third.count()).isEqualTo(0); // 3등 아님
        }

        @Test
        @DisplayName("보너스 번호가 없을 경우 보너스 일치로 계산되지 않는다")
        void 보너스_번호_불일치_테스트() {
            LottoNumbersDTO lottoNumbersDTO = new LottoNumbersDTO(List.of(1, 2, 3, 4, 5, 8), 45);

            RankCount bonusCount = repository.countMatchLottoWithBonus(lottoNumbersDTO, RankRule.SECOND);
            assertThat(bonusCount.count()).isZero();
        }
    }
}