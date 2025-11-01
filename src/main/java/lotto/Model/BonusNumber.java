package lotto.Model;

import java.util.List;

public class BonusNumber {

    private int bonusNumber;

    public BonusNumber(String bonusNumber){
        validateIsEmpty(bonusNumber);
        validateIsNumeric(bonusNumber);

        this.bonusNumber = Integer.parseInt(bonusNumber);

        validateNumberRange();
    }

    public int getBonusNumber(){
        return this.bonusNumber;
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

    private void validateNumberRange(){
        if (this.bonusNumber < 1 || this.bonusNumber > 45){
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 1부터 45까지의 숫자만 입력해야 합니다.");
        }
    }

    public void validateIsDuplicatedWithWinningNumbers(List<Integer> winningNumbers){
        if (winningNumbers.contains(this.bonusNumber)){
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }

}
