package domain;

import org.junit.jupiter.api.Test;

import java.util.List;

import static domain.DomainError.LOTTO_NULL_ERROR;
import static domain.DomainError.LOTTO_NUMS_INAPPROPRIATE_ERROR;
import static org.assertj.core.api.Assertions.*;

class LottoTest {

    @Test
    void 로또_생성_검증_테스트_null_체크() {
        // given
        List<Integer> list = null;

        // when  // then
        assertThatIllegalArgumentException()
                .isThrownBy(() -> new Lotto(list))
                .withMessage(LOTTO_NULL_ERROR.getMessage());
    }

    @Test
    void 로또_생성_검증_테스트_번호_개수_부족() {
        // given
        List<Integer> list = List.of(1, 2, 3, 4, 5);

        // when  // then
        assertThatIllegalArgumentException()
                .isThrownBy(() -> new Lotto(list))
                .withMessage(LOTTO_NUMS_INAPPROPRIATE_ERROR.getMessage());
    }

    @Test
    void 로또_번호_정렬_테스트() {
        // given
        List<Integer> list1 = List.of(6, 3, 2, 1, 4, 5);
        List<Integer> list2 = List.of(1, 2, 3, 4, 5, 6);

        // when
        Lotto lotto1 = new Lotto(list1);
        Lotto lotto2 = new Lotto(list2);

        // then
        assertThat(lotto1.toString()).isEqualTo(lotto2.toString());
    }

    @Test
    void 로또_번호_equals_테스트() {
        // given
        List<Integer> list1 = List.of(6, 3, 2, 1, 4, 5);
        List<Integer> list2 = List.of(1, 2, 3, 4, 5, 6);

        // when
        Lotto lotto1 = new Lotto(list1);
        Lotto lotto2 = new Lotto(list2);

        // then
        assertThat(lotto1.equals(lotto2)).isTrue();
        assertThat(lotto1).isEqualTo(lotto2);
    }

    @Test
    void 로또_번호_hashCode_테스트() {
        // given
        List<Integer> list1 = List.of(6, 3, 2, 1, 4, 5);
        List<Integer> list2 = List.of(1, 2, 3, 4, 5, 6);

        // when
        Lotto lotto1 = new Lotto(list1);
        Lotto lotto2 = new Lotto(list2);

        // then
        assertThat(lotto1.hashCode()).isEqualTo(lotto2.hashCode());
    }

    @Test
    void 로또_번호_toString_테스트() {
        // given
        List<Integer> list = List.of(6, 3, 2, 1, 4, 5);

        // when
        Lotto lotto = new Lotto(list);

        // then
        assertThat(lotto.toString()).isEqualTo("[1, 2, 3, 4, 5, 6]");
    }

    @Test
    void 로또_번호_당첨_테스트_번호_포함() {
        // given
        Lotto lotto1 = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        Lotto lotto2 = new Lotto(List.of(3, 5, 7, 9, 11, 13));

        // when
        int count = lotto1.retainAll(lotto2);

        // then
        assertThat(count).isEqualTo(2);
    }

    @Test
    void 로또_번호_당첨_테스트_번호_미포함() {
        // given
        Lotto lotto1 = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        Lotto lotto2 = new Lotto(List.of(7, 8, 9, 10, 11, 12));

        // when
        int count = lotto1.retainAll(lotto2);

        // then
        assertThat(count).isEqualTo(0);
    }
}
