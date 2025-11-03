package lotto;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ExceptionHandler {

    public ExceptionHandler() {
    }

    public void checkPurchaseAmountInput(String purchaseAmountInput) {
        for(int i = 0; i < purchaseAmountInput.length(); i++) {
            if('0' > purchaseAmountInput.charAt(i) || purchaseAmountInput.charAt(i) > '9') {
                throw new IllegalArgumentException("[ERROR] 구입 금액은 숫자여야 합니다.");
            }
        }
    }

    public void checkPurchaseAmount(int purchaseAmount) {
        if(purchaseAmount % 1000 != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1000원 단위여야 합니다.");
        }
    }

    public void checkPrizeNumberInput(String prizeNumberInput) {
        for(int i = 0; i < prizeNumberInput.length(); i++) {
            if(('0' > prizeNumberInput.charAt(i) || prizeNumberInput.charAt(i) > '9')
            && prizeNumberInput.charAt(i) != ',') {
                throw new IllegalArgumentException("[ERROR] 당첨 번호는 ','로 구분하는 숫자만 입력이 가능합니다.");
            }
        }
    }

    public void checkPrizeNumber(List<Integer> prizeNumbers) {
        for(Integer num : prizeNumbers) {
            if(num < 0 || num > 45) {
                throw new IllegalArgumentException("[ERROR] 로또 번호는 1에서 45 사이의 숫자여야 합니다.");
            }
        }

        Set<Integer> numSet = new HashSet<>(prizeNumbers);
        if(prizeNumbers.size() != numSet.size()) {
            throw new IllegalArgumentException("[ERROR] 중복된 번호는 허용되지 않습니다.");
        }
    }

    public void checkBonusNumberInput(String bonusNumberInput) {
        for(int i = 0; i < bonusNumberInput.length(); i++) {
            if('0' > bonusNumberInput.charAt(i) || bonusNumberInput.charAt(i) > '9') {
                throw new IllegalArgumentException("[ERROR] 보너스 번호는 숫자여야 합니다.");
            }
        }
    }

    public void checkBonusNumber(int bonusNumber, List<Integer> prizeNumbers) {
        if(bonusNumber < 0 || bonusNumber > 45) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 1에서 45 사이의 숫자여야 합니다.");
        }

        for(Integer num : prizeNumbers) {
            if(bonusNumber == num) {
                throw new IllegalArgumentException("[ERROR] 중복된 번호는 허용되지 않습니다.");
            }
        }
    }
}
