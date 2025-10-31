package lotto.domain;

import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThat;

public class LottoTicketTest {

    // 예외 케이스
    @Test
    @DisplayName("로또 번호와 보너스 번호가 중복되면 예외가 발생한다.")
    void lottoNumberAndBonusNumber_duplicated_throwsException() {
        // Given
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));
        BonusNumber duplicatedBonusNumber = new BonusNumber(6);
        // When / Then
        assertThatThrownBy(()-> new LottoTicket(lotto, duplicatedBonusNumber))
                .isInstanceOf(IllegalArgumentException.class);
    }

    // 정상 케이스
    @Test
    @DisplayName("로또 번호와 보너스 번호가 중복되지 않아야 한다.")
    void lottoNumberAndBonusNumber_notDuplicated_isValid() {
        // Given
        LottoTicket lottoTicket =
                new LottoTicket(
                        new Lotto(List.of(1, 2, 3, 4, 5, 6)),
                        new BonusNumber(7));
        // When / Then
        assertThat(lottoTicket.getLotto().getNumbers())
                .doesNotContain(lottoTicket.getBonusNumber().getNumber());
    }
}
