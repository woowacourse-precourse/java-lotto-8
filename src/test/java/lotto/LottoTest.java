package lotto;

import lotto.utils.LottoGenerator;
import lotto.views.InputView;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class LottoTest {
    @Test
    void 로또_번호의_개수가_6개가_넘어가면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 6, 7)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("로또 번호에 중복된 숫자가 있으면 예외가 발생한다.")
    @Test
    void 로또_번호에_중복된_숫자가_있으면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 5)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    // TODO: 추가 기능 구현에 따른 테스트 코드 작성

    @DisplayName("로또를 구매할 금액 입력 시 금액이 너무 적은 경우 예외가 발생한다.")
    @Test
    void 로또를_구매할_금액_입력_시_금액이_너무_적은_경우_예외가_발생한다() {
        InputView inputView = new InputView();

        assertThatThrownBy(()->inputView.validateMoney(500))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 금액이 너무 적습니다.");
    }

    @DisplayName("로또를 구매할 금액 입력 시 숫자가 아닌 값을 입력 했을 경우 예외가 발생한다.")
    @Test
    void 로또를_구매할_금액_입력_시_숫자가_아닌_값을_입력_했을_경우() {
        InputView inputView = new InputView();

        assertThatThrownBy(()->inputView.parseInput("asd"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 숫자만 입력 가능합니다.");
    }

    
    @DisplayName("구매한 로또들이 오름차순으로 정렬되어 있는지에 대한 테스트")
    @Test
    void 구매한_로또들이_오름차순으로_정렬되어_있지_않으면_예외가_발생한다() {
        int lottoCount = 5;

        List<Lotto> lottos = LottoGenerator.createLottos(lottoCount);

        for (Lotto lotto: lottos) {
            List<Integer> numbers = lotto.getNumbers();
            List<Integer> sorted = numbers.stream().sorted().toList();

            assertThat(numbers)
                    .as("로또 번호가 오름차순이어야 합니다." + numbers)
                    .isEqualTo(sorted);
        }
    }

    @DisplayName("당첨 로또 번호를 입력할 시 콤마로 구분하였는지에 대한 테스트")
    @Test
    void 당첨_로또_번호를_입력할_시_콤마로_구분되어_있지_않으면_예외가_발생한다() {
        InputView inputView = new InputView();
        String input = "1,2 , 3 ,4 , 5 6";

        String[] tokens = inputView.splitByComma(input);

        assertThatThrownBy(()->inputView.validateTokens(tokens))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 로또 번호는 숫자와 콤마(,)만 입력 가능합니다.");
    }

    @DisplayName("당첨 로또 번호를 입력할 시 1부터 45 사이의 숫자인지에 대한 테스트")
    @Test
    void 당첨_로또_번호를_입력할_시_1부터_45_사이의_숫자가_아니면_예외가_발생한다() {
        InputView inputView = new InputView();

        assertThatThrownBy(()-> inputView.validateNumber(55))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");

    }

    @DisplayName("당첨 로또 번호를 입력할 시 숫자가 아닌 값을 입력 했을 경우에 대한 테스트")
    @Test
    void 당첨_로또_번호를_입력할_시_숫자가_아닌_값을_입력_했을_경우_예외가_발생한다() {
        InputView inputView = new InputView();

        assertThatThrownBy(()->inputView.parseInput("asd"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 숫자만 입력 가능합니다.");
    }

    @DisplayName("보너스 번호 입력 시 이미 당첨 로또 번호에 있는 값인지에 대한 테스트")
    @Test
    void 보너스_번호_입력_시_이미_당첨_로또_번호에_있는_값이면_예외가_발생한다() {
        InputView inputView = new InputView();
        Lotto answer = new Lotto(List.of(1,2,3,4,5,6));
        int bonus = 6;

        assertThatThrownBy(()->inputView.validateBonusNumberDuplicate(answer, bonus))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 이미 당첨 번호에 있는 번호입니다.");
    }

    @DisplayName("보너스 번호 입력 시 로또 번호 범위 외의 값인지에 대한 테스트")
    @Test
    void 보너스_번호_입력_시_로또_번호_범위_외의_값인지에_대한_테스트() {
        InputView inputView = new InputView();
        int bonus = 55;

        assertThatThrownBy(()->inputView.validateNumber(bonus))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
    }

    @DisplayName("보너스 번호 입력 시 숫자가 아닌 값을 입력 했을 경우에 대한 테스트 작성")
    @Test
    void 보너스_번호_입력_시_숫자가_아닌_값을_입력_했을_경우_예외_발생() {
        InputView inputView = new InputView();
        String bonus = "asd";

        assertThatThrownBy(() -> inputView.parseInput(bonus))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 숫자만 입력 가능합니다.");
    }
}
