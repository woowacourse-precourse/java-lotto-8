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

    private static <T> T parseOrThrow(Supplier<T> supplier) {
        try {
            return supplier.get();
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("정수 입력이 잘못되었습니다 다시 입력해주세요");
        }
    }
}
