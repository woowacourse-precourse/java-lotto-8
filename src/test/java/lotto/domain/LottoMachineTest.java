package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.Map;
import lotto.Lotto;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class LottoMachineTest {

  @DisplayName("로또 생성 - 요청한 개수만큼 생성")
  @Test
  void 로또_생성_요청한_개수만큼_생성() {
    // given
    LottoMachine lottoMachine = new LottoMachine();
    int count = 3;

    // when
    List<Lotto> lottos = lottoMachine.generateLottos(count);

    // then
    assertThat(lottos).hasSize(count);
  }

  @DisplayName("로또 생성 - 각 로또는 6개의 번호를 가짐")
  @Test
  void 로또_생성_각_로또는_6개의_번호를_가짐() {
    // given
    LottoMachine lottoMachine = new LottoMachine();

    // when
    List<Lotto> lottos = lottoMachine.generateLottos(5);

    // then
    for (Lotto lotto : lottos) {
      assertThat(lotto.getNumbers()).hasSize(6);
    }
  }

  @DisplayName("로또 생성 - 각 로또 번호는 1~45 범위")
  @Test
  void 로또_생성_각_로또_번호는_1_45_범위() {
    // given
    LottoMachine lottoMachine = new LottoMachine();

    // when
    List<Lotto> lottos = lottoMachine.generateLottos(3);

    // then
    for (Lotto lotto : lottos) {
      List<Integer> numbers = lotto.getNumbers();
      for (int number : numbers) {
        assertThat(number).isBetween(1, 45);
      }
    }
  }

  @DisplayName("당첨 통계 계산 - 모든 등수 0개로 초기화")
  @Test
  void 당첨_통계_계산_모든_등수_0개로_초기화() {
    // given
    LottoMachine lottoMachine = new LottoMachine();
    List<Lotto> lottos = List.of(
        new Lotto(List.of(1, 2, 3, 4, 5, 6))
    );
    WinningNumbers winningNumbers = new WinningNumbers(List.of(10, 11, 12, 13, 14, 15), 16);

    // when
    Map<Rank, Integer> statistics = lottoMachine.calculateWinningStatistics(lottos, winningNumbers);

    // then
    assertThat(statistics.get(Rank.FIRST)).isEqualTo(0);
    assertThat(statistics.get(Rank.SECOND)).isEqualTo(0);
    assertThat(statistics.get(Rank.THIRD)).isEqualTo(0);
    assertThat(statistics.get(Rank.FOURTH)).isEqualTo(0);
    assertThat(statistics.get(Rank.FIFTH)).isEqualTo(0);
    assertThat(statistics).doesNotContainKey(Rank.MISS); // MISS는 통계에 포함하지 않음
  }

  @DisplayName("당첨 통계 계산 - 5등 1개")
  @Test
  void 당첨_통계_계산_5등_1개() {
    // given
    LottoMachine lottoMachine = new LottoMachine();
    List<Lotto> lottos = List.of(
        new Lotto(List.of(1, 2, 3, 10, 11, 12)), // 3개 일치 = 5등
        new Lotto(List.of(20, 21, 22, 23, 24, 25)) // 미당첨
    );
    WinningNumbers winningNumbers = new WinningNumbers(List.of(1, 2, 3, 4, 5, 6), 7);

    // when
    Map<Rank, Integer> statistics = lottoMachine.calculateWinningStatistics(lottos, winningNumbers);

    // then
    assertThat(statistics.get(Rank.FIFTH)).isEqualTo(1);
    assertThat(statistics.get(Rank.FOURTH)).isEqualTo(0);
  }

  @DisplayName("당첨 통계 계산 - 2등 1개")
  @Test
  void 당첨_통계_계산_2등_1개() {
    // given
    LottoMachine lottoMachine = new LottoMachine();
    List<Lotto> lottos = List.of(
        new Lotto(List.of(1, 2, 3, 4, 5, 7)) // 5개 일치 + 보너스 = 2등
    );
    WinningNumbers winningNumbers = new WinningNumbers(List.of(1, 2, 3, 4, 5, 6), 7);

    // when
    Map<Rank, Integer> statistics = lottoMachine.calculateWinningStatistics(lottos, winningNumbers);

    // then
    assertThat(statistics.get(Rank.SECOND)).isEqualTo(1);
    assertThat(statistics.get(Rank.FIRST)).isEqualTo(0);
  }

  @DisplayName("수익률 계산 - 5등 1개, 5000원 당첨")
  @Test
  void 수익률_계산_5등_1개_5000원_당첨() {
    // given
    LottoMachine lottoMachine = new LottoMachine();
    Map<Rank, Integer> statistics = Map.of(
        Rank.FIRST, 0,
        Rank.SECOND, 0,
        Rank.THIRD, 0,
        Rank.FOURTH, 0,
        Rank.FIFTH, 1
    );
    int purchaseAmount = 8000; // 8장 구매

    // when
    double returnRate = lottoMachine.calculateReturnRate(statistics, purchaseAmount);

    // then
    assertThat(returnRate).isEqualTo(62.5); // 5000 / 8000 * 100 = 62.5%
  }

  @DisplayName("수익률 계산 - 1등 1개, 완전 대박")
  @Test
  void 수익률_계산_1등_1개_완전_대박() {
    // given
    LottoMachine lottoMachine = new LottoMachine();
    Map<Rank, Integer> statistics = Map.of(
        Rank.FIRST, 1,
        Rank.SECOND, 0,
        Rank.THIRD, 0,
        Rank.FOURTH, 0,
        Rank.FIFTH, 0
    );
    int purchaseAmount = 1000; // 1장 구매

    // when
    double returnRate = lottoMachine.calculateReturnRate(statistics, purchaseAmount);

    // then
    assertThat(returnRate).isEqualTo(200000000.0); // 2,000,000,000 / 1000 * 100
  }

  @DisplayName("수익률 계산 - 모든 미당첨, 0%")
  @Test
  void 수익률_계산_모든_미당첨_0퍼센트() {
    // given
    LottoMachine lottoMachine = new LottoMachine();
    Map<Rank, Integer> statistics = Map.of(
        Rank.FIRST, 0,
        Rank.SECOND, 0,
        Rank.THIRD, 0,
        Rank.FOURTH, 0,
        Rank.FIFTH, 0
    );
    int purchaseAmount = 5000;

    // when
    double returnRate = lottoMachine.calculateReturnRate(statistics, purchaseAmount);

    // then
    assertThat(returnRate).isEqualTo(0.0);
  }

  @DisplayName("수익률 계산 - 소수점 둘째 자리에서 반올림")
  @Test
  void 수익률_계산_소수점_둘째_자리에서_반올림() {
    // given
    LottoMachine lottoMachine = new LottoMachine();
    Map<Rank, Integer> statistics = Map.of(
        Rank.FIRST, 0,
        Rank.SECOND, 0,
        Rank.THIRD, 0,
        Rank.FOURTH, 0,
        Rank.FIFTH, 1
    );
    int purchaseAmount = 3000; // 3장 구매, 5000원 당첨

    // when
    double returnRate = lottoMachine.calculateReturnRate(statistics, purchaseAmount);

    // then
    // 5000 / 3000 * 100 = 166.666... → 166.7%로 반올림
    assertThat(returnRate).isEqualTo(166.7);
  }
}