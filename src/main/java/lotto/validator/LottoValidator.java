package lotto.validator;

public class LottoValidator {

	public static void validateMoney(int money){
		
        if(money <= 0){
			throw new IllegalArgumentException("[ERROR] 로또 금액은 0원 이상으로 입력해주세요.");
		}

        if(money % 1000 != 0){
			throw new IllegalArgumentException("[ERROR] 로또 금액은 1000원 단위로 입력해주세요.");
		}
		
	}
}