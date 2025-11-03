package lotto.game;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.HashMap;
import java.util.Map;
import lotto.error.GameException;
import lotto.lotto.LottoRank;
import org.assertj.core.api.SoftAssertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

class LottoStaticsTest {

    private SoftAssertions softly;

    @BeforeEach
    void setUp() {
        softly = new SoftAssertions();
    }

    @Nested
    @DisplayName("생성자 테스트")
    class ConstructorTest {
        @Test
        @DisplayName("로또 티켓 데이터가 비어있을 때 예외를 던진다")
        void shouldThrowExceptionWhenDataIsEmpty() {
            // given
            HashMap<LottoRank, Long> ticketData = new HashMap<>();
            Money purchaseCost = new Money(1000);

            // when
            // then
            assertThatThrownBy(() -> new LottoStatics(ticketData, purchaseCost))
                    .isInstanceOf(GameException.class)
                    .hasMessage("[ERROR] 로또 티켓 데이터가 비었습니다.");
        }

        @Test
        @DisplayName("유효한 데이터로 LottoStatics 객체를 생성할 수 있다")
        void shouldCreateLottoStaticsWhenValidDataProvided() {
            // given
            Map<LottoRank, Long> ticketData = new HashMap<>();
            Money purchaseCost = new Money(1000);

            ticketData.put(LottoRank.FIFTH, 1L);

            // when
            LottoStatics lottoStatics = new LottoStatics(ticketData, purchaseCost);

            // then
            assertThat(lottoStatics).isNotNull();
        }
    }

    @Nested
    @DisplayName("calculateProfitRatio() 테스트")
    class CalculateProfitRatioTest {
        @Test
        @DisplayName("모든 등수의 로또 당첨금으로 수익률을 정확히 계산한다")
        void shouldCalculateProfitRatioWithAllRanksWhenAllRankDataProvided() {
            // given
            Map<LottoRank, Long> ticketData = new HashMap<>();
            Money purchaseCost = new Money(1_000_000);

            ticketData.put(LottoRank.FIRST, 1L);
            ticketData.put(LottoRank.SECOND, 2L);
            ticketData.put(LottoRank.THIRD, 3L);
            ticketData.put(LottoRank.FOURTH, 4L);
            ticketData.put(LottoRank.FIFTH, 5L);

            LottoStatics lottoStatics = new LottoStatics(ticketData, purchaseCost);
            // when
            Double profitRatio = lottoStatics.calculateProfitRatio();

            // then
            softly.assertThat(profitRatio)
                    .isNotNull();
            softly.assertThat(profitRatio)
                    .isEqualTo(206472.5);
            softly.assertAll();
        }

        @Test
        @DisplayName("당첨된 로또가 없을 시 0 수익률을 얻는다")
        void shouldCalculateProfitRatioWhenMissRankDataProvided() {
            // given
            Map<LottoRank, Long> ticketData = new HashMap<>();
            Money purchaseCost = new Money(100_000);

            ticketData.put(LottoRank.MISS, 10L);

            LottoStatics lottoStatics = new LottoStatics(ticketData, purchaseCost);

            // when
            Double profitRatio = lottoStatics.calculateProfitRatio();

            // then
            softly.assertThat(profitRatio)
                    .isNotNull();
            softly.assertThat(profitRatio)
                    .isEqualTo(0.0);
            softly.assertAll();
        }

        @Test
        @DisplayName("1등 당첨 시 높은 수익률을 얻는다")
        void shouldCalculateHighProfitRatioWhenFirstRankDataProvided() {
            // given
            Map<LottoRank, Long> ticketData = new HashMap<>();
            Money purchaseCost = new Money(1_000);

            ticketData.put(LottoRank.FIRST, 1L);

            LottoStatics lottoStatics = new LottoStatics(ticketData, purchaseCost);

            // when
            Double profitRatio = lottoStatics.calculateProfitRatio();

            // then
            softly.assertThat(profitRatio)
                    .isNotNull();
            softly.assertThat(profitRatio)
                    .isEqualTo(200000000.0);
            softly.assertAll();
        }
    }

}
