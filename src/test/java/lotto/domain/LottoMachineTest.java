package lotto.domain;

import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class LottoMachineTest {

    @Test
    @DisplayName("1000원으로 로또 1장을 구매할 수 있다")
    void 천원으로_로또_1장을_구매할_수_있다() {
        // given
        int price = 1000;

        // when
        List<Lotto> lottos = LottoMachine.buy(price);

        // then
        assertThat(lottos).hasSize(1);
    }

    @Test
    @DisplayName("2000원으로 로또 2장을 구매할 수 있다")
    void 이천원으로_로또_2장을_구매할_수_있다() {
        // given
        int price = 2000;

        // when
        List<Lotto> lottos = LottoMachine.buy(price);

        // then
        assertThat(lottos).hasSize(2);
    }

    @ParameterizedTest
    @ValueSource(ints = {1000, 2000, 3000, 5000, 10000})
    @DisplayName("구매 금액에 따라 올바른 개수의 로또를 구매한다")
    void 구매_금액에_따라_올바른_개수의_로또를_구매한다(int price) {
        // when
        List<Lotto> lottos = LottoMachine.buy(price);

        // then
        int expectedCount = price / 1000;
        assertThat(lottos).hasSize(expectedCount);
    }

    @Test
    @DisplayName("1000원 미만의 금액으로는 로또를 구매할 수 없다")
    void 천원_미만의_금액으로는_로또를_구매할_수_없다() {
        // given
        int price = 500;

        // when
        List<Lotto> lottos = LottoMachine.buy(price);

        // then
        assertThat(lottos).isEmpty();
    }

    @Test
    @DisplayName("1500원으로는 로또 1장만 구매할 수 있다")
    void 천오백원으로는_로또_1장만_구매할_수_있다() {
        // given
        int price = 1500;

        // when
        List<Lotto> lottos = LottoMachine.buy(price);

        // then
        assertThat(lottos).hasSize(1);
    }

    @Test
    @DisplayName("0원으로는 로또를 구매할 수 없다")
    void 영원으로는_로또를_구매할_수_없다() {
        // given
        int price = 0;

        // when
        List<Lotto> lottos = LottoMachine.buy(price);

        // then
        assertThat(lottos).isEmpty();
    }

    @Test
    @DisplayName("구매한 각 로또는 6개의 번호를 가진다")
    void 구매한_각_로또는_6개의_번호를_가진다() {
        // given
        int price = 3000;

        // when
        List<Lotto> lottos = LottoMachine.buy(price);

        // then
        assertThat(lottos).allMatch(lotto -> lotto.getNumbers().size() == 6);
    }

    @Test
    @DisplayName("구매한 각 로또의 번호는 1부터 45 사이의 숫자이다")
    void 구매한_각_로또의_번호는_1부터_45_사이의_숫자이다() {
        // given
        int price = 3000;

        // when
        List<Lotto> lottos = LottoMachine.buy(price);

        // then
        assertThat(lottos).allMatch(lotto ->
                lotto.getNumbers().stream()
                        .allMatch(number -> number >= 1 && number <= 45)
        );
    }

    @Test
    @DisplayName("구매한 각 로또의 번호는 중복되지 않는다")
    void 구매한_각_로또의_번호는_중복되지_않는다() {
        // given
        int price = 3000;

        // when
        List<Lotto> lottos = LottoMachine.buy(price);

        // then
        assertThat(lottos).allMatch(lotto ->
                lotto.getNumbers().stream().distinct().count() == 6
        );
    }

    @Test
    @DisplayName("여러 번 구매 시 매번 새로운 로또 리스트 객체를 반환한다")
    void 여러_번_구매_시_매번_새로운_로또_리스트_객체를_반환한다() {
        // given
        int price = 2000;

        // when
        List<Lotto> lottos1 = LottoMachine.buy(price);
        List<Lotto> lottos2 = LottoMachine.buy(price);

        // then
        assertThat(lottos1).isNotSameAs(lottos2);
    }
}
