package lotto.adapter.parser;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;

import lotto.domain.model.Money;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class StringInputParserTest {

    private final StringInputParser parser = new StringInputParser();

    @Nested
    @DisplayName("구매 금액 파싱")
    class ParseMoney {

        @ParameterizedTest(name = "[{index}] 잘못된 금액 입력: \"{0}\" → 예외")
        @ValueSource(strings = {
                "", " ", "   ",
                "-1000", "+1000",
                "1,000", "1_000",
                "abc", "10oo",
                "\t1000", "1000\n"
        })
        void invalid_inputs_throw(String text) {
            assertThatThrownBy(() -> parser.parseMoney(text))
                    .isInstanceOf(IllegalArgumentException.class);
        }

        @ParameterizedTest(name = "[{index}] 유효 금액 입력: \"{0}\" → 생성 성공")
        @ValueSource(strings = {"1000", "8000", "001000", "0008000"})
        void valid_inputs_ok(String text) {
            Money money = parser.parseMoney(text);
            assertThat(money.value()).isEqualTo(Long.parseLong(text.replaceFirst("^0+(?!$)", "")));
            // 위 비교는 선행 0 제거 후 long 변환(“001000” → 1000)
        }

        @Test
        @DisplayName("1000단위가 아니면 예외")
        void not_multiple_of_thousand() {
            assertThatThrownBy(() -> parser.parseMoney("1400"))
                    .isInstanceOf(IllegalArgumentException.class);
        }
    }

    @Nested
    @DisplayName("당첨 6개 번호 파싱(쉼표 구분)")
    class ParseWinningSix {

        @Test
        @DisplayName("정상 입력은 6개 정수 리스트로 반환(패딩/공백 허용, 내부 정렬은 강제하지 않음)")
        void ok() {
            List<Integer> nums = parser.parseWinningSix("1, 02, 3 , 4,05,6");
            assertThat(nums).containsExactlyInAnyOrder(1,2,3,4,5,6);
        }

        @ParameterizedTest(name = "[{index}] 개수 6개가 아니면 예외: \"{0}\"")
        @ValueSource(strings = {"1,2,3,4,5", "1,2,3,4,5,6,7"})
        void size_must_be_6(String text) {
            assertThatThrownBy(() -> parser.parseWinningSix(text))
                    .isInstanceOf(IllegalArgumentException.class);
        }

        @ParameterizedTest(name = "[{index}] 숫자 아님/빈 토큰 → 예외: \"{0}\"")
        @ValueSource(strings = {"1,2,3,,5,6", "1,2,3,4,5,a"})
        void non_numeric_or_empty_token(String text) {
            assertThatThrownBy(() -> parser.parseWinningSix(text))
                    .isInstanceOf(IllegalArgumentException.class);
        }

        @ParameterizedTest(name = "[{index}] 범위(1~45) 위반 → 예외: \"{0}\"")
        @ValueSource(strings = {"0,2,3,4,5,6", "1,2,3,4,5,46", "-1,2,3,4,5,6"})
        void out_of_range(String text) {
            assertThatThrownBy(() -> parser.parseWinningSix(text))
                    .isInstanceOf(IllegalArgumentException.class);
        }

        @Test
        @DisplayName("의미 동일 값(“01”과 “1”)은 중복으로 간주 → 예외")
        void padded_duplicates_are_duplicates() {
            assertThatThrownBy(() -> parser.parseWinningSix("01,1,2,3,4,5"))
                    .isInstanceOf(IllegalArgumentException.class);
        }
    }

    @Nested
    @DisplayName("보너스 번호 파싱(단일 숫자)")
    class ParseBonus {

        @Test
        @DisplayName("정상 입력은 정수 반환")
        void ok() {
            int bonus = parser.parseBonus("07", List.of(1,2,3,4,5,6));
            assertThat(bonus).isEqualTo(7);
        }

        @ParameterizedTest(name = "[{index}] 숫자 아님/공백/부호/콤마 → 예외: \"{0}\"")
        @ValueSource(strings = {"", " ", "-7", "+7", "7,", "a7"})
        void invalid_bonus_text(String text) {
            assertThatThrownBy(() -> parser.parseBonus(text, List.of(1,2,3,4,5,6)))
                    .isInstanceOf(IllegalArgumentException.class);
        }

        @ParameterizedTest(name = "[{index}] 범위(1~45) 위반 → 예외: \"{0}\"")
        @ValueSource(strings = {"0", "46", "-1"})
        void out_of_range(String text) {
            assertThatThrownBy(() -> parser.parseBonus(text, List.of(1,2,3,4,5,6)))
                    .isInstanceOf(IllegalArgumentException.class);
        }

        @Test
        @DisplayName("보너스는 당첨 6개와 중복 불가 → 예외")
        void bonus_must_not_duplicate_main() {
            assertThatThrownBy(() -> parser.parseBonus("06", List.of(1,2,3,4,5,6)))
                    .isInstanceOf(IllegalArgumentException.class);
        }
    }
}
