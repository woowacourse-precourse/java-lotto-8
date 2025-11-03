package lotto.service;

import lotto.Lotto;
import lotto.LottoRank;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.*;

class LottoServiceTest {
    private LottoService lottoService = new LottoService();

    @DisplayName("로또 구입 금액이 1000원 단위가 아닐 경우 예외 발생한다.")
    @Test
    void 로또_구입_금액이_1000원_단위가_아니면_예외가_발생한다() {
        assertThatThrownBy(() -> lottoService.validateCost(3300))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("로또 구입 금액이 1000원 단위이면 예외가 발생하지 않는다.")
    @Test
    void 로또_구입_금액이_1000원_단위이면_예외가_발생하지_않는다() {
        assertThatCode(() -> lottoService.validateCost(2000))
                .doesNotThrowAnyException();
    }

    @DisplayName("로또 구입 금액에 해당하는 만큼 로또를 발행한다.")
    @Test
    void 금액만큼_로또의_개수가_정상적으로_발행된다() {
        List<Lotto> lottos = lottoService.generateLottos(8000);
        assertThat(lottos).hasSize(8);
    }

    @DisplayName("발행된 로또는 중복없이 6개의 번호로 발행된다.")
    @Test
    void 발행된_로또는_중복없이_발행된다() {
        List<Lotto> lottos = lottoService.generateLottos(8000);
        assertThat(lottos.get(0)
                .getNumbers())
                .hasSize(6)
                .doesNotHaveDuplicates();
    }

    @DisplayName("당첨 번호의 범위가 1~45 범위를 벗어나면 예외를 발생한다.")
    @Test
    void 당첨_번호가_범위를_벗어나면_예외가_발생한다() {
        assertThatThrownBy(() -> lottoService.validateLottoRange(List.of(1,2,3,4,5,67)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("보너스 번호의 범위가 1~45 범위를 벗어나면 예외를 발생한다.")
    @Test
    void 보너스_번호가_범위를_벗어나면_예외가_발생한다() {
        assertThatThrownBy(() -> lottoService.validateBonusRange(47))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("당첨 번호의 로또 번호는 중복된 숫자가 있으면 예외가 발생한다.")
    @Test
    void 당첨_번호의_로또_번호에_중복된_숫자가_있으면_예외가_발생한다() {
        assertThatThrownBy(() -> lottoService.validateWinningNumbers(List.of(1,2,2,3,4,5)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("보너스 번호가 당첨 번호에 있으면 예외가 발생한다.")
    @Test
    void 보너스_번호가_당첨_번호에_있으면_예외가_발생한다() {
        assertThatThrownBy(() -> lottoService.validateBonusNumber(List.of(1,2,3,4,5,6), 6))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("발행된 로또를 당첨 번호와 보너스 번호와 비교해서 등수 및 총금액이 계산된다. ")
    @Test
    void 발행된_로또를_당첨_번호와_보너스_번호와_비교해서_계산() {
        List<Lotto> lottos = List.of(new Lotto(List.of(1,2,3,4,5,6)));
        Map<LottoRank, Integer> result = lottoService.calculatorLotto(lottos, List.of(1,2,3,7,8,9), 10);
        assertThat(result.get(LottoRank.MATCH_4)).isEqualTo(1);
    }

    @DisplayName("당첨된 로또의 총금액이 계산된다.")
    @Test
    void calculateRate() {
        Map<LottoRank, Integer> resultCount = Map.of(LottoRank.MATCH_4, 1);
        double rate = lottoService.calculateRate(resultCount, 1);
        assertThat(rate).isEqualTo(500.0);
    }
}