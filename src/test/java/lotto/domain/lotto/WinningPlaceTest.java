package lotto.domain.lotto;

import lotto.domain.common.Money;
import lotto.domain.common.Quantity;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.*;

class WinningPlaceTest {

    /**
     *  matchCount(보너스 번호 제외 매칭 카운트, 보너스 번호 포함 매칭 카운트)
     *  boolean 으로도 충분히 구별 가능할거 같은데 왜 안그랬냐고 하면 할말이 없습니다 그런 질문은 사양합니다!
     */
    @Test
    @DisplayName("1등 테스트")
    void FIRST_TEST() {
        // give
        MatchCount matchCount = new MatchCount(6, 6);

        // when
        WinningPlace byMatchedNumber = WinningPlace.findByMatchedNumber(matchCount);
        Money money = WinningPlace.FIRST.calculateTotalAmount(Quantity.one());

        // then
        assertThat(money).isEqualTo(Money.from(2_000_000_000L));
        assertThat(byMatchedNumber).isEqualTo(WinningPlace.FIRST);
    }

    @Test
    @DisplayName("2등 테스트 (보너스 번호 포함)")
    void SECOND_TEST() {
        // give
        MatchCount matchCount = new MatchCount(5, 6);

        // when
        WinningPlace byMatchedNumber = WinningPlace.findByMatchedNumber(matchCount);
        Money money = WinningPlace.SECOND.calculateTotalAmount(Quantity.one());

        // then
        assertThat(money).isEqualTo(Money.from(30_000_000));
        assertThat(byMatchedNumber).isEqualTo(WinningPlace.SECOND);
    }

    @Test
    @DisplayName("3등 테스트")
    void THIRD_TEST() {
        // give
        MatchCount matchCount = new MatchCount(5, 5);

        // when
        WinningPlace byMatchedNumber = WinningPlace.findByMatchedNumber(matchCount);
        Money money = WinningPlace.THIRD.calculateTotalAmount(Quantity.one());

        // then
        assertThat(money).isEqualTo(Money.from(1_500_000));
        assertThat(byMatchedNumber).isEqualTo(WinningPlace.THIRD);
    }

    @Test
    @DisplayName("4등 테스트")
    void FOURTHS_TEST() {
        // give
        MatchCount matchCount = new MatchCount(4, 4);

        // when
        WinningPlace byMatchedNumber = WinningPlace.findByMatchedNumber(matchCount);
        Money money = WinningPlace.FOURTH.calculateTotalAmount(Quantity.one());

        // then
        assertThat(money).isEqualTo(Money.from(50_000));
        assertThat(byMatchedNumber).isEqualTo(WinningPlace.FOURTH);
    }

    @Test
    @DisplayName("5등 테스트")
    void FIFTH_TEST() {
        // give
        MatchCount matchCount = new MatchCount(3, 3);

        // when
        WinningPlace byMatchedNumber = WinningPlace.findByMatchedNumber(matchCount);
        Money money = WinningPlace.FIFTH.calculateTotalAmount(Quantity.one());

        // then
        assertThat(money).isEqualTo(Money.from(5_000));
        assertThat(byMatchedNumber).isEqualTo(WinningPlace.FIFTH);
    }

    @Test
    @DisplayName("꼴등 테스트")
    void LAST_TEST() {
        // give
        MatchCount matchCount = new MatchCount(2, 2);

        // when
        WinningPlace byMatchedNumber = WinningPlace.findByMatchedNumber(matchCount);

        // then
        assertThat(byMatchedNumber).isEqualTo(WinningPlace.LAST);
    }

    @Test
    @DisplayName("꼴등일 경우 체크")
    void 꼴등일_경우_체크() {
        assertThat(WinningPlace.LAST.isLast()).isTrue();
    }
}
