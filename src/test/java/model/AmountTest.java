package model;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import lotto.Lotto;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class AmountTest {
    @DisplayName("등수별 상금 반환값 테스트")
    @ParameterizedTest(name = "{index} 등수:{0}, 당첨금액{1}")
    @CsvSource({
            "1, 2000000000",
            "2, 30000000",
            "3, 1500000",
            "4, 50000",
            "5, 5000",
            "6, 0"
    })
    public void 등수별_당첨금액_확인(int rank, long expectedAmount){
        //given
        Lotto lotto = new Lotto((List.of(1,2,3,4,5,6)),rank);

        //when
        long amount = lotto.prizeAmount();

        //then
        assertThat(amount).isEqualTo(expectedAmount);
    }
}
