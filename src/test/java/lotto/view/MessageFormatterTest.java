package lotto.view;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import lotto.Lotto;
import lotto.domain.DrawResult;
import lotto.domain.WinningRules;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class MessageFormatterTest {

    @Test
    @DisplayName("로또를 정해진 포맷으로 변환 정상 수행")
    void 로또를_정해진_포맷으로_변환_정상_수행() {
        Lotto lotto = new Lotto(List.of(1, 2, 3, 4, 5, 6));

        String message = MessageFormatter.lottoForm(lotto);

        assertThat(message).isEqualTo("[1, 2, 3, 4, 5, 6]");
    }

    @Test
    @DisplayName("등수별 출력 형식을 정상 생성")
    void 등수별_출력_형식을_정상_생성() {
        DrawResult drawResult = DrawResult.create();
        drawResult.addWinner(WinningRules.FIRST);
        drawResult.addWinner(WinningRules.SECOND);
        drawResult.addWinner(WinningRules.THIRD);

        List<String> messages = MessageFormatter.drawResultForm(drawResult);

        assertThat(messages.get(0)).isEqualTo("3개 일치 (5,000원) - 0개");
        assertThat(messages.get(1)).isEqualTo("4개 일치 (50,000원) - 0개");
        assertThat(messages.get(2)).isEqualTo("5개 일치 (1,500,000원) - 1개");
        assertThat(messages.get(3)).isEqualTo("5개 일치, 보너스 볼 일치 (30,000,000원) - 1개");
        assertThat(messages.get(4)).isEqualTo("6개 일치 (2,000,000,000원) - 1개");
    }

    @Test
    @DisplayName("로또 구매 개수 출력 형식을 정상 생성")
    void 로또_구매_개수_출력_형식을_정상_생성() {
        int count = 8;

        String message = MessageFormatter.issuedLottoCountForm(count);

        assertThat(message).isEqualTo("8개를 구매했습니다.");
    }

    @Test
    @DisplayName("총 수익률 출력 형식을 정상 생성")
    void 총_수익률_출력_형식을_정상_생성() {
        double profitRatio = 0.123;

        String message = MessageFormatter.profitRateForm(profitRatio);

        assertThat(message).isEqualTo("총 수익률은 12.3%입니다.");
    }

}

