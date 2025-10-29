package lotto;

import camp.nextstep.edu.missionutils.Console;

import java.util.ArrayList;
import java.util.List;

public class LottoInput {
    public List<Integer> LottoInput(){
        System.out.println("당첨 번호를 입력해 주세요.");
        String input = Console.readLine();
        String[] numbers = input.split(",");
        List<Integer> LottoNumbers = new ArrayList<>();
        for(int i=0; i< numbers.length; i++){
            String num = numbers[i].trim();
            InputValidator.checkNumeric(num);
            int n = Integer.parseInt(num);
            InputValidator.checkRange(n);
            LottoNumbers.add(n);
        }
        InputValidator.checkSize(LottoNumbers);
        InputValidator.checkDuplicate(LottoNumbers);
        return LottoNumbers;
    }
}
