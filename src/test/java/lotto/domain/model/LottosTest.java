package lotto.domain.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

class LottosTest {

    private static Lotto lotto(int a, int b, int c, int d, int e, int f) {
        return new Lotto(List.of(a, b, c, d, e, f));
    }

    @Nested
    @DisplayName("생성 검증")
    class CreationValidation {

        @Test
        @DisplayName("null 입력은 예외")
        void null_list_throws() {
            assertThatThrownBy(() -> Lottos.of(null))
                    .isInstanceOf(IllegalArgumentException.class);
        }

        @Test
        @DisplayName("빈 목록(구매 0장)은 예외")
        void empty_list_throws() {
            assertThatThrownBy(() -> Lottos.of(List.of()))
                    .isInstanceOf(IllegalArgumentException.class);
        }

        @Test
        @DisplayName("목록 내 null 요소는 예외")
        void null_element_throws() {
            List<Lotto> list = new ArrayList<>();
            list.add(lotto(1, 2, 3, 4, 5, 6));
            list.add(null);
            assertThatThrownBy(() -> Lottos.of(list))
                    .isInstanceOf(IllegalArgumentException.class);
        }

        @Test
        @DisplayName("유효 목록이면 생성 성공 및 크기 일치")
        void success_with_valid_list() {
            List<Lotto> list = List.of(
                    lotto(1, 2, 3, 4, 5, 6),
                    lotto(7, 8, 9, 10, 11, 12)
            );
            Lottos lottos = Lottos.of(list);
            assertThat(lottos.count()).isEqualTo(2);
        }
    }

    @Nested
    @DisplayName("방어적 복사 & 불변 보장")
    class DefensiveCopy {

        @Test
        @DisplayName("생성 후 원본 변경이 내부에 영향 없음")
        void original_list_change_does_not_affect_internal() {
            List<Lotto> original = new ArrayList<>();
            original.add(lotto(1, 2, 3, 4, 5, 6));

            Lottos lottos = Lottos.of(original);

            // 원본 변경 시도
            original.add(lotto(7, 8, 9, 10, 11, 12));

            assertThat(lottos.count()).isEqualTo(1);
            assertThat(lottos.view().size()).isEqualTo(1);
        }

        @Test
        @DisplayName("외부 노출 컬렉션은 수정 불가(불변 뷰)")
        void exposed_collection_is_unmodifiable() {
            Lottos lottos = Lottos.of(List.of(
                    lotto(1, 2, 3, 4, 5, 6),
                    lotto(7, 8, 9, 10, 11, 12)
            ));

            List<Lotto> view = lottos.view();
            assertThatThrownBy(() -> view.add(lotto(13, 14, 15, 16, 17, 18)))
                    .isInstanceOf(UnsupportedOperationException.class);
        }
    }

    @Nested
    @DisplayName("조회 동작")
    class Accessors {

        @Test
        @DisplayName("view()는 입력 순서를 보존한다")
        void view_preserves_insertion_order() {
            Lotto a = lotto(1, 2, 3, 4, 5, 6);
            Lotto b = lotto(7, 8, 9, 10, 11, 12);
            Lottos lottos = Lottos.of(List.of(a, b));

            List<Lotto> view = lottos.view();
            assertThat(view.get(0)).isSameAs(a);
            assertThat(view.get(1)).isSameAs(b);
        }
    }
}
