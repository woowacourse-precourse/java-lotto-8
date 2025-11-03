package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import lotto.domain.dto.LottosDto;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class LottosTest {

    @Test
    @DisplayName("유효한 로또 리스트로 정상 생성된다")
    void 유효한_로또_리스트로_정상_생성된다() {
        List<Lotto> lottoList = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),
                new Lotto(List.of(7, 8, 9, 10, 11, 12))
        );

        Lottos lottos = new Lottos(lottoList);

        assertThat(lottos).isNotNull();
    }

    @Test
    @DisplayName("로또 리스트가 null이면 예외가 발생한다")
    void 로또_리스트가_null이면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lottos(null))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("로또 리스트가 비어있으면 예외가 발생한다")
    void 로또_리스트가_비어있으면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lottos(List.of()))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("로또 리스트에 null이 포함되어 있으면 null을 제외하고 생성한다")
    void 로또_리스트에_null이_포함되어_있으면_null을_제외하고_생성한다() {
        Lotto lotto1 = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        Lotto lotto2 = new Lotto(List.of(7, 8, 9, 10, 11, 12));
        List<Lotto> lottoList = new ArrayList<>();
        lottoList.add(lotto1);
        lottoList.add(null);
        lottoList.add(lotto2);

        Lottos lottos = new Lottos(lottoList);

        LottosDto lottosDto = lottos.getLottos();
        assertThat(lottosDto.lottos()).hasSize(2);
    }

    @ParameterizedTest
    @MethodSource("lottoRankCases")
    @DisplayName("당첨 번호와 비교하여 등수를 판정한다")
    void 당첨_번호와_비교하여_등수를_판정한다(List<Integer> lottoNumbers, Rank expectedRank) {
        Lotto lotto = new Lotto(lottoNumbers);
        Lottos lottos = new Lottos(List.of(lotto));
        BasicNumbers basicNumbers = new BasicNumbers(List.of(1, 2, 3, 4, 5, 6));
        BonusNumber bonusNumber = new BonusNumber(7);
        WinningNumbers winningNumbers = new WinningNumbers(basicNumbers, bonusNumber);

        WinningResult result = lottos.determineRanks(winningNumbers);

        assertThat(result.getRankCount(expectedRank)).isEqualTo(1);
    }

    static Stream<Arguments> lottoRankCases() {
        return Stream.of(
                Arguments.of(List.of(1, 2, 3, 4, 5, 6), Rank.FIRST),   // 6개 일치
                Arguments.of(List.of(1, 2, 3, 4, 5, 7), Rank.SECOND),  // 5개 일치 + 보너스
                Arguments.of(List.of(1, 2, 3, 4, 5, 8), Rank.THIRD),   // 5개 일치
                Arguments.of(List.of(1, 2, 3, 4, 8, 9), Rank.FOURTH),  // 4개 일치
                Arguments.of(List.of(1, 2, 3, 8, 9, 10), Rank.FIFTH),  // 3개 일치
                Arguments.of(List.of(1, 2, 8, 9, 10, 11), Rank.NONE),  // 2개 일치
                Arguments.of(List.of(8, 9, 10, 11, 12, 13), Rank.NONE) // 0개 일치
        );
    }

    @Test
    @DisplayName("로또 목록을 DTO로 반환할 수 있다")
    void 로또_목록을_DTO로_반환할_수_있다() {
        List<Lotto> lottoList = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),
                new Lotto(List.of(7, 8, 9, 10, 11, 12))
        );
        Lottos lottos = new Lottos(lottoList);

        LottosDto lottosDto = lottos.getLottos();

        assertThat(lottosDto).isNotNull();
        assertThat(lottosDto.lottos()).hasSize(2);
    }
}
