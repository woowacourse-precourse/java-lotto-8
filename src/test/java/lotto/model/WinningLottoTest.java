package lotto.model;

import lotto.error.ErrorMessages;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class WinningLottoTest {

    private static List<Integer> nums(int... ns) {
        return java.util.Arrays.stream(ns).boxed().toList();
    }

    @Test
    @DisplayName("정상 생성: 6개, 범위/중복 OK → 내부 리스트는 불변")
    void create_success_and_unmodifiable() {
        WinningLotto wl = new WinningLotto(nums(1, 2, 3, 4, 5, 6), 7);
        assertThat(wl.getWinningNumbers()).containsExactly(1, 2, 3, 4, 5, 6);
        assertThat(wl.getBonusNumber()).isEqualTo(7);
        assertThatThrownBy(() -> wl.getWinningNumbers().add(99))
                .isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    @DisplayName("당첨 번호가 6개가 아니면 예외")
    void invalid_size_throws() {
        assertThatThrownBy(() -> new WinningLotto(nums(1, 2, 3, 4, 5), 7))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]")
                .hasMessage(ErrorMessages.INVALID_LOTTO_NUMBER_COUNT);
        assertThatThrownBy(() -> new WinningLotto(nums(1, 2, 3, 4, 5, 6, 7), 8))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]")
                .hasMessage(ErrorMessages.INVALID_LOTTO_NUMBER_COUNT);
    }

    @Test
    @DisplayName("당첨 번호에 중복이 있으면 예외")
    void duplicate_numbers_throws() {
        assertThatThrownBy(() -> new WinningLotto(nums(1, 2, 3, 3, 4, 5), 7))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]")
                .hasMessage(ErrorMessages.DUPLICATE_LOTTO_NUMBER);
    }

    @Test
    @DisplayName("당첨 번호에 범위를 벗어난 값이 있으면 예외")
    void out_of_range_numbers_throws() {
        assertThatThrownBy(() -> new WinningLotto(nums(0, 2, 3, 4, 5, 6), 7))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]")
                .hasMessage(ErrorMessages.INVALID_LOTTO_NUMBER_RANGE);
        assertThatThrownBy(() -> new WinningLotto(nums(1, 2, 3, 4, 5, 46), 7))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]")
                .hasMessage(ErrorMessages.INVALID_LOTTO_NUMBER_RANGE);
    }

    @Test
    @DisplayName("보너스 번호가 범위를 벗어나면 예외")
    void bonus_out_of_range_throws() {
        assertThatThrownBy(() -> new WinningLotto(nums(1, 2, 3, 4, 5, 6), 0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]")
                .hasMessage(ErrorMessages.INVALID_LOTTO_NUMBER_RANGE);
        assertThatThrownBy(() -> new WinningLotto(nums(1, 2, 3, 4, 5, 6), 46))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]")
                .hasMessage(ErrorMessages.INVALID_LOTTO_NUMBER_RANGE);
    }

    @Test
    @DisplayName("보너스 번호가 당첨 번호와 중복되면 예외")
    void bonus_duplicate_throws() {
        assertThatThrownBy(() -> new WinningLotto(nums(1, 2, 3, 4, 5, 6), 6))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[ERROR]")
                .hasMessage(ErrorMessages.DUPLICATE_BONUS_NUMBER);
    }

    @Test
    @DisplayName("등수 계산: 1등(6개 일치)")
    void rank_first() {
        WinningLotto wl = new WinningLotto(nums(1, 2, 3, 4, 5, 6), 7);
        Lotto ticket = new Lotto(nums(1, 2, 3, 4, 5, 6));
        assertThat(wl.rankOf(ticket)).isEqualTo(LottoRank.FIRST);
    }

    @Test
    @DisplayName("등수 계산: 2등(5개 + 보너스 일치)")
    void rank_second() {
        WinningLotto wl = new WinningLotto(nums(1, 2, 3, 4, 5, 6), 7);
        Lotto ticket = new Lotto(nums(1, 2, 3, 4, 5, 7));
        assertThat(wl.rankOf(ticket)).isEqualTo(LottoRank.SECOND);
    }

    @Test
    @DisplayName("등수 계산: 3등(5개 일치)")
    void rank_third() {
        WinningLotto wl = new WinningLotto(nums(1, 2, 3, 4, 5, 6), 7);
        Lotto ticket = new Lotto(nums(1, 2, 3, 4, 5, 8));
        assertThat(wl.rankOf(ticket)).isEqualTo(LottoRank.THIRD);
    }

    @Test
    @DisplayName("등수 계산: 4등(4개 일치)")
    void rank_fourth() {
        WinningLotto wl = new WinningLotto(nums(1, 2, 3, 4, 5, 6), 7);
        Lotto ticket = new Lotto(nums(1, 2, 3, 4, 8, 9));
        assertThat(wl.rankOf(ticket)).isEqualTo(LottoRank.FOURTH);
    }

    @Test
    @DisplayName("등수 계산: 5등(3개 일치)")
    void rank_fifth() {
        WinningLotto wl = new WinningLotto(nums(1, 2, 3, 4, 5, 6), 7);
        Lotto ticket = new Lotto(nums(1, 2, 3, 8, 9, 10));
        assertThat(wl.rankOf(ticket)).isEqualTo(LottoRank.FIFTH);
    }

    @Test
    @DisplayName("등수 계산: 낙첨(2개 이하 일치)")
    void rank_none() {
        WinningLotto wl = new WinningLotto(nums(1, 2, 3, 4, 5, 6), 7);
        Lotto ticket = new Lotto(nums(1, 2, 8, 9, 10, 11)); // 2개만 일치
        assertThat(wl.rankOf(ticket)).isEqualTo(LottoRank.NONE);
    }
}
