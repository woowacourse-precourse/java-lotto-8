package lotto;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.Collections;
import lotto.common.exception.ErrorMessage;
import lotto.model.Lotto;
import lotto.model.PurchasedLottos;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class PurchasedLottosTest {
    @DisplayName("비어 있는 리스트 전달되면 예외가 발생한다")
    @Test
    void 구매한_로또가_없으면_예외가_발생한다() {
        var emptyList = Collections.<Lotto>emptyList();

        assertThatThrownBy(() -> new PurchasedLottos(emptyList))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.EMPTY_PURCHASED_LIST.message());
    }
}