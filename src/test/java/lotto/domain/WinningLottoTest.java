package lotto.domain;

import java.util.ArrayList;
import java.util.List;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class WinningLottoTest {

    @Test
    @DisplayName("당첨 번호 생성 확인")
    void shouldCreateWinningLottoSuccessfully() {
        List<Integer> LottoNumbers = new ArrayList<>(List.of(1, 5, 8, 14, 18, 22));
        Lotto winningNumber = new Lotto(LottoNumbers);
        String bonusNumber = "33";
        WinningLotto winningLotto = new WinningLotto(winningNumber, bonusNumber);
        Assertions.assertThat(winningLotto.getWinningNumber().getLottoNumbers())
                .isEqualTo(winningNumber.getLottoNumbers());
        Assertions.assertThat(winningLotto.getBonusNumber()).isEqualTo(Integer.parseInt(bonusNumber));
    }

    @Test
    @DisplayName("보너스 번호가 빈 값일 때 에외 발생")
    void shouldThrowExceptionWhenBonusNumberIsEmpty() {
        List<Integer> LottoNumbers = new ArrayList<>(List.of(1, 5, 8, 14, 18, 22));
        Lotto winningNumber = new Lotto(LottoNumbers);
        String bonusNumber = "";
        Assertions.assertThatThrownBy(() -> new WinningLotto(winningNumber, bonusNumber))
                .isInstanceOf(IllegalArgumentException.class).hasMessage("[ERROR] 로또 번호는 공백일 수 없습니다.");
    }

    @Test
    @DisplayName("보너스 번호가 숫자가 아닌 값일 때 에외 발생")
    void shouldThrowExceptionWhenBonusNumberIsNonNumeric() {
        List<Integer> LottoNumbers = new ArrayList<>(List.of(1, 5, 8, 14, 18, 22));
        Lotto winningNumber = new Lotto(LottoNumbers);
        String bonusNumber = "a";
        Assertions.assertThatThrownBy(() -> new WinningLotto(winningNumber, bonusNumber))
                .isInstanceOf(IllegalArgumentException.class).hasMessage("[ERROR] 로또 번호는 숫자만 입력해야 합니다.");
    }

    @Test
    @DisplayName("보너스 번호가 범위 밖일 때 에외 발생")
    void shouldThrowExceptionWhenBonusNumberIsOutOfRange() {
        List<Integer> LottoNumbers = new ArrayList<>(List.of(1, 5, 8, 14, 18, 22));
        Lotto winningNumber = new Lotto(LottoNumbers);
        String bonusNumber = "46";
        Assertions.assertThatThrownBy(() -> new WinningLotto(winningNumber, bonusNumber))
                .isInstanceOf(IllegalArgumentException.class).hasMessage("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
    }

    @Test
    @DisplayName("보너스 번호가 당첨 번호와 중복일 때에외 발생")
    void shouldThrowExceptionWhenBonusNumberDuplicatesWinningNumber() {
        List<Integer> LottoNumbers = new ArrayList<>(List.of(1, 5, 8, 14, 18, 22));
        Lotto winningNumber = new Lotto(LottoNumbers);
        String bonusNumber = "5";
        Assertions.assertThatThrownBy(() -> new WinningLotto(winningNumber, bonusNumber))
                .isInstanceOf(IllegalArgumentException.class).hasMessage("[ERROR] 보너스 번호가 당첨 번호와 중복됩니다.");
    }
}
