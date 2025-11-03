package lotto.domain;

import java.util.List;
import java.util.stream.Stream;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class LottoTest {

    @ParameterizedTest
    @ValueSource(strings = {"1,2,3,4,5,6", "1, 2, 3, 4, 5, 6"})
    void 팩토리메서드_fromInput으로_문자열을_받아_인스턴스를_생성한다() {
        // given
        String givenLottoNumbers = "1,2,3,4,5,6";

        // when
        Lotto lotto = Lotto.fromInput(givenLottoNumbers);

        // then
        assertThat(lotto.getNumbers()).hasSize(6);
    }

    @Test
    void 팩토리메서드_from으로_LottoNumber_리스트를_받아_인스턴스를_생성한다() {
        // given
        List<LottoNumber> numbers = Stream.of(1, 2, 3, 4, 5, 6)
                .map(LottoNumber::from)
                .toList();

        // when
        Lotto lotto = Lotto.from(numbers);

        // then
        assertThat(lotto.getNumbers()).hasSize(6);
    }

    @Test
    void 로또_번호의_개수가_6개가_넘어가면_예외가_발생한다() {
        // given
        String givenLottoNumbers = "1,2,3,4,5,6,7";

        // when & then
        assertThatThrownBy(() -> Lotto.fromInput(givenLottoNumbers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("로또 번호는 6개여야 합니다.");
    }

    @DisplayName("로또 번호에 중복된 숫자가 있으면 예외가 발생한다.")
    @Test
    void 로또_번호에_중복된_숫자가_있으면_예외가_발생한다() {
        // given
        String givenLottoNumbers = "1,2,3,4,5,5";

        // when & then
        assertThatThrownBy(() -> Lotto.fromInput(givenLottoNumbers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("로또 번호는 중복일 수 없습니다.");
    }

    @Test
    void 팩토리메서드_generateRandomLotto로_랜덤로또번호를_가진_인스턴스를_생성한다() {
        // when
        Lotto lotto = Lotto.generateRandomLotto();

        // then
        assertThat(lotto.getNumbers()).hasSize(6);
    }

    @ParameterizedTest
    @ValueSource(strings = {"1,2,3,4,5", "1,2,3,4", "1,2,3", "1,2", "1"})
    void 로또_번호가_6개_미만이면_예외가_발생한다(String input) {
        // when & then
        assertThatThrownBy(() -> Lotto.fromInput(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("로또 번호는 6개여야 합니다.");
    }

    @ParameterizedTest
    @ValueSource(strings = {"일,이,삼,사,오,육", "1,2,3,4,5,육"})
    void 로또번호에_숫자가_아닌_문자가_들어오면_예외가_발생한다(String input) {
        // when & then
        assertThatThrownBy(() -> Lotto.fromInput(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("숫자를 입력해야 합니다.");
    }

    @ParameterizedTest
    @ValueSource(strings = {"1,2,3,4,5, ", " "})
    void 로또번호에_공백이_들어오면_예외가_발생한다(String input) {
        // when & then
        assertThatThrownBy(() -> Lotto.fromInput(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("숫자를 입력해야 합니다.");
    }
}
