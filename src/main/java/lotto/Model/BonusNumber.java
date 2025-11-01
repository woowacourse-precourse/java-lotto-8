package lotto.Model;

public class BonusNumber {

    private int bonusNumber;

    public BonusNumber(String bonusNumber){
        validateIsEmpty(bonusNumber);
        validateIsNumeric(bonusNumber);

        this.bonusNumber = Integer.parseInt(bonusNumber);

        validateNumberRange(this.bonusNumber);
    }

    private void validateIsEmpty(String number){
        if (number.isBlank()){
            throw new IllegalArgumentException("[ERROR] 보너스 번호를 입력해야 합니다.");
        }
    }

    private void validateIsNumeric(String number){
        if (!number.matches("\\d+")){
            throw new IllegalArgumentException("[ERROR] 보너스 번호에 숫자만 입력해야 합니다.");
        }
    }

    private void validateNumberRange(int number){
        if (number < 1 || number > 45){
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 1부터 45까지의 숫자만 입력해야 합니다.");
        }
    }

}
