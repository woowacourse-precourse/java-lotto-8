package lotto.service;

import lotto.domain.Rank;
import lotto.dto.LottoDTO;
import lotto.dto.PurchasedLottosDTO;
import lotto.dto.StatisticsDTO;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class LottoServiceTest {

    private final LottoService lottoService = new LottoService();

    @DisplayName("성공: 구입 금액만큼 로또 발행 후 DTO 반환 성공")
    @Test
    void purchaseLottoSuccess() {
        String purchaseAmountInput = "5000";
        PurchasedLottosDTO dto = lottoService.purchaseLottos(purchaseAmountInput);

        assertThat(dto.getAmount()).isEqualTo(5);
        assertThat(dto.lottos()).hasSize(5);
        assertThat(dto.lottos().get(0).numbers()).hasSize(6);
    }

    @DisplayName("실패: 1000원 단위 입력이 아님")
    @Test
    void purchaseLottosInvalidInput() {
        String InvalidAmountInput = "1500";

        assertThatThrownBy(() -> lottoService.purchaseLottos(InvalidAmountInput))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("성공: 수익률 계산 후 DTO 반환 성공")
    @Test
    void calculateStatisticSuccess() {
        PurchasedLottosDTO testLottosDTO = new PurchasedLottosDTO(
                List.of(new LottoDTO(List.of(1, 2, 3, 10, 11, 12)))
        );
        String winningNumbers = "1, 2, 3, 4, 5, 6";
        String bonusNumber = "7";

        StatisticsDTO statisticsDTO = lottoService.calculateStatistics(testLottosDTO, winningNumbers, bonusNumber);

        assertThat(statisticsDTO.results().get(Rank.FIFTH)).isEqualTo(1);
        assertThat(statisticsDTO.results().get(Rank.FIRST)).isEqualTo(0);
        assertThat(statisticsDTO.roi()).isEqualTo(500.0);
    }

    @DisplayName("실패: 보너스 번호가 당첨 번호와 중복")
    @Test
    void claculateStatisticsDuplicateBonus() {
        PurchasedLottosDTO lottosDTO = lottoService.purchaseLottos("1000");
        String winningNumbers = "1, 2, 3, 4, 5, 6";
        String bonusNumber = "6";

        assertThatThrownBy(() -> lottoService.calculateStatistics(lottosDTO, winningNumbers, bonusNumber))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
