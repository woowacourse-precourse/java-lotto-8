package lotto;

import camp.nextstep.edu.missionutils.Console;

import java.util.ArrayList;
import java.util.List;

public class InputView {
    public int lottoInput(){
        System.out.println("구입금액을 입력해 주세요.");

        String input = Console.readLine();
        int chance = Integer.parseInt(input)/1000;

        return chance;

    }
    public List<Integer> winnerLotto(){
        System.out.println("당첨 번호를 입력해 주세요.");

        String input = Console.readLine();
        String[] numbers = input.split(",");
        List<Integer> winningNumbers = new ArrayList<>();

        for(int i=0; i< numbers.length; i++){
            winningNumbers.add(Integer.parseInt(numbers[i].trim()));
        }
        return winningNumbers;
    }

    public int bonusNumber(){
        System.out.println("보너스 번호를 입력해 주세요.");

        String input = Console.readLine();
        int bonus = Integer.parseInt(input);

        return bonus;
    }
}
