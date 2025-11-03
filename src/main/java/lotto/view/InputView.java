package lotto.view;

import camp.nextstep.edu.missionutils.Console;

import java.util.ArrayList;
import java.util.List;

public class InputView {

    public int printCost(){
        while(true){
            try{
                System.out.println("구입금액을 입력해 주세요.");
                String input = Console.readLine();
                validateCost(input);
                int cost = Integer.parseInt(input);
                return cost;
            }catch(IllegalArgumentException e){
                System.out.println(e.getMessage());
            }
            System.out.println();
        }
    }

    public List<Integer> inputWinningNumbers(){
        while(true){
            try{
                System.out.println("당첨 번호를 입력해 주세요.");
                String input = Console.readLine();
                validateWinningNumber(input);
                List<Integer> Numbers = parseWinningNumber(input);
                System.out.println();
                return Numbers;
            }catch(IllegalArgumentException e){
                System.out.println(e.getMessage());
            }
            System.out.println();
        }
    }

    public int inputBonusNumber(){
        while(true){
            try{
                System.out.println("보너스 번호를 입력해 주세요.");
                String inputBonus = Console.readLine();
                validateBonusNumber(inputBonus);
                System.out.println();
                return Integer.parseInt(inputBonus);
            }catch(IllegalArgumentException e){
                System.out.println(e.getMessage());
            }
            System.out.println();
        }
    }

    public void validateCost(String cost){
        if(cost == null || cost.isBlank()){
            throw new IllegalArgumentException("[ERROR] 로또 구입 금액을 잘못 입력했습니다.");
        }
        if(!cost.matches("\\d+")){
            throw new IllegalArgumentException("[ERROR] 로또 구입 금액은 숫자만 입력해야 합니다.");
        }
    }

    public void validateWinningNumber(String number){
        if(number == null || number.isBlank()){
            throw new IllegalArgumentException("[ERROR] 당첨 번호를 잘못 입력했습니다.");
        }
        if(!number.matches("^\\d+(,\\d+)*$")){
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 쉼표(,)로 구분된 숫자만 입력해야 합니다.");
        }
    }

    public List<Integer> parseWinningNumber(String input){
        String[] inputNumbers = input.trim().split(",");
        List<Integer> Numbers = new ArrayList<>();
        for(String number : inputNumbers){
            Numbers.add(Integer.parseInt(number));
        }
        return Numbers;
    }

    public void validateBonusNumber(String number){
        if(number == null || number.isBlank()){
            throw new IllegalArgumentException("[ERROR] 보너스 번호를 잘못 입력했습니다.");
        }
        if(!number.matches("\\d+")){
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 숫자만 입력해야 합니다.");
        }
    }
}
