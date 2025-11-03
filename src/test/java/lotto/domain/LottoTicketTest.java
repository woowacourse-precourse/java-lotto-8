package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
class LottoTicketTest {


    @DisplayName("constructor() : 로또 티켓 발급 테스트")
    @Test
    void constructor_lotto_ticket_success() throws Exception {
        //given
        Lotto lotto1  = Lotto.ofInts(8, 21, 23, 41, 42, 43);
        Lotto lotto2  = Lotto.ofInts(3, 5, 11, 16, 32, 38);

        // when & then
        assertThatCode(() -> new LottoTicket(List.of(lotto1, lotto2)))
                .doesNotThrowAnyException();
    }


}