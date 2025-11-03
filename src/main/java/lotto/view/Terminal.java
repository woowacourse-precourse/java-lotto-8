package lotto.view;

import lotto.view.io.Reader;
import lotto.view.io.Writer;

/**
 * input, output 통합하는 기능을 담당
 */
public class Terminal {

    private final Reader reader;
    private final Writer writer;

    public Terminal(Reader reader, Writer writer) {
        this.reader = reader;
        this.writer = writer;
    }

    public Integer inputPurchaseAmount() {
        writer.printMessage("구입금액을 입력해 주세요.");
        return reader.inputNumber();
    }

}
