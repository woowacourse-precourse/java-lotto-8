package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class LottoGameTest {
    @Test
    @DisplayName("금액은 숫자여야 함")
    void 금액은_숫자여야_함() {
        assertThatThrownBy(() -> new LottoGame("abc"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 금액은 숫자가 되어야 합니다.");
    }

    @Test
    @DisplayName("금액은 1000단위 양수만 가능")
    void 금액은_1000단위_양수만_가능() {
        assertThatThrownBy(() -> new LottoGame("-1000"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 금액은 1000단위의 양수만 가능합니다.");

        assertThatThrownBy(() -> new LottoGame("1500"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 금액은 1000단위의 양수만 가능합니다.");
    }

    @Test
    @DisplayName("금액만큼 로또 생성")
    void 금액만큼_로또_생성() {
        LottoGame game = new LottoGame("5000");
        game.createLottosForAmount();

        List<Lotto> lottos = game.getLottos();
        assertThat(lottos).hasSize(5);
    }

    @Test
    @DisplayName("당첨 번호 세팅 시 공백 제거 및 정렬")
    void 당첨_번호는_공백_제거_및_정렬() {
        LottoGame game = new LottoGame("1000");
        game.setWinningLotto("1,6,3 ,5,4,2");

        Lotto winning = game.getWinningLotto();
        assertThat(winning.getNumbers()).containsExactly(1,2,3,4,5,6);
    }

    @Test
    @DisplayName("당첨 번호 세팅 시 1~45사이만 가능")
    void 당첨_번호는_1에서_45만_가능() {
        LottoGame game = new LottoGame("1000");
        assertThatThrownBy(() -> game.setWinningLotto("0,2,3,4,5,6"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("[ERROR] 로또 번호는 1~45 사이여야 한다.");
    }
}
