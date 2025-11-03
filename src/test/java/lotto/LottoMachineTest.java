package lotto;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class LottoMachineTest {

  @ParameterizedTest
  @ValueSource(ints = { 1000, 20000 })
  @DisplayName("전달받은 구매 금액이 올바르면 예외를 발생하지 않는다")
  void do_not_throw_exception_when_valid_money_is_passed(Integer money) {
    assertThatCode(() -> new LottoMachine(money)).doesNotThrowAnyException();
  }

  @ParameterizedTest
  @ValueSource(ints = { 0, 999, 20001 })
  @DisplayName("전달받은 구매 금액이 올바르지 않으면 예외를 발생한다")
  void throw_exception_when_invalid_money_is_passed(Integer money) {
    assertThatThrownBy(() -> new LottoMachine(money))
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("[ERROR]");
  }

  @ParameterizedTest
  @ValueSource(ints = { 1000, 20000 })
  @DisplayName("전달받은 구매 금액에 해당하는 로또 개수만큼 로또를 발행한다")
  void purchase_lottos_with_generate_count(Integer money) {
    Integer generateCount = money / LottoMachine.LOTTO_PRICE;
    LottoMachine lottoMachine = new LottoMachine(money);
    List<Lotto> lottos = lottoMachine.purchase();

    assertThat(lottos).hasSize(generateCount);
  }
}
