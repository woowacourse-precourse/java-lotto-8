package lotto.dto;

import lotto.model.lottonumber.Lotto;

import java.util.List;

public record LottoResponse(List<Integer> numbers) {

    public static final String LOTTO_NUMBER_DELIMITER = ", ";

    public static LottoResponse from(final Lotto lotto) {
        return new LottoResponse(lotto.getNumbers());
    }

    @Override
    public String toString() {
        return String.join(LOTTO_NUMBER_DELIMITER, numbers.toString());
    }
}
