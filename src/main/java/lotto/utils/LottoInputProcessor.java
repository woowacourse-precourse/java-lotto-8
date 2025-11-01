package lotto.utils;

import lotto.domain.Lotto;
import lotto.domain.LottoConfig;

import java.util.Arrays;
import java.util.List;

public final class LottoInputProcessor {

    private LottoInputProcessor() {}

    public static int parseInput(String input) {
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 숫자만 입력 가능합니다.");
        }
    }

    public static void validateMoney(int money) {
        if (money < LottoConfig.LOTTO_PRICE) {
            throw new IllegalArgumentException("[ERROR] 금액이 너무 적습니다.");
        }
        if (money % LottoConfig.LOTTO_PRICE != 0) {
            throw new IllegalArgumentException("[ERROR] 로또 구입 금액은 1,000원 단위여야 합니다.");
        }
    }

    public static Lotto createLottoFromInput(String input) {
        String[] tokens = splitByComma(input);
        validateTokens(tokens);

        List<Integer> numbers = Arrays.stream(tokens)
                .map(LottoInputProcessor::parseInput)
                .toList();

        return new Lotto(numbers);
    }

    public static String[] splitByComma(String input) {
        if(!input.contains(",")) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 콤마(,)로 구분되어야 합니다.");
        }
        return input.split(",");
    }

    public static void validateTokens(String[] tokens) {
        if (tokens.length != LottoConfig.LOTTO_NUMBER_COUNT) {
            throw new IllegalArgumentException(String.format("[ERROR] 로또 번호는 %d개여야 합니다.", LottoConfig.LOTTO_NUMBER_COUNT));
        }
        for (String token: tokens) {
            String trimmed = token.trim();
            if (trimmed.isEmpty()) {
                throw new IllegalArgumentException("[ERROR] 로또 번호는 숫자와 콤마(,)만 입력 가능합니다.");
            }
            subValidateToken(trimmed.toCharArray());
        }
    }

    public static void subValidateToken(char[] trimmedArray) {
        for (char c: trimmedArray) {
            if (c < '0' || c > '9') {
                throw new IllegalArgumentException("[ERROR] 로또 번호는 숫자와 콤마(,)만 입력 가능합니다.");
            }
        }
    }
}
