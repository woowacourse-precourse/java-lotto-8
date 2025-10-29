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
    void FIRST_PLACE_TEST() {
        // give
        MatchCount matchCount = new MatchCount(6, 6);

        // when
        WinningPlace byMatchedNumber = WinningPlace.findByMatchedNumber(matchCount);
        Money money = WinningPlace.FIRST_PLACE.calculateTotalAmount(Quantity.one());

        // then
        assertThat(money).isEqualTo(WinningPlace.FIRST_PLACE.getMoney());
        assertThat(byMatchedNumber).isEqualTo(WinningPlace.FIRST_PLACE);
    }

    @Test
    @DisplayName("2등 테스트 (보너스 번호 포함)")
    void SECOND_PLACE_TEST() {
        // give
        MatchCount matchCount = new MatchCount(5, 6);

        // when
        WinningPlace byMatchedNumber = WinningPlace.findByMatchedNumber(matchCount);
        Money money = WinningPlace.SECOND_PLACE.calculateTotalAmount(Quantity.one());

        // then
        assertThat(money).isEqualTo(WinningPlace.SECOND_PLACE.getMoney());
        assertThat(byMatchedNumber).isEqualTo(WinningPlace.SECOND_PLACE);
    }

    @Test
    @DisplayName("3등 테스트")
    void THIRD_PLACE_TEST() {
        // give
        MatchCount matchCount = new MatchCount(5, 5);

        // when
        WinningPlace byMatchedNumber = WinningPlace.findByMatchedNumber(matchCount);
        Money money = WinningPlace.THIRD_PLACE.calculateTotalAmount(Quantity.one());

        // then
        assertThat(money).isEqualTo(WinningPlace.THIRD_PLACE.getMoney());
        assertThat(byMatchedNumber).isEqualTo(WinningPlace.THIRD_PLACE);
    }

    @Test
    @DisplayName("4등 테스트")
    void FOURTH_PLACES_TEST() {
        // give
        MatchCount matchCount = new MatchCount(4, 4);

        // when
        WinningPlace byMatchedNumber = WinningPlace.findByMatchedNumber(matchCount);
        Money money = WinningPlace.FOURTH_PLACE.calculateTotalAmount(Quantity.one());

        // then
        assertThat(money).isEqualTo(WinningPlace.FOURTH_PLACE.getMoney());
        assertThat(byMatchedNumber).isEqualTo(WinningPlace.FOURTH_PLACE);
    }

    @Test
    @DisplayName("5등 테스트")
    void FIFTH_PLACE_TEST() {
        // give
        MatchCount matchCount = new MatchCount(3, 3);

        // when
        WinningPlace byMatchedNumber = WinningPlace.findByMatchedNumber(matchCount);
        Money money = WinningPlace.FIFTH_PLACE.calculateTotalAmount(Quantity.one());

        // then
        assertThat(money).isEqualTo(WinningPlace.FIFTH_PLACE.getMoney());
        assertThat(byMatchedNumber).isEqualTo(WinningPlace.FIFTH_PLACE);
    }

    @Test
    @DisplayName("꼴등 테스트")
    void LAST_PLACE_TEST() {
        // give
        MatchCount matchCount = new MatchCount(2, 2);

        // when
        WinningPlace byMatchedNumber = WinningPlace.findByMatchedNumber(matchCount);

        // then
        assertThat(byMatchedNumber).isEqualTo(WinningPlace.LAST_PLACE);
    }

    @Test
    @DisplayName("꼴등일 경우 체크")
    void 꼴등일_경우_체크() {
        assertThat(WinningPlace.LAST_PLACE.isLastPlace()).isTrue();
    }



}
