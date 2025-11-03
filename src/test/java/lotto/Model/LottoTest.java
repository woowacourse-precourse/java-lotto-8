package lotto.Model;

import java.util.stream.Stream;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertEquals;

class LottoTest {
    private static final String DELIMITER = ",";
    WinningLotto winningLotto;
    Lotto lotto;

    @BeforeEach
    void setUp() {
        winningLotto = new WinningLotto(List.of(1, 2, 3, 4, 5, 6), 7);
    }

    @Test
    void 로또_번호의_개수가_6개보다_적으면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5)))
                .isInstanceOf(IllegalArgumentException.class);
    }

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

    @Test
    void 로또_번호가_1부터_45사이가_아니면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(0, 2, 3, 4, 5, 6)))
                .isInstanceOf(IllegalArgumentException.class);

        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 46)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {
        "1,12,13,14,15,16",
        "1,2,13,14,15,16",
        "1,2,3,14,15,16",
        "1,2,3,4,15,16",
        "1,2,3,4,5,16",
        "1,2,3,4,5,6",
        "1,2,3,4,5,7"
    })
    void 로또_당첨_개수를_확인한다(String input) {
        List<Integer> numbers = Stream.of(input.split(DELIMITER))
            .map(Integer::parseInt)
            .toList();

        lotto = new Lotto(numbers);
        Rank rank = lotto.getRank(winningLotto.winningNumbers(), winningLotto.bonusNumber());

        if (input.equals("1,12,13,14,15,16")) {
            assertEquals(Rank.MISS, rank);
        }
        if (input.equals("1,2,13,14,15,16")) {
            assertEquals(Rank.MISS, rank);
        }
        if (input.equals("1,2,3,14,15,16")) {
            assertEquals(Rank.FIFTH, rank);
        }
        if (input.equals("1,2,3,4,15,16")) {
            assertEquals(Rank.FOURTH, rank);
        }
        if (input.equals("1,2,3,4,5,16")) {
            assertEquals(Rank.THIRD, rank);
        }
        if (input.equals("1,2,3,4,5,6")) {
            assertEquals(Rank.FIRST, rank);
        }
        if (input.equals("1,2,3,4,5,7")) {
            assertEquals(Rank.SECOND, rank);
        }
    }

    @Test
    void 로또_번호를_정상적으로_생성한다() {
        lotto = new Lotto(List.of(10, 20, 30, 40, 41, 42));
        List<Integer> expectedNumbers = List.of(10, 20, 30, 40, 41, 42);
        List<Integer> actualNumbers = lotto.getNumbers();
        assertEquals(expectedNumbers, actualNumbers);
    }
}
