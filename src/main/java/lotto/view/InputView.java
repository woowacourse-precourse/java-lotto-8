package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import lotto.exception.LottoException;

public class InputView {

    public int insertMoney() {
        while (true) {
            try {
                String input = Console.readLine();
                return validateMoney(input);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public String enterWinningNumbers() {
        String winningNumbers = Console.readLine();
        validateNumbersAndDelimiter(winningNumbers);
        return winningNumbers;
    }

    public int enterBonusNumber() {
        String bonusNumber = Console.readLine();
        return validateBonusNumbers(bonusNumber);
    }

    private int validateMoney(String input) {
        try {
            int money = Integer.parseInt(input);
            if (money < 0) {
                throw new IllegalArgumentException(LottoException.MONEY_NEGATIVE_NOT_ALLOWED);
            }
            if (money % 1000 != 0) {
                throw new IllegalArgumentException(LottoException.MONEY_FORMAT);
            }
            return money;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(LottoException.MONEY_NUMBER_FORMAT);
        }
    }

    private void validateNumbersAndDelimiter(String numbers) {
        if (!numbers.matches("[0-9,]+")) { //숫자, Delimiter 로만 이루어진 입력인지
            throw new IllegalArgumentException(LottoException.LOTTO_NUMBER_INPUT);
        }
        if(numbers.charAt(numbers.length() - 1) == ','){ //마지막은 숫자로 끝나야함
            throw new IllegalArgumentException(LottoException.LOTTO_NUMBER_INPUT);
        }
    }

    private int validateBonusNumbers(String num) {
        try{
            if(num.startsWith("0")){
                throw new IllegalArgumentException(LottoException.BONUS_NUMBER_FORMAT);
            }
            int bonusNumber = Integer.parseInt(num);
            if (bonusNumber < 0 || bonusNumber > 45) {
                throw new IllegalArgumentException(LottoException.BONUS_NUMBER_RANGE);
            }
            return bonusNumber;
        }
        catch (NumberFormatException e){
            throw new IllegalArgumentException(LottoException.BONUS_NUMBER_INPUT);
        }
    }


}
