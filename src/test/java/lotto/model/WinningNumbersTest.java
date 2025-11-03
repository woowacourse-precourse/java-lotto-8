package lotto.model;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("당첨 번호 테스트")
class WinningNumbersTest {

    @Test
    @DisplayName("유효한 당첨 번호와 보너스 번호로 WinningNumbers를 생성 검증")
    void 유효한_당첨_번호와_보너스_번호로_WinningNumbers를_생성_검증() {
        // given
        List<Integer> validNumbers = List.of(1, 2, 3, 4, 5, 6);
        int bonusNumber = 7;

        // when
        WinningNumbers winningNumbers = WinningNumbers.of(validNumbers, bonusNumber);

        // then
        assertThat(winningNumbers.getNumbers()).isEqualTo(validNumbers);
        assertThat(winningNumbers.getBonusNumber()).isEqualTo(bonusNumber);
    }
}

