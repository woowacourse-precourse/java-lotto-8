package lotto.domain;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class LottoTest {
    private static final LottoNumber LOTTO_NUMBER_1 = LottoNumber.from("1");
    private static final LottoNumber LOTTO_NUMBER_2 = LottoNumber.from("2");
    private static final LottoNumber LOTTO_NUMBER_3 = LottoNumber.from("3");
    private static final LottoNumber LOTTO_NUMBER_4 = LottoNumber.from("4");
    private static final LottoNumber LOTTO_NUMBER_5 = LottoNumber.from("5");
    private static final LottoNumber LOTTO_NUMBER_6 = LottoNumber.from("6");
    private static final LottoNumber LOTTO_NUMBER_7 = LottoNumber.from("7");
    private static final LottoNumber LOTTO_NUMBER_8 = LottoNumber.from("8");
    private static final LottoNumber LOTTO_NUMBER_9 = LottoNumber.from("9");

    @Test
    void 로또_번호의_개수가_6개가_넘어가면_예외가_발생한다() {
        assertThatThrownBy(() -> Lotto.of(List.of(
                LOTTO_NUMBER_1,
                LOTTO_NUMBER_2,
                LOTTO_NUMBER_3,
                LOTTO_NUMBER_4,
                LOTTO_NUMBER_5,
                LOTTO_NUMBER_6,
                LOTTO_NUMBER_7)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 로또 번호는 6개여야 합니다");
    }

    @Test
    void 로또_번호의_개수가_6개보다_적으면_예외가_발생한다() {
        assertThatThrownBy(() -> Lotto.of(List.of(
                LOTTO_NUMBER_1,
                LOTTO_NUMBER_2,
                LOTTO_NUMBER_3,
                LOTTO_NUMBER_4,
                LOTTO_NUMBER_5))).isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 로또 번호는 6개여야 합니다");
    }

    @Test
    void 로또_번호에_중복된_숫자가_있으면_예외가_발생한다() {
        assertThatThrownBy(() -> Lotto.of(List.of(
                LOTTO_NUMBER_1,
                LOTTO_NUMBER_2,
                LOTTO_NUMBER_3,
                LOTTO_NUMBER_5,
                LOTTO_NUMBER_5))).isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 로또 번호는 중복될 수 없습니다");
    }

    @Test
    void 당첨_번호와_일치하는_번호의_개수를_반환한다() {
        Lotto lotto = Lotto.of(List.of(
                LOTTO_NUMBER_1,
                LOTTO_NUMBER_2,
                LOTTO_NUMBER_3,
                LOTTO_NUMBER_4,
                LOTTO_NUMBER_5,
                LOTTO_NUMBER_6
        ));

        Lotto winningLotto = Lotto.of(List.of(
                LOTTO_NUMBER_4,
                LOTTO_NUMBER_5,
                LOTTO_NUMBER_6,
                LOTTO_NUMBER_7,
                LOTTO_NUMBER_8,
                LOTTO_NUMBER_9
        ));

        int count = lotto.matchNumbers(winningLotto);
        assertThat(count).isEqualTo(3);
    }

    @Test
    void 로또_번호에_보너스_번호가_포함되어_있으면_true를_반환한다() {
        Lotto lotto = Lotto.of(List.of(
                LOTTO_NUMBER_1,
                LOTTO_NUMBER_2,
                LOTTO_NUMBER_3,
                LOTTO_NUMBER_4,
                LOTTO_NUMBER_5,
                LOTTO_NUMBER_6
        ));

        boolean result = lotto.hasBonusNumber(LOTTO_NUMBER_6);

        assertThat(result).isTrue();
    }

    @Test
    void 로또_번호에_보너스_번호가_포함되어_있지_않으면_false를_반환한다() {
        Lotto lotto = Lotto.of(List.of(
                LOTTO_NUMBER_1,
                LOTTO_NUMBER_2,
                LOTTO_NUMBER_3,
                LOTTO_NUMBER_4,
                LOTTO_NUMBER_5,
                LOTTO_NUMBER_6
        ));

        boolean result = lotto.hasBonusNumber(LOTTO_NUMBER_7);

        assertThat(result).isFalse();
    }
}
