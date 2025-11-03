package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class MoneyTest {

  @DisplayName("1000원 단위가 아닌 금액 입력 시 예외 발생")
  @Test
  void 천원_단위가_아닌_금액은_예외발생() {
    // given & when & then
    assertThatThrownBy(() -> new Money(1500))
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("[ERROR]");
  }

  @DisplayName("음수 금액 입력 시 예외 발생")
  @Test
  void 음수_금액_입력시_예외발생() {
    // given & when & then
    assertThatThrownBy(() -> new Money(-1000))
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("[ERROR]");
  }

  @DisplayName("0원 입력 시 예외 발생")
  @Test
  void 영원_입력시_예외발생() {
    // given & when & then
    assertThatThrownBy(() -> new Money(0))
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("[ERROR]");
  }

  @DisplayName("정상 금액으로 로또 개수 계산")
  @Test
  void 구입_금액으로_로또_개수_계산() {
    // given
    Money money = new Money(5000);

    // when
    int lottoCount = money.calculateLottoCount();

    // then
    assertThat(lottoCount).isEqualTo(5);
  }

  @DisplayName("1000원으로 로또 1개 구매")
  @Test
  void 천원으로_로또_1개_구매() {
    // given
    Money money = new Money(1000);

    // when
    int lottoCount = money.calculateLottoCount();

    // then
    assertThat(lottoCount).isEqualTo(1);
  }
}