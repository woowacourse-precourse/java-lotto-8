package lotto.Model;

import static lotto.Constant.LottoConstant.*;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class WinningLottoTest {
    private static final String DELIMITER = ",";
    WinningLotto winningLotto;

    @BeforeEach
    void setUp() {
    }

    @ParameterizedTest
    @ValueSource(strings = {
        "1,2,3,4,5,6",
        "10,20,30,40,41,42",
        "7,14,21,28,35,42"
    })
    @DisplayName("로또 당첨 번호 유효성 검사 테스트")
    void WinningLotto_ValidTest(String input) {
        List<Integer> numbers = Stream.of(input.split(DELIMITER))
            .map(Integer::parseInt)
            .toList();

        assertDoesNotThrow(() -> {
            winningLotto = new WinningLotto(numbers, 8);
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {
        "1,2,3,4,5",                // 5개 숫자
        "1,2,3,4,5,6,7",            // 7개 숫자
        "0,2,3,4,5,6",              // 범위 벗어남
        "1,2,3,4,5,46",             // 범위 벗어남
        "1,2,3,4,5,5",              // 중복 숫자
    })
    @DisplayName("로또 당첨 번호 유효성 검사 실패 테스트")
    void WinningLotto_InvalidTest(String input) {
        List<Integer> numbers = Stream.of(input.split(DELIMITER))
            .map(Integer::parseInt)
            .toList();

        org.junit.jupiter.api.Assertions.assertThrows(IllegalArgumentException.class, () -> {
            winningLotto = new WinningLotto(numbers, 8);
        });
    }
}
