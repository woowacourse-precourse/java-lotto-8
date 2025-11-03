package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import lotto.Lotto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class WinningNumbersTest {
    private WinningNumbers winningNumbers;

    @BeforeEach
    void setUp() {
        Lotto baseNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        int bonusNumber = 7;
        this.winningNumbers = WinningNumbers.of(baseNumbers, bonusNumber);
    }

    @DisplayName("기본 당첨번호 6개와 보너스번호 1개로 당첨번호를 정상생성")
    @Test
    void 기본당첨번호_6개와_보너스번호_1개로_당첨번호_정상생성() {
        Lotto baseNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        int bonusNumber = 7;

        assertThatCode(() -> WinningNumbers.of(baseNumbers, bonusNumber))
                .doesNotThrowAnyException();
    }

    @DisplayName("보너스 번호가 1부터 45가 아닌 경우 예외 발생")
    @ParameterizedTest
    @ValueSource(ints = {-1, 0, 46})
    void 보너스_번호가_1부터_45가_아닌_경우_예외_발생(int bounsNumberValue) {
        Lotto baseNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        int bonusNumber = bounsNumberValue;

        assertThatThrownBy(() -> WinningNumbers.of(baseNumbers, bonusNumber))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 보너스 번호는 1부터 45 사이의 숫자여야 합니다.");
    }

    @DisplayName("보너스 번호가 기본 당첨번호와 중복인 경우 예외발생")
    @Test
    void 보너스번호가_기본당첨번호와_중복인_경우_예외발생() {
        Lotto baseNumbers = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        int bonusNumber = 6;

        assertThatThrownBy(() -> WinningNumbers.of(baseNumbers, bonusNumber))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 보너스 번호는 기본 당첨 번호와 중복되지 않게 해주세요.");
    }

    @Test
    @DisplayName("6개 일치인 경우 1등 반환")
    void 여섯_개_일치인_경우_1등_반환() {
        Lotto issuedLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));

        WinningRules result = winningNumbers.checkWin(issuedLotto);

        assertThat(result).isEqualTo(WinningRules.FIRST);
    }

    @Test
    @DisplayName("5개와 보너스 일치인 경우 2등 반환")
    void 다섯_개와_보너스_일치인_경우_2등_반환() {
        Lotto issuedLotto = new Lotto(List.of(1, 2, 3, 4, 5, 7)); // 5개 + 보너스 7

        WinningRules result = winningNumbers.checkWin(issuedLotto);

        assertThat(result).isEqualTo(WinningRules.SECOND);
    }

    @Test
    @DisplayName("5개 일치와 보너스 불일치인 경우 3등 반환")
    void 다섯_개_일치와_보너스_불일치인_경우_3등_반환() {
        Lotto issuedLotto = new Lotto(List.of(1, 2, 3, 4, 5, 31)); // 5개 + 꽝 보너스 8

        WinningRules result = winningNumbers.checkWin(issuedLotto);

        assertThat(result).isEqualTo(WinningRules.THIRD);
    }

    @Test
    @DisplayName("4개 일치인 경우 4등 반환")
    void 네_개_일치인_경우_4등() {
        Lotto issuedLotto = new Lotto(List.of(1, 2, 3, 4, 31, 32));

        WinningRules result = winningNumbers.checkWin(issuedLotto);

        assertThat(result).isEqualTo(WinningRules.FOURTH);
    }

    @Test
    @DisplayName("3개 일치인 경우 5등 반환")
    void 세_개_일치인_경우_3등() {
        Lotto issuedLotto = new Lotto(List.of(1, 2, 3, 31, 32, 33));

        WinningRules result = winningNumbers.checkWin(issuedLotto);

        assertThat(result).isEqualTo(WinningRules.FIFTH);
    }

    @Test
    @DisplayName("3개 미만 일치인 경우 낙첨 반환")
    void 세_개_미만_일치인_경우_낙첨_반환() {
        Lotto issuedLotto = new Lotto(List.of(31, 32, 33, 34, 35, 36));

        WinningRules result = winningNumbers.checkWin(issuedLotto);

        assertThat(result).isEqualTo(WinningRules.NO_WIN);
    }
}
