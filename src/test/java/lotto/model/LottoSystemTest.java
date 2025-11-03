package lotto.model;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class LottoSystemTest {

    @DisplayName("로또를 생성하면 정렬되는지 테스트")
    @Test
    void isSortedLottoNumber() {
        //give
        SpecifiedNumber specifiedNumber = new SpecifiedNumber(List.of(6, 5, 4, 3, 2, 1));
        LottoSystem lottoSystem = new LottoSystem(specifiedNumber);
        int tickets = 1;

        //when
        List<Lotto> lotto = lottoSystem.createLotto(tickets);

        //then
        assertThat(List.of(1, 2, 3, 4, 5, 6)).isEqualTo(lotto.getFirst().getNumbers());
    }
}
