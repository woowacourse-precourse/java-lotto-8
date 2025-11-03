package lotto.validation;

import lotto.domain.Lotto;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Validator {
    private static final int PURCHASE_PER_LOTTO = 1000;
    private static final int START_LOTTO_NUMBER = 1;
    private static final int END_LOTTO_NUMBER = 45;


    public int validatePurchaseAmount(String inputPurchaseAmount){
        return validateIsMultipleOf1000(
                validateIsPositive(
                        validateIsInteger(inputPurchaseAmount)));
    }

    private int validateIsInteger(String inputPurchaseAmount){
        try{
            return Integer.parseInt(inputPurchaseAmount);
        }
        catch (NumberFormatException e){
            throw new IllegalArgumentException("[ERROR] 구입 금액은 정수만 입력 가능합니다.");
        }
    }

    private int validateIsPositive(int inputPurchaseAmount){
        if(inputPurchaseAmount > 0) {
            return inputPurchaseAmount;
        }
        throw new IllegalArgumentException("[ERROR] 구입 금액은 양의 정수만 입력 가능합니다.");
    }

    private int validateIsMultipleOf1000(int inputPurchaseAmount){
        if(inputPurchaseAmount % 1000 == 0){
            return (inputPurchaseAmount/PURCHASE_PER_LOTTO);
        }
        throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 단위로만 입력 가능합니다.");
    }

    public Lotto validateWinningNumbers(String inputWinnigNumbers){
        String[] arr = inputWinnigNumbers.split(",");
        List<String> numbers = Arrays.stream(arr)
                .map(String::trim)
                .collect(Collectors.toList());
        List<Integer> winnigNumbers = validateWinningNumbersFormat(numbers);

        return new Lotto(winnigNumbers);
    }

    private static int integerParser(String num){
        try{
            return Integer.parseInt(num);
        }
        catch (NumberFormatException e){
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 정수만 입력할 수 있습니다.");
        }
    }

    private List<Integer> validateWinningNumbersFormat(List<String> inputWinningNumbers){
        List<Integer> list = inputWinningNumbers.stream()
                .map(Validator::integerParser)
                .collect(Collectors.toList());

        return validateIsDuplicated(validateInRange(list));
    }

    private List<Integer> validateInRange(List<Integer> inputWinningNumbers){
        if(inputWinningNumbers.stream().allMatch(i  -> i >= START_LOTTO_NUMBER && i <= END_LOTTO_NUMBER)){
            return inputWinningNumbers;
        }
        throw new IllegalArgumentException("[ERROR] 당첨 번호는 1과 45사이의 정수입니다.");
    }

    public static List<Integer> validateIsDuplicated(List<Integer> inputWinningNumbers){
        if(inputWinningNumbers.stream().distinct().count() != inputWinningNumbers.size()){
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 중복 입력 할 수 없습니다.");
        }
        return inputWinningNumbers;
    }

    public int compareBonusWithWinning(Lotto winningNumbers, String bonusNumber){
        int bonusNum = validateBonusNumber(bonusNumber);
        if(winningNumbers.getNumbers().contains(bonusNum)){
            throw new IllegalArgumentException("[ERROR] 당첨 번호와 보너스 번호는 중복 될 수 없습니다.");
        }
        return bonusNum;
    }

    private int validateBonusNumber(String num){
        int bonusNum = integerParser(num); //에러 메세지 수정 필요
        if(bonusNum >= START_LOTTO_NUMBER && bonusNum <= END_LOTTO_NUMBER){
            return bonusNum;
        }
        throw new IllegalArgumentException("[ERROR] 보너스 번호는 1과 45사이의 정수입니다.");
    }
}
