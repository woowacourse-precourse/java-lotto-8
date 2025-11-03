package lotto.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import lotto.domain.IssuedLotto;
import lotto.domain.Lotto;
import lotto.domain.PurchaseAmount;
import lotto.dto.LottoDto;
import lotto.util.ExceptionMessages;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

public class LottoServiceTest {

    private final LottoService lottoService = new LottoService();

    @DisplayName("로또 발행 수 계산")
    @ParameterizedTest
    @CsvSource({"8000,8", "1000,1", "12000,12"})
    void calculateLottoQuantity(String input, int expected) {
        PurchaseAmount purchaseAmount = new PurchaseAmount(input);
        int quantity = lottoService.calculateLottoQuantity(purchaseAmount);
        assertThat(quantity).isEqualTo(expected);
    }

    @DisplayName("로또 발행")
    @ParameterizedTest
    @ValueSource(ints = {1, 3, 5})
    void issueLotto(int quantity) {
        IssuedLotto issuedLotto = lottoService.issueLotto(quantity);
        assertThat(issuedLotto.toDto()).hasSize(quantity);
    }

    @DisplayName("중복 없는 6개의 번호 생성 확인")
    @Test
    void uniqueLottoNumber() {
        IssuedLotto issuedLotto = lottoService.issueLotto(1);
        List<LottoDto> lotto = issuedLotto.toDto();
        List<Integer> numbers = lotto.getFirst().numbers();

        assertThat(numbers).hasSize(6);
        assertThat(numbers).doesNotHaveDuplicates();
    }

    @DisplayName("당첨 번호 예외 입력 처리 확인")
    @Nested
    class winningNumberTest {

        @DisplayName("콤마 기준으로 나눴을 때 숫자가 아닌 경우")
        @Test
        void commaSeparatedNumbers() {
            assertThatThrownBy(() -> {
                lottoService.createWinningLotto("4,10,2,5,1,,7");
            }).isInstanceOf(IllegalArgumentException.class);
        }

        @DisplayName("로또 범위 내 숫자가 아닌 경우")
        @Test
        void nonLottoNumber() {
            assertThatThrownBy(() -> {
                lottoService.createWinningLotto("1,3,5,7,9,100");
            }).isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining(ExceptionMessages.MORE_THAN_MAXIMUM_LOTTO_NUMBER.get());
        }
    }

    @DisplayName("보너스 번호 입력 처리 확인")
    @Nested
    class bonusNumberTest {

        @DisplayName("입력한 로또 숫자와 겹치는 경우")
        @Test
        void duplicateBonusNumber() {
            Lotto lotto = lottoService.createWinningLotto("1,2,3,4,5,6");
            assertThatThrownBy(() -> {
                lottoService.createBonusNumber("2", lotto);
            }).isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining(ExceptionMessages.BONUS_NUMBER_DUPLICATED.get());
        }

    }
}
