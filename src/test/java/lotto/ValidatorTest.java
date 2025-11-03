package lotto;

import lotto.exception.Validator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

public class ValidatorTest {
    @DisplayName("양의 정수 파싱 성공, 실패 테스트")
    @Test
    void parsePositiveInt() {
        assertThat(Validator.parsePositiveInt(" 123 ")).isEqualTo(123);

        assertThatThrownBy(() -> Validator.parsePositiveInt("0"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]");

        assertThatThrownBy(() -> Validator.parsePositiveInt("-1"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]");

        assertThatThrownBy(() -> Validator.parsePositiveInt("abc"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]");
    }

    @DisplayName("구입 금액은 테스트")
    @Test
    void validateAmount() {
        Validator.validateAmount(8000);
        assertThatThrownBy(() -> Validator.validateAmount(8500))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]");
    }

    @DisplayName("쉼표 기준 6개 숫자 파싱 및 범위, 중복 검증 테스트")
    @Test
    void parseWinNumber_and_validate() {
        List<Integer> ok = Validator.parseWinNumber("1,2,3,4,5,6");
        Validator.validateSize(ok);
        Validator.validateNoDuplicates(ok);

        assertThatThrownBy(() -> Validator.parseWinNumber("1,2,3,4,5"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]");

        assertThatThrownBy(() -> Validator.validateNumberRange(List.of(0, 2, 3, 4, 5, 6)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]");

        assertThatThrownBy(() -> Validator.validateNoDuplicates(List.of(1, 2, 3, 4, 5, 5)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]");
    }

    @DisplayName("보너스 번호는 당첨 번호와 중복 테스트")
    @Test
    void validateNoDuplicates() {
        assertThatThrownBy(() -> Validator.validateNoDuplicates(List.of(1, 2, 3, 4, 5, 6), 6))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]");
    }
}
