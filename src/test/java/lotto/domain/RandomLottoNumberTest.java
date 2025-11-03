package lotto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

class RandomLottoNumberTest {

    @DisplayName("랜덤번호를 생성 할 때, 총 6개의 숫자가 생성된다.")
    @Test
    void generate_random_lotto_number_test() {
        //given
        List<Integer> list = RandomLottoNumber.getLottoNumbers();
        int randomNumLength = list.size();
        //when
        //then
        assertThat(randomNumLength).isEqualTo(6);
    }

    @DisplayName("랜덤번호를 생성 할 때, 중복된 값은 없다.")
    @Test
    void not_duplicated_random_lotto_number_test() {
        //given
        List<Integer> list = RandomLottoNumber.getLottoNumbers();
        Set<Integer> validatedRandomNumber = new HashSet<>(list);
        //when
        //then
        assertThat(validatedRandomNumber.size()).isEqualTo(6);
    }

    @DisplayName("랜덤번호를 생성 할 때, 1과 45사이의 값이다.")
    @Test
    void between_random_lotto_number_test() {
        //given
        List<Integer> list = RandomLottoNumber.getLottoNumbers();
        for(Integer testNum : list){
            assertThat(testNum).isBetween(1,45);
        }
    }
}