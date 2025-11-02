package lotto.view.input.util;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import lotto.domain.Lotto;

public class InputValidator {
    private final static int PURCHASE_UNIT = 1000;

    public int validatePurchase(String purchase) {
        int amount = parsePurchaseAmount(purchase);
        validateAmountUnit(amount);

        return amount;
    }

    public void checkBonusNumDuplicate(Lotto lotto, int bonusNumber){
        lotto.checkBonusNumDuplicate(bonusNumber);
        validateNumberDomain(bonusNumber);
    }

    public List<Integer> validateLottoNumber(String lottoNumbers){
        List<Integer> numbers = splitLottoNumber(lottoNumbers);
        validateLottoNumberDuplicate(numbers);

        return numbers;
    }

    private List<Integer> splitLottoNumber(String lottoNumbers) {
        List<Integer> result = new ArrayList<>();

        String[] split = lottoNumbers.split(",");
        for (String s : split) {
            int number = parseLottoNumber(s.trim());
            validateNumberDomain(number);
            result.add(number);
        }

        return result;
    }

    private int parseLottoNumber(String numberString) {
        try {
            return Integer.parseInt(numberString);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 숫자여야 합니다.");
        }
    }

    private void validateLottoNumberDuplicate(List<Integer> numbers) {
        Set<Integer> unique = new HashSet<>(numbers);
        if (unique.size() != numbers.size()) {
            throw new IllegalArgumentException("[ERROR] 로또 번호에 중복된 숫자가 있습니다.");
        }
    }

    private int parsePurchaseAmount(String purchase) {
        try {
            return Integer.parseInt(purchase);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 금액은 숫자여야 합니다.");
        }
    }

    private void validateAmountUnit(int amount) {
        if (amount <= 0 || amount % PURCHASE_UNIT != 0) {
            throw new IllegalArgumentException("[ERROR] 금액은 " + PURCHASE_UNIT + "원 단위의 양수여야 합니다.");
        }
    }

    private void validateNumberDomain(int number){
        if(1>number || number>45){
            throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
    }
}
