package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

class RankDataLottoTest {

    private final Lotto validLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));

    @DisplayName("보너스 번호가 당첨 번호와 중복되면 예외가 발생한다.")
    @Test
    void createRankDataLotto_duplicateBonusNumber() {
        // 당첨 번호 6개 중 하나인 3을 보너스 번호로 입력
        int duplicateBonus = 3;

        assertThatThrownBy(() -> new RankDataLotto(validLotto, duplicateBonus))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
    }

    @DisplayName("보너스 번호가 1~45 범위를 벗어나면 예외가 발생한다.")
    @Test
    void createRankDataLotto_outOfRangeBonusNumber() {
        // 46은 범위 초과
        int outOfRangeBonus = 46;

        assertThatThrownBy(() -> new RankDataLotto(validLotto, outOfRangeBonus))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[ERROR] 보너스 번호는 1부터 45 사이의 숫자여야 합니다.");
    }

    @DisplayName("유효한 보너스 번호로 RankDataLotto 객체를 생성하면 예외가 발생하지 않는다.")
    @Test
    void createRankDataLotto_Success() {
        // 당첨 번호(1~6)와 중복되지 않는 7을 보너스 번호로 사용
        int validBonus = 7;

        assertDoesNotThrow(() -> new RankDataLotto(validLotto, validBonus));
    }
}