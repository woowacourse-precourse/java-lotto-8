package lotto.service;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import lotto.domain.Lotto;
import lotto.domain.PurchaseAmount;
import lotto.dto.LottoDto;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

public class LottoServiceTest {

    private final LottoService lottoService = new LottoService();

    @DisplayName("로또 발행 수 계산")
    @ParameterizedTest
    @CsvSource({"8000,8", "1000,1", "12000,12"})
    void calculateLottoQuantity(String input, int expected){
        PurchaseAmount purchaseAmount = new PurchaseAmount(input);
        int quantity = lottoService.calculateLottoQuantity(purchaseAmount);
        assertThat(quantity).isEqualTo(expected);
    }

    @DisplayName("로또 DTO 리스트 발행")
    @ParameterizedTest
    @ValueSource(ints = {1,3,5})
    void issueLotto(int quantity){
        List<LottoDto> issuedLotto = lottoService.issueLotto(quantity);
        assertThat(issuedLotto).hasSize(quantity);
    }

    @DisplayName("중복 없는 6개의 번호 생성 확인")
    @Test
    void uniqueLottoNumber(){
        List<LottoDto> issuedLotto = lottoService.issueLotto(1);
        LottoDto lotto = issuedLotto.get(0);
        List<Integer> numbers = lotto.getNumbers();

        assertThat(numbers).hasSize(6);
        assertThat(numbers).doesNotHaveDuplicates();
    }
}
