package lotto.interfaces.adapter.inbound.parse;

import java.util.Arrays;
import java.util.List;

public class LottoNumberParser implements Parser<List<String>> {
    private static final String LOTTO_NUMBER_DELIMITER = ",";

    @Override
    public List<String> parse(String data) {
        return Arrays.stream(data.split(LOTTO_NUMBER_DELIMITER, -1))
                .toList();
    }
}
