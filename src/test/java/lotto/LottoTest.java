package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertAll;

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

    @DisplayName("로또 자동 생성 시 요청한 개수만큼 로또를 생성한다.")
    @Test
    void 자동_생성된_로또_개수를_검증한다() {
        int totalCount = 5;

        List<List<Integer>> lottos = Application.extractLottoNumbers(totalCount);

        assertThat(lottos).hasSize(totalCount);
    }

    @DisplayName("로또 자동 생성 시 각 로또는 1~45 사이의 중복되지 않은 6개의 숫자여야 한다.")
    @Test
    void 자동_생성된_로또_번호_형태를_검증한다() {
        int totalCount = 5;

        List<List<Integer>> lottos = Application.extractLottoNumbers(totalCount);

        for (List<Integer> lotto : lottos) {
            assertThat(lotto).hasSize(6);
            assertThat(lotto).doesNotHaveDuplicates();
            assertThat(lotto).allMatch(number -> number >= 1 && number <= 45);
        }
    }


    @DisplayName("구입 금액을 1000으로 나눈 값만큼 로또를 구매한다.")
    @Test
    void 구입_금액에_해당하는_수량만큼_로또를_구매한다() {
        int count = Application.getPurchaseableLottoNum(8000);

        assertThat(count).isEqualTo(8);
    }

}
