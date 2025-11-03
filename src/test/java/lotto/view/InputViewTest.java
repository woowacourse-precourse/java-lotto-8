package lotto.view;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class InputViewTest {

  @DisplayName("당첨 번호 파싱 - 정상적인 입력")
  @Test
  void 당첨_번호_파싱_정상적인_입력() {
    // given
    String input = "1,2,3,4,5,6";

    // when
    List<Integer> numbers = InputView.parseWinningNumbers(input);

    // then
    assertThat(numbers).containsExactly(1, 2, 3, 4, 5, 6);
  }

  @DisplayName("당첨 번호 파싱 - 공백 포함된 입력")
  @Test
  void 당첨_번호_파싱_공백_포함된_입력() {
    // given
    String input = " 1 , 2 , 3 , 4 , 5 , 6 ";

    // when
    List<Integer> numbers = InputView.parseWinningNumbers(input);

    // then
    assertThat(numbers).containsExactly(1, 2, 3, 4, 5, 6);
  }

  @DisplayName("당첨 번호 파싱 - 6개가 아닌 경우 예외")
  @Test
  void 당첨_번호_파싱_6개가_아닌_경우_예외() {
    // given
    String input1 = "1,2,3,4,5";      // 5개
    String input2 = "1,2,3,4,5,6,7";  // 7개

    // when & then
    assertThatThrownBy(() -> InputView.parseWinningNumbers(input1))
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("[ERROR]");

    assertThatThrownBy(() -> InputView.parseWinningNumbers(input2))
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("[ERROR]");
  }

  @DisplayName("당첨 번호 파싱 - 숫자가 아닌 입력 예외")
  @Test
  void 당첨_번호_파싱_숫자가_아닌_입력_예외() {
    // given
    String input = "1,2,3,4,5,a";

    // when & then
    assertThatThrownBy(() -> InputView.parseWinningNumbers(input))
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("[ERROR]");
  }

  @DisplayName("구입 금액 파싱 - 정상적인 입력")
  @Test
  void 구입_금액_파싱_정상적인_입력() {
    // given
    String input = "8000";

    // when
    int amount = InputView.parsePurchaseAmount(input);

    // then
    assertThat(amount).isEqualTo(8000);
  }

  @DisplayName("구입 금액 파싱 - 숫자가 아닌 입력 예외")
  @Test
  void 구입_금액_파싱_숫자가_아닌_입력_예외() {
    // given
    String input = "abc";

    // when & then
    assertThatThrownBy(() -> InputView.parsePurchaseAmount(input))
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("[ERROR]");
  }

  @DisplayName("보너스 번호 파싱 - 정상적인 입력")
  @Test
  void 보너스_번호_파싱_정상적인_입력() {
    // given
    String input = "7";

    // when
    int bonusNumber = InputView.parseBonusNumber(input);

    // then
    assertThat(bonusNumber).isEqualTo(7);
  }

  @DisplayName("보너스 번호 파싱 - 숫자가 아닌 입력 예외")
  @Test
  void 보너스_번호_파싱_숫자가_아닌_입력_예외() {
    // given
    String input = "x";

    // when & then
    assertThatThrownBy(() -> InputView.parseBonusNumber(input))
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("[ERROR]");
  }

  @DisplayName("당첨 번호 검증 - 범위 벗어난 번호")
  @Test
  void 당첨_번호_검증_범위_벗어난_번호() {
    // given
    String input1 = "0,2,3,4,5,6";      // 0 포함
    String input2 = "1,2,3,4,5,46";     // 46 포함

    // when & then
    assertThatThrownBy(() -> InputView.parseWinningNumbers(input1))
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("[ERROR]");

    assertThatThrownBy(() -> InputView.parseWinningNumbers(input2))
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("[ERROR]");
  }

  @DisplayName("당첨 번호 검증 - 중복된 번호")
  @Test
  void 당첨_번호_검증_중복된_번호() {
    // given
    String input = "1,2,3,4,5,5";

    // when & then
    assertThatThrownBy(() -> InputView.parseWinningNumbers(input))
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("[ERROR]");
  }
}