package lotto.presentation;

import lotto.application.message.ErrorMessage;
import lotto.presentation.dto.LottoNumbersDTO;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThatCode;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

class LottoNumbersDTOTest {

    @Nested
    @DisplayName("정상 생성 테스트")
    class ValidCase {

        @Test
        @DisplayName("6개의 당첨 번호와 1개의 보너스 번호가 유효할 경우 예외가 발생하지 않는다")
        void 정상_생성() {
            assertThatCode(() ->
                    new LottoNumbersDTO(List.of(1, 2, 3, 4, 5, 6), 7)
            ).doesNotThrowAnyException();
        }
    }

    @Nested
    @DisplayName("예외 발생 테스트")
    class InvalidCases {

        @Test
        @DisplayName("당첨 번호가 6개가 아닐 경우 예외 발생")
        void 당첨번호_개수_유효성() {
            assertThatThrownBy(() ->
                    new LottoNumbersDTO(List.of(1, 2, 3, 4, 5), 6)
            ).isInstanceOf(IllegalArgumentException.class)
                    .hasMessage(ErrorMessage.INVALID_WINNING_SIZE.getMessage());
        }

        @Test
        @DisplayName("당첨 번호에 중복이 있을 경우 예외 발생")
        void 당첨번호_중복_유효성() {
            assertThatThrownBy(() ->
                    new LottoNumbersDTO(List.of(1, 2, 3, 4, 5, 5), 6)
            ).isInstanceOf(IllegalArgumentException.class)
                    .hasMessage(ErrorMessage.DUPLICATED_WINNING_NUMBER.getMessage());
        }

        @Test
        @DisplayName("당첨 번호가 1~45 범위를 벗어날 경우 예외 발생")
        void 당첨번호_범위_유효성() {
            assertThatThrownBy(() ->
                    new LottoNumbersDTO(List.of(0, 2, 3, 4, 5, 6), 7)
            ).isInstanceOf(IllegalArgumentException.class)
                    .hasMessage(ErrorMessage.INVALID_NUMBER_RANGE.getMessage());
        }

        @Test
        @DisplayName("보너스 번호가 1~45 범위를 벗어날 경우 예외 발생")
        void 보너스번호_범위_유효성() {
            assertThatThrownBy(() ->
                    new LottoNumbersDTO(List.of(1, 2, 3, 4, 5, 6), 50)
            ).isInstanceOf(IllegalArgumentException.class)
                    .hasMessage(ErrorMessage.INVALID_BONUS_RANGE.getMessage());
        }

        @Test
        @DisplayName("보너스 번호가 당첨 번호와 중복될 경우 예외 발생")
        void 당첨번호_보너스번호_중복_유효성() {
            assertThatThrownBy(() ->
                    new LottoNumbersDTO(List.of(1, 2, 3, 4, 5, 6), 6)
            ).isInstanceOf(IllegalArgumentException.class)
                    .hasMessage(ErrorMessage.DUPLICATED_WITH_BONUS.getMessage());
        }
    }
}
