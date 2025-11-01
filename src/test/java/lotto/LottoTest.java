package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class LottoTest {
    @Test
    void 로또_번호의_개수가_6개가_넘어가면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 6, 7)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("로또 번호에 중복된 숫자가 있으면 예외가 발생한다.")
    @Test
    void 로또_번호에_중복된_숫자가_있으면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 5)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("보너스 번호가 1등 로또와 중복되면 예외 발생")
    @Test
    void validateBonusNotInWinning_보너스_번호가_당첨번호와_중복되면_예외발생() {
        Lotto winningLotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        int bonus = 6;

        assertThatThrownBy(() -> Lotto.validateBonusNotInWinning(winningLotto, bonus))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("보너스 번호는 당첨 번호와 중복");
    }

    @DisplayName("랜덤 로또 생성 시 개수가 ticketCount와 일치해야 한다")
    @Test
    void createRandomLottos_랜덤_로또_생성_개수_확인() {
        List<Lotto> lottos = Lotto.createRandomLottos(5);
        assertThat(lottos).hasSize(5);
    }

    @DisplayName("WinningLotto를 통해 랜덤 로또 결과 인덱스 리스트를 반환해야 한다")
    @ParameterizedTest
    @CsvSource(value = {
            // 로또번호, 당첨번호, 보너스번호, 기대결과
            "'1,2,3,4,5,6', '5,6,7,8,9,10', 11, '0,0,0,0,0'",      // 없음
            "'2,3,4,5,6,7', '5,6,7,8,9,10', 11, '1,0,0,0,0'",      // 5등
            "'3,4,5,6,7,8', '5,6,7,8,9,10', 11, '0,1,0,0,0'",      // 4등
            "'4,5,6,7,8,9', '5,6,7,8,9,10', 11, '0,0,1,0,0'",      // 3등
            "'5,6,7,8,9,11', '5,6,7,8,9,10', 11, '0,0,0,1,0'",      // 2등
            "'5,6,7,8,9,10', '5,6,7,8,9,10', 11, '0,0,0,0,1'",      // 1등
    })
    void calculateWinningStatistics_1등_번호를_보고_랜덤_로또_결과_인덱스_리스트를_반환(
            String lottoNumbers, String winningNumbers, int bonus, String expected
    ) {
        Lotto winningLotto = new Lotto(parseNumbers(winningNumbers));
        Lotto randomLotto = new Lotto(parseNumbers(lottoNumbers));

        List<Integer> actual = Lotto.calculateWinningStatistics(List.of(randomLotto), winningLotto, bonus);

        assertThat(actual).isEqualTo(parseNumbers(expected));
    }

    //문자열을 list로 변환
    private List<Integer> parseNumbers(String input) {
        return Arrays.asList(input.split(","))
                .stream()
                .map(String::trim)
                .map(Integer::parseInt)
                .toList();
    }
    // TODO: 추가 기능 구현에 따른 테스트 코드 작성
}
