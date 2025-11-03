package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class WinningLottoTest {

    private final Lotto winningLottoNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));
    private final int bonusNumber = 7;
    private final WinningLotto winningLotto = new WinningLotto(winningLottoNumbers, bonusNumber);

    @DisplayName("실패: 보너스 번호와 당첨 번호 간 중복")
    @Test
    void duplicateBonusNumberTest() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        int invalidBonusNumber = 6;

        assertThatThrownBy(() -> new WinningLotto(lotto, invalidBonusNumber))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("성공: 사용자 로또 등수 검증 통과")
    @ParameterizedTest
    @CsvSource({
            "1, 2, 3, 4, 5, 6, FIRST",
            "1, 2, 3, 4, 5, 7, SECOND",
            "1, 2, 3, 4, 5, 8, THIRD",
            "1, 2, 3, 4, 8, 9, FOURTH",
            "1, 2, 3, 8, 9, 10, FIFTH",
            "1, 2, 8, 9, 10, 11, MISS",
            "1, 2, 8, 9, 10, 11, MISS",
            "40, 41, 42, 43, 44, 45, MISS",
    })
    void checkRankTest(int n1, int n2, int n3, int n4, int n5, int n6, Rank expectedRank) {
        Lotto userLotto = new Lotto(List.of(n1, n2, n3, n4, n5, n6));
        Rank result = winningLotto.check(userLotto);
        assertThat(result).isEqualTo(expectedRank);
    }
}
