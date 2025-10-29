package lotto.service;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

class LottoServiceTest {
    @Test
    void 정상입력시_구매가능개수_계산() {
        assertThat(LottoService.calculateLottoCount(8000)).isEqualTo(8);
    }
}