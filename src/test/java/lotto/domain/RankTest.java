package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class RankTest {

  @DisplayName("6개 일치 시 1등 판정")
  @Test
  void 여섯개_일치하면_1등() {
    // given & when
    Rank rank = Rank.valueOf(6, false);

    // then
    assertThat(rank).isEqualTo(Rank.FIRST);
    assertThat(rank.getPrize()).isEqualTo(2_000_000_000);
  }

  @DisplayName("5개 일치 + 보너스 볼 일치 시 2등 판정")
  @Test
  void 다섯개_일치_보너스_맞으면_2등() {
    // given & when
    Rank rank = Rank.valueOf(5, true);

    // then
    assertThat(rank).isEqualTo(Rank.SECOND);
    assertThat(rank.getPrize()).isEqualTo(30_000_000);
  }

  @DisplayName("5개 일치 시 3등 판정")
  @Test
  void 다섯개_일치하면_3등() {
    // given & when
    Rank rank = Rank.valueOf(5, false);

    // then
    assertThat(rank).isEqualTo(Rank.THIRD);
    assertThat(rank.getPrize()).isEqualTo(1_500_000);
  }

  @DisplayName("4개 일치 시 4등 판정")
  @Test
  void 네개_일치하면_4등() {
    // given & when
    Rank rank = Rank.valueOf(4, false);

    // then
    assertThat(rank).isEqualTo(Rank.FOURTH);
    assertThat(rank.getPrize()).isEqualTo(50_000);
  }

  @DisplayName("3개 일치 시 5등 판정")
  @Test
  void 세개_일치하면_5등() {
    // given & when
    Rank rank = Rank.valueOf(3, false);

    // then
    assertThat(rank).isEqualTo(Rank.FIFTH);
    assertThat(rank.getPrize()).isEqualTo(5_000);
  }

  @DisplayName("2개 이하 일치 시 미당첨")
  @Test
  void 두개_이하_일치하면_미당첨() {
    // given & when
    Rank rank1 = Rank.valueOf(2, false);
    Rank rank2 = Rank.valueOf(1, false);
    Rank rank3 = Rank.valueOf(0, false);

    // then
    assertThat(rank1).isEqualTo(Rank.MISS);
    assertThat(rank2).isEqualTo(Rank.MISS);
    assertThat(rank3).isEqualTo(Rank.MISS);
    assertThat(rank1.getPrize()).isEqualTo(0);
  }

  @DisplayName("보너스 볼은 5개 일치할 때만 의미있음")
  @Test
  void 보너스볼은_5개일치때만_의미있음() {
    // given & when
    Rank rank6WithBonus = Rank.valueOf(6, true);
    Rank rank4WithBonus = Rank.valueOf(4, true);

    // then
    assertThat(rank6WithBonus).isEqualTo(Rank.FIRST); // 6개면 보너스 무의미
    assertThat(rank4WithBonus).isEqualTo(Rank.FOURTH); // 4개면 보너스 무의미
  }
}