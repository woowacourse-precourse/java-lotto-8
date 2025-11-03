package lotto.view;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Arrays;
import java.util.List;
import lotto.domain.Lotto;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

class OutputViewTest {

    @Test
    void 로또_발행시_숫자가_출력된다() {
        OutputView outputView = new OutputView();
        List<Lotto> lottos = Arrays.asList((new Lotto(Arrays.asList(1, 2, 3, 4, 5, 6))),
                new Lotto(Arrays.asList(7, 8, 9, 10, 11, 12)));

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));

        outputView.printPurchasedLottos(lottos.size(), lottos);

        String result = out.toString();
        Assertions.assertThat(result).contains("2개를 구매했습니다.");
        Assertions.assertThat(result).contains("[1, 2, 3, 4, 5, 6]");
        Assertions.assertThat(result).contains("[7, 8, 9, 10, 11, 12]");

        System.setOut(System.out);
    }

}