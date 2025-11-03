package lotto;

import constants.JudgeErrorMessage;
import constants.LottoErrorMessage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import utils.Judge;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class JudgeTest {
    @Test
    @DisplayName("당첨 숫자가 6개가 아닌 경우 예외 발생한다.")
    void checkNumberCount() {
        assertThatThrownBy(() -> new Judge(List.of(1, 2, 3, 4, 5, 6, 7), 10))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(JudgeErrorMessage.NOT_WINNING_NUMBER_COUNT);
    }

    @DisplayName("당첨 번호에 중복된 숫자가 있으면 예외가 발생한다.")
    @Test
    void checkDuplicates() {
        assertThatThrownBy(() -> new Judge(List.of(1, 2, 3, 4, 5, 5), 10))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(JudgeErrorMessage.DUPLICATE_WINNING_NUMBERS);
    }

    @DisplayName("당첨 번호가 1보다 작거나 45 보다 크면 예외가 발생한다.")
    @Test
    void checkIfNumbersAreInRange() {
        assertThatThrownBy(() -> new Judge(List.of(1, 2, 3, 4, 5, 100), 10))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(JudgeErrorMessage.WINNING_NUMBERS_OUT_OF_RANGE);

        assertThatThrownBy(() -> new Judge(List.of(-1, 2, 3, 4, 5, 6), 10))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(JudgeErrorMessage.WINNING_NUMBERS_OUT_OF_RANGE);
    }

    @DisplayName("보너스 번호가 1보다 작거나 45 보다 크면 예외가 발생한다.")
    @Test
    void checkIfBonusNumberIsInRange() {
        assertThatThrownBy(() -> new Judge(List.of(1, 2, 3, 4, 5, 6), 0))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(JudgeErrorMessage.BONUS_NUMBERS_OUT_OF_RANGE);

        assertThatThrownBy(() -> new Judge(List.of(1, 2, 3, 4, 5, 6), 100))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(JudgeErrorMessage.BONUS_NUMBERS_OUT_OF_RANGE);
    }


    @DisplayName("보너스 번호가 당첨 번호와 겹치면 예외가 발생한다.")
    @Test
    void checkIfBonusIsInWinningNumber() {
        assertThatThrownBy(() -> new Judge(List.of(1, 2, 3, 4, 5, 6), 6))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(JudgeErrorMessage.BONUS_NUMBER_IN_WINNING_NUMBER);
    }

    @DisplayName("각 로또의 당첨 번호와 일치하는 번호 갯수 계산하기")
    @Test
    void winningNumberCountsOfBatchTest() {
        Judge testJudge = new Judge(List.of(1, 2, 3, 4, 5, 6), 7);
        List<List<Integer>> testBatchMatrix = List.of(
                List.of(7, 8, 9, 10, 11, 12),
                List.of(1, 7, 8, 9, 10, 11),
                List.of(1, 2, 7, 8, 9, 10),
                List.of(1, 2, 3, 7, 8, 9),
                List.of(1, 2, 3, 4, 7, 8),
                List.of(1, 2, 3, 4, 5, 7),
                List.of(1, 2, 3, 4, 5, 6)
        );

        assertThat(testJudge.winningNumberCountsOfBatch(testBatchMatrix))
                .containsExactly(0, 1, 2, 3, 4, 5, 6);
    }

    @DisplayName("각 로또의 당첨 번호와 일치하는 번호 갯수 계산하기")
    @Test
    void bonusNumberCountsOfBatchTest() {
        Judge testJudge = new Judge(List.of(1, 2, 3, 4, 5, 6), 7);
        List<List<Integer>> testBatchMatrix = List.of(
                List.of(1, 2, 3, 4, 5, 7),
                List.of(1, 2, 3, 4, 5, 6)
        );

        assertThat(testJudge.bonusNumberCountsOfBatch(testBatchMatrix))
                .containsExactly(1, 0);
    }
}
