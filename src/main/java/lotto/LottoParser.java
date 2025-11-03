package lotto;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class LottoParser {

    public int moneyParser(String money){

        try{
            return Integer.parseInt(money);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 숫자만 입력해야 합니다.");
        }


    }

    public List<Integer> winningNumberParser(String winningNumber){
        return Arrays.stream(winningNumber.split(","))
                .map(String::trim)
                .map(Integer::parseInt)
                .collect(Collectors.toList());
    }

    public int bonusNumberParser(String bonusNumber){
        return Integer.parseInt(bonusNumber);
    }
}
