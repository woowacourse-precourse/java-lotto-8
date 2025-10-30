package lotto.validator;

import lotto.domain.Lotto;

public class LottoValidator {

	public static void validateMoney(int money){
		
        if(money <= 0){
			throw new IllegalArgumentException("[ERROR] 로또 금액은 0원 이상으로 입력해주세요.");
		}

        if(money % 1000 != 0){
			throw new IllegalArgumentException("[ERROR] 로또 금액은 1000원 단위로 입력해주세요.");
		}
	}

	public static void validateBonusNumber(int bonusNumber, Lotto winningNumbers){
		if (bonusNumber < 1 || bonusNumber > 45) {
			throw new IllegalArgumentException("[ERROR] 보너스 번호는 1부터 45 사이의 숫자여야 합니다.");
		}
		if (winningNumbers.getNumbers().contains(bonusNumber)) {
			throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
		}
	}
}