package lotto.view;

import lotto.domain.Lotto;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class OutputHandlerTest {
    private final OutputHandler outputHandler = new OutputHandler();

    @DisplayName("구매 수량 메시지를 출력한다")
    @Test
    void printPurchaseMessage() {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));

        outputHandler.printPurchaseMessage(3);

        String output = outputStream.toString();
        assertThat(output).contains("3개를 구매했습니다.");
    }

    @DisplayName("로또 번호를 출력 형식에 맞게 출력한다")
    @Test
    void printLottos() {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));

        List<Lotto> lottos = List.of(
                new Lotto(List.of(1, 2, 3, 4, 5, 6)),
                new Lotto(List.of(7, 8, 9, 10, 11, 12))
        );
        outputHandler.printLottos(lottos);

        String output = outputStream.toString();
        assertThat(output).contains("[1, 2, 3, 4, 5, 6]");
        assertThat(output).contains("[7, 8, 9, 10, 11, 12]");
    }
}
