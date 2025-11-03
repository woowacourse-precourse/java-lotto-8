package lotto.service;

import java.util.List;
import java.util.stream.Stream;
import lotto.domain.Lotto;
import lotto.domain.Lottos;
import lotto.dto.StatisticsDTO;
import lotto.dto.WinningNumberDTO;
import lotto.strategy.FixedNumberGenerator;
import lotto.strategy.NumberGenerator;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class LottoServiceTest {

    private LottoService lottoService;

    @BeforeEach
    void setUp() {
        NumberGenerator generator = new FixedNumberGenerator();
        this.lottoService = new LottoService(generator);
    }

    @DisplayName("1000원을 내면 하나의 로또를 구매한다.")
    @Test
    void purchase_oneLotto() {
        Lottos lottos = lottoService.purchaseLottos(1000);

        Assertions.assertThat(lottos.size()).isEqualTo(1);
        Assertions.assertThat(lottos.toDto().getFirst().numbers()).isEqualTo(List.of(1, 2, 3, 4, 5, 6));
    }

    @DisplayName("10000원을 내면 열개의 로또를 구매한다.")
    @Test
    void purchase_tenLottos() {
        Lottos lottos = lottoService.purchaseLottos(10000);

        Assertions.assertThat(lottos.size()).isEqualTo(10);
    }

    @DisplayName("수익률을 계산하여 DTO로 전달한다.")
    @ParameterizedTest
    @MethodSource("provideLottosAndExpectedProfitRate")
    void calculate_statisticsAndProfitRate(Lottos lottos, WinningNumberDTO winningDTO, double expectedProfitRate) {
        StatisticsDTO statisticsDTO = lottoService.calculateStatistics(lottos, winningDTO, lottos.size() * 1000);

        Assertions.assertThat(statisticsDTO.profitRate()).isEqualTo(expectedProfitRate);
    }

    private static Stream<Arguments> provideLottosAndExpectedProfitRate() {
        WinningNumberDTO winningDTO = new WinningNumberDTO(List.of(1, 2, 3, 4, 5, 6), 7);

        Lottos scenarioOne = new Lottos(List.of(
                new Lotto(List.of(1, 2, 3, 7, 8, 9)),
                new Lotto(List.of(11, 12, 13, 14, 15, 16)),
                new Lotto(List.of(11, 12, 13, 14, 15, 16)),
                new Lotto(List.of(11, 12, 13, 14, 15, 16)),
                new Lotto(List.of(11, 12, 13, 14, 15, 16)),
                new Lotto(List.of(11, 12, 13, 14, 15, 16)),
                new Lotto(List.of(11, 12, 13, 14, 15, 16)),
                new Lotto(List.of(11, 12, 13, 14, 15, 16)),
                new Lotto(List.of(11, 12, 13, 14, 15, 16)),
                new Lotto(List.of(11, 12, 13, 14, 15, 16))
        ));

        Lottos scenarioTwo = new Lottos(List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6))
        ));

        return Stream.of(
                Arguments.of(scenarioOne, winningDTO, 50.0),
                Arguments.of(scenarioTwo, winningDTO, 200000000.0)
        );
    }
}
