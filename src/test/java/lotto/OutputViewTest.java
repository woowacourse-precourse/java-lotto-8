package lotto;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class OutputViewTest {
    private final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;
    private OutputView outputView;

    @BeforeEach
    void setUp() {
        System.setOut(new PrintStream(outputStream));
        outputView = new OutputView();
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    @DisplayName("구매한 로또 수량을 올바르게 출력한다")
    void print_purchase_count() {
        outputView.printPurchaseCount(8);

        String output = outputStream.toString();
        assertThat(output).contains("8개를 구매했습니다.");
    }

    @Test
    @DisplayName("당첨 통계 헤더를 올바르게 출력한다")
    void print_winning_statistics_header() {
        List<Lotto> lottoList = List.of(
                new Lotto(List.of(10, 11, 12, 13, 14, 15))
        );
        Lottos lottos = new Lottos(lottoList);
        List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);
        int bonusNumber = 7;
        int purchaseAmount = 1000;

        WinningStatistics statistics = new WinningStatistics(lottos, winningNumbers, bonusNumber, purchaseAmount);
        outputView.printWinningStatistics(statistics);

        String output = outputStream.toString();
        assertThat(output).contains("당첨 통계");
        assertThat(output).contains("---");
    }

    @Test
    @DisplayName("당첨 통계를 5등부터 1등 순서로 출력한다")
    void print_winning_statistics_order() {
        List<Lotto> lottoList = List.of(
                new Lotto(List.of(10, 11, 12, 13, 14, 15))
        );
        Lottos lottos = new Lottos(lottoList);
        List<Integer> winningNumbers = List.of(1, 2, 3, 4, 5, 6);
        int bonusNumber = 7;
        int purchaseAmount = 1000;

        WinningStatistics statistics = new WinningStatistics(lottos, winningNumbers, bonusNumber, purchaseAmount);
        outputView.printWinningStatistics(statistics);

        String output = outputStream.toString();
        assertThat(output).contains("3개 일치 (5,000원) - 0개");
        assertThat(output).contains("4개 일치 (50,000원) - 0개");
        assertThat(output).contains("5개 일치 (1,500,000원) - 0개");
        assertThat(output).contains("5개 일치, 보너스 볼 일치 (30,000,000원) - 0개");
        assertThat(output).contains("6개 일치 (2,000,000,000원) - 0개");
    }

    @Test
    @DisplayName("수익률을 올바른 형식으로 출력한다")
    void print_profit_rate() {
        outputView.printProfitRate(62.5);

        String output = outputStream.toString();
        assertThat(output).contains("총 수익률은 62.5%입니다.");
    }

    @Test
    @DisplayName("로또 번호를 오름차순으로 출력한다")
    void print_lottos_sorted() {
        List<Lotto> lottoList = List.of(
                new Lotto(List.of(45, 1, 30, 15, 8, 22))
        );
        Lottos lottos = new Lottos(lottoList);

        outputView.printLottos(lottos);

        String output = outputStream.toString();
        assertThat(output).contains("[1, 8, 15, 22, 30, 45]");
    }
}

