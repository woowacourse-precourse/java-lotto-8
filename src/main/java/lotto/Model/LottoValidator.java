package lotto.Model;

import org.junit.platform.commons.util.StringUtils;

public class LottoValidator {

    private static final int UNIT_PRICE = 1000;

    public static void validateLottoPrice(String lottoPrice){
        validateIsEmpty(lottoPrice);
        validateIsNumeric(lottoPrice);
        validateDivisibleByThousand(lottoPrice);
        validateIsZero(lottoPrice);
    }

    private static void validateDivisibleByThousand(String input){
        int lottoPrice = Integer.parseInt(input);

        if (lottoPrice % UNIT_PRICE != 0){
            throw new IllegalArgumentException("[ERROR] 로또 구입 금액은 1,000원 단위로 입력해야 합니다.");
        }
    }

    private static void validateIsNumeric(String input){
        if (!input.matches("\\d+")){
            throw new IllegalArgumentException("[ERROR] 로또 구입 금액은 숫자만 입력해야 합니다.");
        }
    }

    private static void validateIsEmpty(String input){
        if (input.isBlank()){
            throw new IllegalArgumentException("[ERROR] 로또 구입 금액에 아무것도 입력하지 않았습니다.");
        }
    }

    private static void validateIsZero(String input){
        if (input.equals("0")){
            throw new IllegalArgumentException("[ERROR] 로또 구입 금액이 0보다 커야 합니다.");
        }
    }

}
