package lotto.io;
import camp.nextstep.edu.missionutils.Console;
import lotto.valid.InputValid;

import java.util.List;

public class Input {
  private final InputValid inputValid;

  public Input(){
    inputValid = new InputValid();
  }

  public Integer inputAmount(){
    while(true){
      try{
        System.out.println("구입금액을 입력해 주세요.");
        String userPrice = Console.readLine();
        inputValid.buyExceptionCheck(userPrice);
        return Integer.parseInt(userPrice)/1000;
      }catch (IllegalArgumentException illegalArgumentException){
        System.out.println(illegalArgumentException.getMessage());
        return inputAmount();
      }
    }
  }

  public Input inputChoiceNumber(){
    while(true){
      try{
        System.out.println("당첨 번호를 입력해 주세요.");
        String input = Console.readLine();
        inputValid.choiceNumberCheck(input);
        return this;
      }catch (IllegalArgumentException illegalArgumentException){
        System.out.println(illegalArgumentException.getMessage());
      }
    }
  }

  public List<Integer> inputBonusNumber(){
    while(true){
      try {
        System.out.println("\n보너스 번호를 입력해 주세요.");
        String input = Console.readLine();
        inputValid.bonusNumberCheck(input);
        return inputValid.getChoiceNumbers();
      }catch (IllegalArgumentException illegalArgumentException){
        System.out.println(illegalArgumentException.getMessage());
      }
    }
  }
}
