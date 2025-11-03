package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import lotto.model.Lotto;

import java.util.ArrayList;
import java.util.List;

public class InputView {

    private static final String NUMBER_DIVIDER = ",";
    private InputValidator inputValidator;

    public InputView(InputValidator inputValidator){
        this.inputValidator = inputValidator;
    }

    public Integer insertMoney(){
        String inputMoney;
        do {
            ViewEnum.INPUT_MONEY_MSG.print();
            inputMoney = Console.readLine().trim();
        }while(!inputValidator.valMoney(inputMoney));
        return Integer.parseInt(inputMoney);
    }

    public Lotto collectLotto(){
        String inputNumbers;
        do {
            ViewEnum.INPUT_NUMBER_MSG.print();
            inputNumbers = Console.readLine();
        }while(!inputValidator.valLottoNumbers(inputNumbers.split(NUMBER_DIVIDER)));
        return new Lotto(divideNumbers(inputNumbers));
    }

    public Integer collectBonus(){
        String bonus;
        do {
            ViewEnum.INPUT_BONUS_NUMBER_MSG.print();
            bonus = Console.readLine().trim();
        }while(!inputValidator.valBonus(bonus));
        return Integer.parseInt(bonus);
    }

    private List<Integer> divideNumbers(String inputNumbers){
        String[] spitedNum = inputNumbers.split(NUMBER_DIVIDER);
        ArrayList<Integer> retNumbers = new ArrayList<>();
        for(String num : spitedNum){
            retNumbers.add(Integer.parseInt(num.trim()));
        }
        return retNumbers;
    }
}
