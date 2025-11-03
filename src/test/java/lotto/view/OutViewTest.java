package lotto.view;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;
import lotto.model.Lotto;
import lotto.model.LottoRank;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class OutViewTest {
    OutView outView = new OutView();

    @Test
    @DisplayName("입력값이 들어오면 %d개를 구매했습니다 가 출력되어야 한다.")
    void formatPurchaseCount() {
        Assertions.assertThat(outView.formatPurchaseCount(5)).isEqualTo("5개를 구매했습니다.");
    }

    @Test
    @DisplayName("구매 갯수만큼 로또들을 출력해야한다.")
    void formatPurchasedLottos() {
        List<Lotto> lottos = new ArrayList<>();
        lottos.add(new Lotto(List.of(1, 2, 3, 4, 5, 6)));
        lottos.add(new Lotto(List.of(7, 8, 9, 10, 11, 12)));

        String expectedResult = "[1, 2, 3, 4, 5, 6]\n[7, 8, 9, 10, 11, 12]\n";
        Assertions.assertThat(outView.formatPurchasedLottos(lottos)).isEqualTo(expectedResult);
    }

    @Test
    @DisplayName("2등일 땐 5개 일치, 보너스 볼 일치 (30,000,000원) - 1개 가 출력되어야 한다.")
    void formatSecondRankMessage() {
        LottoRank lottoRank = LottoRank.findRank(5, true);
        String expectedResult = "5개 일치, 보너스 볼 일치 (30,000,000원) - 1개";
        Assertions.assertThat(outView.formatRankMessage(lottoRank, 1)).isEqualTo(expectedResult);
    }

    @Test
    @DisplayName("2등이 아닐 떈 %d개 일치 (%s원) - %d개 가 출력되어야 한다.")
    void formatRankMessage() {
        LottoRank first = LottoRank.findRank(6, false);
        LottoRank third = LottoRank.findRank(5, false);
        LottoRank fourth = LottoRank.findRank(4, false);
        LottoRank fifth = LottoRank.findRank(3, false);

        String expectedFirst = "6개 일치 (2,000,000,000원) - 1개";
        String expectedThird = "5개 일치 (1,500,000원) - 1개";
        String expectedFourth = "4개 일치 (50,000원) - 1개";
        String expectedFifth = "3개 일치 (5,000원) - 1개";

        Assertions.assertThat(outView.formatRankMessage(first, 1)).isEqualTo(expectedFirst);
        Assertions.assertThat(outView.formatRankMessage(third, 1)).isEqualTo(expectedThird);
        Assertions.assertThat(outView.formatRankMessage(fourth, 1)).isEqualTo(expectedFourth);
        Assertions.assertThat(outView.formatRankMessage(fifth, 1)).isEqualTo(expectedFifth);
    }

    @Test
    @DisplayName("숫자가 들어오면 총 수익률은 x.x%입니다. 가 출력되어야 한다.")
    void formatTotalProfitRate() {
        String expectedResult = "총 수익률은 62.5%입니다.";
        Assertions.assertThat(outView.formatTotalProfitRate(62.5)).isEqualTo(expectedResult);
    }
}