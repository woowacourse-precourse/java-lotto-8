package lotto.view;

import java.util.List;
import java.util.function.Supplier;
import lotto.common.exception.LottoException;
import lotto.lotto.entity.LottoPurchaseResult;
import lotto.lotto.entity.LottoWinningDetails;
import lotto.lotto.response.AnswerResponse;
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

    public Integer readPurchaseAmount() {
        writer.printMessage("구입금액을 입력해 주세요.");
        return handleInput(() -> {
            int input = reader.readNumber();
            if (input % 1000 != 0) {
                throw LottoException.NOT_DIVISIBLE_BY_THOUSAND.makeException();
            }
            return input;
        });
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
        return "[ERROR] " + e.getMessage();
    }

    public void printPurchaseResult(LottoPurchaseResult purchaseResult) {
        writer.printMessage(purchaseResult.toString());
    }

    public AnswerResponse readAnswer() {
        writer.printMessage("당첨 번호를 입력해 주세요.");
        List<Integer> winningNumber = handleInput(reader::readNumbers);

        writer.printMessage("보너스 번호를 입력해 주세요.");
        Integer bonusNumber = handleInput(() -> {
            Integer bonus = reader.readNumber();
            if (winningNumber.contains(bonus)) {
                throw LottoException.DUPLICATE_BONUS_NUMBERS.makeException();
            }
            return bonus;
        });
        return new AnswerResponse(winningNumber, bonusNumber);
    }

    public void printWinningResult(LottoWinningDetails winningDetails) {
        writer.printMessage(winningDetails.toString());
    }

    public void printRateOfReturn(double rate) {
        writer.printMessage("총 수익률은 " + rate + "%입니다.");
    }
}
