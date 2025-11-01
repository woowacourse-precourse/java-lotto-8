package lotto.view;

import lotto.domain.Lotto;
import lotto.domain.LottoResult;
import lotto.domain.Rank;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class OutputViewTest {
    private OutputView outputView;
    private ByteArrayOutputStream outputStream;
    private PrintStream originalOut;

    @BeforeEach
    void setUp() {
        outputView = new OutputView();
        outputStream = new ByteArrayOutputStream();
        originalOut = System.out;
        System.setOut(new PrintStream(outputStream));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @DisplayName("로또 구매 결과를 출력한다.")
    @Test
    void 로또_구매_결과를_출력한다() {
        // given
        List<Lotto> lottos = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),
                new Lotto(List.of(7, 8, 9, 10, 11, 12))
        );

        // when
        outputView.printPurchaseResult(lottos);

        // then
        String output = outputStream.toString();
        assertThat(output).contains("2개를 구매했습니다.");
        assertThat(output).contains("[1, 2, 3, 4, 5, 6]");
        assertThat(output).contains("[7, 8, 9, 10, 11, 12]");
    }

    @DisplayName("당첨 통계를 출력한다.")
    @Test
    void 당첨_통계를_출력한다() {
        // given
        LottoResult lottoResult = new LottoResult();
        lottoResult.addRank(Rank.FIFTH);
        lottoResult.addRank(Rank.FOURTH);
        double profitRate = 62.5;

        // when
        outputView.printStatistics(lottoResult, profitRate);

        // then
        String output = outputStream.toString();
        assertThat(output).contains("당첨 통계");
        assertThat(output).contains("3개 일치 (5,000원) - 1개");
        assertThat(output).contains("4개 일치 (50,000원) - 1개");
        assertThat(output).contains("총 수익률은 62.5%입니다.");
    }

    @DisplayName("수익률이 소수점 첫째 자리까지 출력된다.")
    @Test
    void 수익률이_소수점_첫째_자리까지_출력된다() {
        // given
        LottoResult lottoResult = new LottoResult();
        lottoResult.addRank(Rank.FIFTH);
        double profitRate = 62.5;

        // when
        outputView.printStatistics(lottoResult, profitRate);

        // then
        String output = outputStream.toString();
        assertThat(output).contains("62.5%");
    }

    @DisplayName("모든 등수의 당첨 내역이 출력된다.")
    @Test
    void 모든_등수의_당첨_내역이_출력된다() {
        // given
        LottoResult lottoResult = new LottoResult();
        double profitRate = 0.0;

        // when
        outputView.printStatistics(lottoResult, profitRate);

        // then
        String output = outputStream.toString();
        assertThat(output).contains("3개 일치 (5,000원) - 0개");
        assertThat(output).contains("4개 일치 (50,000원) - 0개");
        assertThat(output).contains("5개 일치 (1,500,000원) - 0개");
        assertThat(output).contains("5개 일치, 보너스 볼 일치 (30,000,000원) - 0개");
        assertThat(output).contains("6개 일치 (2,000,000,000원) - 0개");
    }
}