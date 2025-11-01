package lotto.view;

import camp.nextstep.edu.missionutils.Console;

import java.util.ArrayList;
import java.util.List;

public class InputView {

    public int printCost(){
        System.out.println("구입금액을 입력해 주세요.");
        String input = Console.readLine();
        System.out.println();
        return Integer.parseInt(input);
    }

    public List<Integer> inputWinningNumbers(){
        System.out.println("당첨 번호를 입력해 주세요.");
        String input = Console.readLine();
        String[] inputNumbers = input.trim().split(",");

        List<Integer> Numbers = new ArrayList<>();
        for(String number : inputNumbers){
            Numbers.add(Integer.parseInt(number));
        }

        System.out.println();
        return Numbers;
    }

    public int inputBonusNumber(){
        System.out.println("보너스 번호를 입력해 주세요.");
        String inputBonus = Console.readLine();
        System.out.println();
        return Integer.parseInt(inputBonus);
    }
}
