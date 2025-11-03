package lotto.Service;

import java.util.ArrayList;
import java.util.List;
import lotto.Enum.LOTTO;

public class Validator {
    public static int validatePrice(String input) {
        int purchase;

        try{
            purchase = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 올바른 숫자값이어야 합니다.");
        }

        if (purchase < LOTTO.LOTTO_PRICE.getValue()) {
            throw new IllegalArgumentException("[ERROR] 최소 구매 금액은 1000원입니다.");
        }

        return purchase;
    }

    public static int validateAmount(int price) {
        if (price % LOTTO.LOTTO_PRICE.getValue() != 0) {
            throw new IllegalArgumentException("[ERROR] 1000 단위로만 구매해야 합니다.");
        }

        return price / LOTTO.LOTTO_PRICE.getValue();
    }

    public static List<Integer> validateLottoNums(String input) {
        List<Integer> lottoNums = new ArrayList<Integer>();
        String[] splitInput = splitString(input);

        for (String s : splitInput) {
            lottoNums.add(parseString(s));
        }

        return lottoNums;
    }

    private static String[] splitString(String input) {
        String[] splitInput = input.split(",");

        if (splitInput.length != LOTTO.LOTTO_AMOUNT.getValue()) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }

        return splitInput;
    }

    public static int parseString(String s) {
        int num;
        try{
            num = Integer.parseInt(s);
            validateNumberRange(num);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 올바른 숫자형식을 입력하세요.");
        }

        return num;
    }

    private static void validateNumberRange(int num) {
        if (num < LOTTO.MIN_LOTTO_NUM.getValue() || num > LOTTO.MAX_LOTTO_NUM.getValue()) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 1과 45 사이의 숫자여야 합니다.");
        }
    }
}
