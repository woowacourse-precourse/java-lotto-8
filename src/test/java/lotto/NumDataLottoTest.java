package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

class NumDataLottoTest {

    private final Lotto validWinningLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));

    @DisplayName("보너스 번호가 당첨 번호와 중복되면 예외가 발생한다.")
    @Test
    void createNumDataLotto_duplicateBonusNumber() {
        int duplicateBonus = 3;

        assertThatThrownBy(() -> new NumDataLotto(validWinningLotto, duplicateBonus))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
    }

    @DisplayName("구매 로또와 당첨 번호의 일치 개수를 정확히 계산한다.")
    @Test
    void countMatchingNumbers_calculatesCorrectly() {
        NumDataLotto numDataLotto = new NumDataLotto(validWinningLotto, 7); // 당첨: [1..6], 보너스: 7

        // 5개 일치
        Lotto purchasedLotto5 = new Lotto(List.of(1, 2, 3, 4, 5, 10));
        assertThat(numDataLotto.countMatchingNumbers(purchasedLotto5)).isEqualTo(5);

        // 0개 일치
        Lotto purchasedLotto0 = new Lotto(List.of(10, 11, 12, 13, 14, 15));
        assertThat(numDataLotto.countMatchingNumbers(purchasedLotto0)).isEqualTo(0);
    }

    @DisplayName("구매 로또가 보너스 번호와 일치하는지 정확히 판단한다.")
    @Test
    void isBonusMatch_detectsCorrectly() {
        NumDataLotto numDataLotto = new NumDataLotto(validWinningLotto, 7); // 보너스 번호: 7

        // 보너스 번호(7) 일치
        Lotto purchasedLottoBonus = new Lotto(List.of(10, 11, 12, 13, 14, 7));
        assertThat(numDataLotto.isBonusMatch(purchasedLottoBonus)).isTrue();
    }

    @DisplayName("구매 로또와 당첨 번호를 비교하여 정확한 Rank를 반환한다.")
    @Test
    void match_returnsCorrectRank() {
        NumDataLotto numDataLotto = new NumDataLotto(validWinningLotto, 7); // 당첨: [1..6], 보너스: 7

        // 5개 일치 + 보너스 일치 (2등)
        Lotto purchasedLottoSecond = new Lotto(List.of(1, 2, 3, 4, 5, 7));
        assertThat(numDataLotto.match(purchasedLottoSecond)).isEqualTo(Rank.SECOND);

        // 6개 일치 (1등)
        Lotto purchasedLottoFirst = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        assertThat(numDataLotto.match(purchasedLottoFirst)).isEqualTo(Rank.FIRST);
    }
}