package lotto.domain;


import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;


class LottoShopTest {

    private LottoShop lottoShop;

    @BeforeEach
    void init() {
        WinningResult winningResult = new WinningResult();
        LottoService lottoService = new LottoService(winningResult);
        lottoShop = new LottoShop(lottoService);
    }



    @ParameterizedTest
    @ValueSource(ints = {1200, 1400, 4200})
    @DisplayName("로또 구입 금액이 1000원 단위가 아닐 경우 예외가 발생해야한다.")
    void 로또_구입_금액이_1000원_단위가_아닐_경우_예외가_발생해야한다(int amount) {
        Assertions.assertThatThrownBy(() -> lottoShop.purchaseLotto(amount))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("1000원 단위로 구매가 가능합니다.");
    }


    @ParameterizedTest
    @CsvSource(value = {"2000, 2", "3000, 3", "4000, 4"})
    @DisplayName("로또 구입 금액이 1000원 단위일 경우 티켓의 개수가 금액에 맞게 반환되어야한다.")
    void 로또_구입_금액이_1000원_단위일_경우_티켓의_개수가_금액에_맞게_반환되어야한다(int amount, int expected) {
        Assertions.assertThat(lottoShop.purchaseLotto(amount))
                .isEqualTo(expected);
    }

}