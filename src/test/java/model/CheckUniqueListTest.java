package model;

import static org.assertj.core.api.Assertions.assertThat;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class CheckUniqueListTest {
    @Test
    @DisplayName("반환된 리스트에 중복이 없는지 확인")
    void 반환된_리스트에_중복이_없는지_확인(){
        //when
        List<Integer> lottoNumbers = Randoms.pickUniqueNumbersInRange(1, 45, 6);

        //then
        assertThat(lottoNumbers).doesNotHaveDuplicates();
    }
}
