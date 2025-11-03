package lotto.interfaces.adapter.inbound.input;

import lotto.interfaces.adapter.inbound.exception.IntegerNumberException;
import lotto.interfaces.adapter.inbound.exception.NumberOutOfRangeException;
import lotto.interfaces.adapter.inbound.parse.Parser;
import lotto.interfaces.adapter.inbound.reader.RequestReader;

import java.util.List;
import java.util.regex.Pattern;

public class ConsoleLottoInput implements LottoInput {
    private static final Pattern INTEGER_NUMBER_REGEX = Pattern.compile("\\d+");
    private final RequestReader reader;
    private final Parser<List<String>> lottoNumberParser;

    public ConsoleLottoInput(RequestReader reader, Parser<List<String>> lottoNumberParser) {
        this.reader = reader;
        this.lottoNumberParser = lottoNumberParser;
    }

    @Override
    public List<Integer> askNumbers() {
        String prompt = reader.prompt();
        List<String> parse = lottoNumberParser.parse(prompt);
        parse.forEach(this::validateIntegerNumber);
        return parse.stream()
                .map(this::parseIntOrThrow)
                .toList();
    }

    @Override
    public long askPurchaseMoney() {
        String prompt = reader.prompt();
        validateIntegerNumber(prompt);
        return parseLongOrThrow(prompt);
    }

    @Override
    public int askBonusNumber() {
        String prompt = reader.prompt();
        validateIntegerNumber(prompt);
        return parseIntOrThrow(prompt);
    }

    private void validateIntegerNumber(String prompt) {
        if (!isIntegerNumber(prompt)) {
            throw new IntegerNumberException(prompt);
        }
    }

    private boolean isIntegerNumber(String prompt) {
        return INTEGER_NUMBER_REGEX.matcher(prompt).matches();
    }

    private int parseIntOrThrow(String prompt) {
        try {
            return Integer.parseInt(prompt);
        } catch (NumberFormatException e) {
            throw new NumberOutOfRangeException(prompt);
        }
    }

    private long parseLongOrThrow(String prompt) {
        try {
            return Long.parseLong(prompt);
        } catch (NumberFormatException e) {
            throw new NumberOutOfRangeException(prompt);
        }
    }
}
