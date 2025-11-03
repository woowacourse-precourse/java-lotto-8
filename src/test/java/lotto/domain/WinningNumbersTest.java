package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import lotto.Lotto;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class WinningNumbersTest {

  @DisplayName("당첨 번호 6개 검증")
  @Test
  void 당첨_번호_6개_검증() {
    // given & when & then
    assertThatThrownBy(() -> new WinningNumbers(List.of(1, 2, 3, 4, 5), 7))
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("[ERROR]");

    assertThatThrownBy(() -> new WinningNumbers(List.of(1, 2, 3, 4, 5, 6, 7), 8))
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("[ERROR]");
  }

  @DisplayName("당첨 번호 범위 검증 (1~45)")
  @Test
  void 당첨_번호_범위_검증() {
    // given & when & then
    assertThatThrownBy(() -> new WinningNumbers(List.of(0, 2, 3, 4, 5, 6), 7))
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("[ERROR]");

    assertThatThrownBy(() -> new WinningNumbers(List.of(1, 2, 3, 4, 5, 46), 7))
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("[ERROR]");
  }

  @DisplayName("당첨 번호 중복 검증")
  @Test
  void 당첨_번호_중복_검증() {
    // given & when & then
    assertThatThrownBy(() -> new WinningNumbers(List.of(1, 2, 3, 4, 5, 5), 7))
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("[ERROR]");
  }

  @DisplayName("보너스 번호 범위 검증 (1~45)")
  @Test
  void 보너스_번호_범위_검증() {
    // given & when & then
    assertThatThrownBy(() -> new WinningNumbers(List.of(1, 2, 3, 4, 5, 6), 0))
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("[ERROR]");

    assertThatThrownBy(() -> new WinningNumbers(List.of(1, 2, 3, 4, 5, 6), 46))
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("[ERROR]");
  }

  @DisplayName("보너스 번호와 당첨 번호 중복 방지")
  @Test
  void 보너스_번호와_당첨_번호_중복_방지() {
    // given & when & then
    assertThatThrownBy(() -> new WinningNumbers(List.of(1, 2, 3, 4, 5, 6), 6))
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("[ERROR]");
  }

  @DisplayName("6개 일치 시 1등 판정")
  @Test
  void 여섯개_일치시_1등_판정() {
    // given
    WinningNumbers winningNumbers = new WinningNumbers(List.of(1, 2, 3, 4, 5, 6), 7);
    Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));

    // when
    Rank rank = winningNumbers.match(lotto);

    // then
    assertThat(rank).isEqualTo(Rank.FIRST);
  }

  @DisplayName("5개 일치 + 보너스 일치 시 2등 판정")
  @Test
  void 다섯개_일치_보너스_일치시_2등_판정() {
    // given
    WinningNumbers winningNumbers = new WinningNumbers(List.of(1, 2, 3, 4, 5, 6), 7);
    Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 7)); // 5개 일치 + 보너스

    // when
    Rank rank = winningNumbers.match(lotto);

    // then
    assertThat(rank).isEqualTo(Rank.SECOND);
  }

  @DisplayName("5개 일치 시 3등 판정")
  @Test
  void 다섯개_일치시_3등_판정() {
    // given
    WinningNumbers winningNumbers = new WinningNumbers(List.of(1, 2, 3, 4, 5, 6), 7);
    Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 8)); // 5개 일치

    // when
    Rank rank = winningNumbers.match(lotto);

    // then
    assertThat(rank).isEqualTo(Rank.THIRD);
  }

  @DisplayName("4개 일치 시 4등 판정")
  @Test
  void 네개_일치시_4등_판정() {
    // given
    WinningNumbers winningNumbers = new WinningNumbers(List.of(1, 2, 3, 4, 5, 6), 7);
    Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 8, 9)); // 4개 일치

    // when
    Rank rank = winningNumbers.match(lotto);

    // then
    assertThat(rank).isEqualTo(Rank.FOURTH);
  }

  @DisplayName("3개 일치 시 5등 판정")
  @Test
  void 세개_일치시_5등_판정() {
    // given
    WinningNumbers winningNumbers = new WinningNumbers(List.of(1, 2, 3, 4, 5, 6), 7);
    Lotto lotto = new Lotto(List.of(1, 2, 3, 8, 9, 10)); // 3개 일치

    // when
    Rank rank = winningNumbers.match(lotto);

    // then
    assertThat(rank).isEqualTo(Rank.FIFTH);
  }

  @DisplayName("2개 이하 일치 시 미당첨")
  @Test
  void 두개_이하_일치시_미당첨() {
    // given
    WinningNumbers winningNumbers = new WinningNumbers(List.of(1, 2, 3, 4, 5, 6), 7);
    Lotto lotto = new Lotto(List.of(1, 2, 8, 9, 10, 11)); // 2개 일치

    // when
    Rank rank = winningNumbers.match(lotto);

    // then
    assertThat(rank).isEqualTo(Rank.MISS);
  }
}