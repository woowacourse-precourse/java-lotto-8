package validation;

import java.util.List;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

class NumberValidationTest {

    private final NumberValidation nv = new NumberValidation();

    @Test
    void checkAnswerNumber() {
        // given
        String valid_input_1 = "1,2,3,4,5,6";
        String invalid_input_1 = "1,1,3,4,5,6";
        String invalid_input_2 = "1,2,3,4,5,6,7";
        String invalid_input_3 = "1,2,3,4,5";
        String invalid_input_4 = "1,2,3,4,5,10000";
        String invalid_input_5 = "1,2,3,4,5,asdf";

        // when
        List<String> valid1 = List.of(valid_input_1.split(","));
        List<String> invalid1 = List.of(invalid_input_1.split(","));
        List<String> invalid2 = List.of(invalid_input_2.split(","));
        List<String> invalid3 = List.of(invalid_input_3.split(","));
        List<String> invalid4 = List.of(invalid_input_4.split(","));
        List<String> invalid5 = List.of(invalid_input_5.split(","));

        // then
        Assertions.assertThat(nv.checkAnswerNumber(valid1)).isTrue();
        Assertions.assertThat(nv.checkAnswerNumber(invalid1)).isFalse();
        Assertions.assertThat(nv.checkAnswerNumber(invalid2)).isFalse();
        Assertions.assertThat(nv.checkAnswerNumber(invalid3)).isFalse();
        Assertions.assertThat(nv.checkAnswerNumber(invalid4)).isFalse();
        Assertions.assertThat(nv.checkAnswerNumber(invalid5)).isFalse();
    }

    @Test
    void checkBonusNumber() {
        // given
        List<Integer> answerNumbers = List.of(1, 2, 3, 4, 5, 6);
        String correct1 = "8";
        String correct2 = "11";
        String wrong1 = "1";
        String wrong2 = "-2";
        String wrong3 = "0";
        String wrong4 = "46";
        String wrong5 = "asdf";

        // when, then
        Assertions.assertThat(nv.checkBonusNumber(correct1, answerNumbers)).isTrue();
        Assertions.assertThat(nv.checkBonusNumber(correct2, answerNumbers)).isTrue();
        Assertions.assertThat(nv.checkBonusNumber(wrong1, answerNumbers)).isFalse();
        Assertions.assertThat(nv.checkBonusNumber(wrong2, answerNumbers)).isFalse();
        Assertions.assertThat(nv.checkBonusNumber(wrong3, answerNumbers)).isFalse();
        Assertions.assertThat(nv.checkBonusNumber(wrong4, answerNumbers)).isFalse();
        Assertions.assertThat(nv.checkBonusNumber(wrong5, answerNumbers)).isFalse();
    }
}