package lotto.view;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;
import java.util.Map;
import lotto.Lotto;
import lotto.domain.Rank;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class OutputViewTest {
  private PrintStream originalOut;
  private ByteArrayOutputStream outputStream;

  @BeforeEach
  void setUp() {
    originalOut = System.out;
    outputStream = new ByteArrayOutputStream();
    System.setOut(new PrintStream(outputStream));
  }

  @AfterEach
  void tearDown() {
    System.setOut(originalOut);
  }

  @DisplayName("로또 구매 결과 출력 - 개수 출력")
  @Test
  void 로또_구매_결과_출력_개수_출력() {
    // given
    List<Lotto> lottos = List.of(
        new Lotto(List.of(8, 21, 23, 41, 42, 43)),
        new Lotto(List.of(3, 5, 11, 16, 32, 38))
    );

    // when
    OutputView.printPurchaseResult(lottos);

    // then
    String output = outputStream.toString();
    assertThat(output).contains("2개를 구매했습니다.");
  }

  @DisplayName("로또 구매 결과 출력 - 번호 오름차순 정렬")
  @Test
  void 로또_구매_결과_출력_번호_오름차순_정렬() {
    // given
    List<Lotto> lottos = List.of(
        new Lotto(List.of(43, 8, 21, 41, 23, 42)) // 정렬되지 않은 순서
    );

    // when
    OutputView.printPurchaseResult(lottos);

    // then
    String output = outputStream.toString();
    assertThat(output).contains("[8, 21, 23, 41, 42, 43]"); // 정렬된 순서
  }

  @DisplayName("당첨 통계 출력 - 헤더 출력")
  @Test
  void 당첨_통계_출력_헤더_출력() {
    // given
    Map<Rank, Integer> statistics = Map.of(
        Rank.FIRST, 0,
        Rank.SECOND, 0,
        Rank.THIRD, 0,
        Rank.FOURTH, 0,
        Rank.FIFTH, 1
    );

    // when
    OutputView.printWinningStatistics(statistics);

    // then
    String output = outputStream.toString();
    assertThat(output).contains("당첨 통계");
    assertThat(output).contains("---");
  }

  @DisplayName("당첨 통계 출력 - 5등 형식")
  @Test
  void 당첨_통계_출력_5등_형식() {
    // given
    Map<Rank, Integer> statistics = Map.of(
        Rank.FIRST, 0,
        Rank.SECOND, 0,
        Rank.THIRD, 0,
        Rank.FOURTH, 0,
        Rank.FIFTH, 1
    );

    // when
    OutputView.printWinningStatistics(statistics);

    // then
    String output = outputStream.toString();
    assertThat(output).contains("3개 일치 (5,000원) - 1개");
  }

  @DisplayName("당첨 통계 출력 - 4등 형식")
  @Test
  void 당첨_통계_출력_4등_형식() {
    // given
    Map<Rank, Integer> statistics = Map.of(
        Rank.FIRST, 0,
        Rank.SECOND, 0,
        Rank.THIRD, 0,
        Rank.FOURTH, 2,
        Rank.FIFTH, 0
    );

    // when
    OutputView.printWinningStatistics(statistics);

    // then
    String output = outputStream.toString();
    assertThat(output).contains("4개 일치 (50,000원) - 2개");
  }

  @DisplayName("당첨 통계 출력 - 2등 보너스 표시")
  @Test
  void 당첨_통계_출력_2등_보너스_표시() {
    // given
    Map<Rank, Integer> statistics = Map.of(
        Rank.FIRST, 0,
        Rank.SECOND, 1,
        Rank.THIRD, 0,
        Rank.FOURTH, 0,
        Rank.FIFTH, 0
    );

    // when
    OutputView.printWinningStatistics(statistics);

    // then
    String output = outputStream.toString();
    assertThat(output).contains("5개 일치, 보너스 볼 일치 (30,000,000원) - 1개");
  }

  @DisplayName("당첨 통계 출력 - 1등 형식")
  @Test
  void 당첨_통계_출력_1등_형식() {
    // given
    Map<Rank, Integer> statistics = Map.of(
        Rank.FIRST, 1,
        Rank.SECOND, 0,
        Rank.THIRD, 0,
        Rank.FOURTH, 0,
        Rank.FIFTH, 0
    );

    // when
    OutputView.printWinningStatistics(statistics);

    // then
    String output = outputStream.toString();
    assertThat(output).contains("6개 일치 (2,000,000,000원) - 1개");
  }

  @DisplayName("수익률 출력 - 정수 수익률")
  @Test
  void 수익률_출력_정수_수익률() {
    // given
    double returnRate = 62.0;

    // when
    OutputView.printReturnRate(returnRate);

    // then
    String output = outputStream.toString();
    assertThat(output).contains("총 수익률은 62.0%입니다.");
  }

  @DisplayName("수익률 출력 - 소수점 수익률")
  @Test
  void 수익률_출력_소수점_수익률() {
    // given
    double returnRate = 62.5;

    // when
    OutputView.printReturnRate(returnRate);

    // then
    String output = outputStream.toString();
    assertThat(output).contains("총 수익률은 62.5%입니다.");
  }

  @DisplayName("수익률 출력 - 0% 수익률")
  @Test
  void 수익률_출력_0퍼센트_수익률() {
    // given
    double returnRate = 0.0;

    // when
    OutputView.printReturnRate(returnRate);

    // then
    String output = outputStream.toString();
    assertThat(output).contains("총 수익률은 0.0%입니다.");
  }

  @DisplayName("수익률 출력 - 높은 수익률")
  @Test
  void 수익률_출력_높은_수익률() {
    // given
    double returnRate = 200000000.0;

    // when
    OutputView.printReturnRate(returnRate);

    // then
    String output = outputStream.toString();
    assertThat(output).contains("총 수익률은 200000000.0%입니다.");
  }
}