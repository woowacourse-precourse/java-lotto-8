package lotto.domain.lotto;

import lotto.interfaces.adapter.outbound.ErrorMessages;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;


class WinningLottoTest {
    private static WinningLotto createWinningLotto() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        return WinningLotto.of(lotto);
    }

    private static Lotto createLotto(int... arg) {
        List<Integer> numbers = Arrays.stream(arg)
                .boxed()
                .toList();
        return new Lotto(numbers);
    }

    @Test
    @DisplayName("보너스 번호랑 현재 당첨 번호가 중복일 경우 예외 발생")
    void 보너스_번호_당첨_번호_중복_예외_테스트() {
        assertThatThrownBy(() -> createWinningLotto().with(new BonusNumber(6)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessages.BONUS_NUMBER_DUPLICATE_WITH_WINNING_NUMBERS.formatObject());

    }

    @Test
    @DisplayName("보너스 번호를 초기화 하지 않을경우 예외 발생")
    void 보너스_번호_초기화_예외_테스트() {
        assertThatThrownBy(() -> createWinningLotto().countMatchesIncludingBonus(createLotto(1, 2, 3, 4, 5, 6)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessages.BONUS_NUMBER_NULL_VALIDATE.formatObject());
    }

    @Test
    @DisplayName("당첨 번호 매칭 테스트 코드")
    void 당첨_번호_매칭_테스트_코드() {
        // give
        WinningLotto winningLotto = createWinningLotto();

        // when
        int allMatch = winningLotto.countMatches(createLotto(1, 2, 3, 4, 5, 6));
        int fiveMatch = winningLotto.countMatches(createLotto(1, 2, 3, 4, 5, 7));
        int fourMatch = winningLotto.countMatches(createLotto(1, 2, 3, 4, 7, 8));
        int threeMatch = winningLotto.countMatches(createLotto(1, 2, 3, 7, 8, 9));
        int twoMatch = winningLotto.countMatches(createLotto(1, 2, 7, 8, 9, 10));
        int oneMatch = winningLotto.countMatches(createLotto(1, 7, 8, 9, 10, 11));

        // then
        assertThat(allMatch).isEqualTo(6);
        assertThat(fiveMatch).isEqualTo(5);
        assertThat(fourMatch).isEqualTo(4);
        assertThat(threeMatch).isEqualTo(3);
        assertThat(twoMatch).isEqualTo(2);
        assertThat(oneMatch).isEqualTo(1);
    }

    @Test
    @DisplayName("보너스 번호 매칭 테스트")
    void 보너스_번호_매칭_테스트() {
        // give
        WinningLotto winningLotto = createWinningLotto().with(new BonusNumber(7));

        // when
        int allMatch = winningLotto.countMatchesIncludingBonus(createLotto(1, 2, 3, 4, 5, 6));
        int fiveMatch = winningLotto.countMatchesIncludingBonus(createLotto(1, 2, 3, 4, 5, 7));
        int fourMatch = winningLotto.countMatchesIncludingBonus(createLotto(1, 2, 3, 4, 7, 8));
        int threeMatch = winningLotto.countMatchesIncludingBonus(createLotto(1, 2, 3, 7, 8, 9));
        int twoMatch = winningLotto.countMatchesIncludingBonus(createLotto(1, 2, 7, 8, 9, 10));
        int oneMatch = winningLotto.countMatchesIncludingBonus(createLotto(1, 7, 8, 9, 10, 11));

        // then
        assertThat(allMatch).isEqualTo(6);
        assertThat(fiveMatch).isEqualTo(6);
        assertThat(fourMatch).isEqualTo(5);
        assertThat(threeMatch).isEqualTo(4);
        assertThat(twoMatch).isEqualTo(3);
        assertThat(oneMatch).isEqualTo(2);


    }

}
