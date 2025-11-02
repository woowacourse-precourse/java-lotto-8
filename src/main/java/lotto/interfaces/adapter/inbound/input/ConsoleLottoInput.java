package lotto.interfaces.adapter.inbound.input;

import lotto.interfaces.adapter.inbound.parse.Parser;
import lotto.interfaces.adapter.inbound.reader.RequestReader;

import java.util.List;
import java.util.function.Supplier;

public class ConsoleLottoInput implements LottoInput {
    private final RequestReader reader;
    private final Parser<List<Integer>> lottoNumberParser;

    public ConsoleLottoInput(RequestReader reader, Parser<List<Integer>> lottoNumberParser) {
        this.reader = reader;
        this.lottoNumberParser = lottoNumberParser;
    }

    @Override
    public List<Integer> askNumbers() {
        String prompt = reader.prompt();
        return parseOrThrow(() -> lottoNumberParser.parse(prompt));
    }

    @Override
    public long askPurchaseMoney() {
        return parseOrThrow(() -> Long.parseLong(reader.prompt()));
    }

    @Override
    public int askBonusNumber() {
        return parseOrThrow(() -> Integer.parseInt(reader.prompt()));
    }

    private <T> T parseOrThrow(Supplier<T> supplier) {
        try {
            return supplier.get();
        } catch (NumberFormatException e) { // 이미 NumberFormatException 으로 캐치했는데 다시 예외를 커스텀 할 필요는 없어보임
            throw new IllegalArgumentException("정수 입력이 잘못되었습니다 다시 입력해주세요.");
        }
    }
}
