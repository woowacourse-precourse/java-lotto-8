package lotto.view;

import lotto.model.*;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class ResultViewTest {

    @Test
    void 결과출력시_형식이_올바른지_확인() {
        WinningLotto winning = new WinningLotto(List.of(1,2,3,4,5,6), 7);
        List<Lotto> lottos = List.of(
                Lotto.from(List.of(1,2,3,4,5,6)), // 1등
                Lotto.from(List.of(1,2,3,4,5,7)), // 2등
                Lotto.from(List.of(1,2,3,4,5,8))  // 3등
        );
        LottoResult result = new LottoResult(lottos, winning, 3000);

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));

        new ResultView().printResult(result);

        String output = out.toString();
        assertThat(output).contains("당첨 통계");
        assertThat(output).contains("6개 일치 (2,000,000,000원)");
        assertThat(output).contains("총 수익률은");
    }
}
