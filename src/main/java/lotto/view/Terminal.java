package lotto.view;

import java.util.function.Supplier;
import lotto.lotto.entity.LottoPurchaseResult;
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
        return handleInput(reader::inputNumber);
    }

    /**
     * Reader을 사용할 때 래핑해서 사용하는 메서드 예외사항 발생시 재입력을 담당
     *
     * @param supplier reader에 보낼 메시지
     * @return reader의 메시지 호출 결과
     */
    private <T> T handleInput(Supplier<T> supplier) {
        while (true) {
            try {
                return supplier.get();
            } catch (IllegalArgumentException e) {
                writer.printMessage(makeErrorMessage(e));
            }
        }
    }

    private String makeErrorMessage(IllegalArgumentException e) {
        return "[Error] " + e.getMessage();
    }

    public void printPurchaseResult(LottoPurchaseResult purchaseResult) {
        writer.printMessage(purchaseResult.toString());
    }
}
