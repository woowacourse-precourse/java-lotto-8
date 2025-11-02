package lotto.service;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;
import java.util.List;
import java.util.Set;
import java.util.HashSet;
import lotto.domain.Lotto;
import lotto.domain.LottoResult;
import lotto.domain.LottoRank;

class LottoServiceTest {

    @DisplayName("구입 금액이 1000원 단위의 양수이면 구매가능 로또 개수를 계산한다.")
    @Test
    void 정상입력시_구매가능개수_계산() {
        assertThat(LottoService.calculateLottoCount(8000)).isEqualTo(8);
    }

    @DisplayName("구매 개수만큼 로또 번호를 생성한다.")
    @Test
    void 정상입력시_구매개수만큼_로또번호_생성() {
        assertThat(LottoService.generateLottoNumbers(8)).hasSize(8);
    }

    @DisplayName("각 로또 번호는 1~45 범위이며 중복이 없다.")
    @Test
    void 각_로또_번호는_1_부터_45_범위이며_중복X() {
        List<Lotto> lottos = LottoService.generateLottoNumbers(3);
        for (Lotto lotto : lottos) {
            List<Integer> nums = lotto.getNumbers();
            assertThat(nums).allMatch(n -> n >= 1 && n <= 45);
            Set<Integer> set = new HashSet<>(nums);
            assertThat(set).hasSize(6);
        }
    }

    @DisplayName("각 로또 번호는 오름차순으로 정렬되어 있다.")
    @Test
    void 각_로또_번호는_오름차순으로_정렬() {
        List<Lotto> lottos = LottoService.generateLottoNumbers(3);
        for (Lotto lotto : lottos) {
            List<Integer> nums = lotto.getNumbers();
            assertThat(nums).isSorted();
        }
    }

    @DisplayName("당첨금이 없는 경우 수익률은 0.0이다.")
    @Test
    void 당첨금없으면_수익률_0() {
        LottoResult result = new LottoResult();
        int money = 10000;
        
        double profit = LottoService.calculateProfit(result, money);
        
        assertThat(profit).isEqualTo(0.0);
    }

    @DisplayName("1등 당첨 시 수익률을 정확히 계산한다.")
    @Test
    void 일등_당첨_수익률_계산() {
        LottoResult result = new LottoResult();
        result.add(LottoRank.FIRST);
        int money = 1000;
        
        double profit = LottoService.calculateProfit(result, money);
        
        assertThat(profit).isEqualTo(200_000_000.0);
    }

    @DisplayName("수익률이 소수점을 포함하는 경우 소수점 둘째 자리에서 반올림한다.")
    @Test
    void 수익률_소수점_반올림_검증() {
        LottoResult result = new LottoResult();
        result.add(LottoRank.FIFTH);
        int money = 3000;
        
        double profit = LottoService.calculateProfit(result, money);
        
        assertThat(profit).isEqualTo(166.67);
    }

    

}