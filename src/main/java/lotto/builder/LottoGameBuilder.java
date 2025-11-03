package lotto.builder;

import java.util.List;
import lotto.parser.InputParser;
import lotto.view.InputView;
import lotto.view.OutputView;
import lotto.domain.LottoGame;
import lotto.exception.LottoException;

public class LottoGameBuilder {

    private static final InputView inputView = new InputView();
    private static final OutputView outputView = new OutputView();

    public static LottoGame createLottoGame(){
        List<Integer> winningNumber = setWinningNumbers();
        int bonusNumber = setBonusNumber(winningNumber);
        return new LottoGame(winningNumber, bonusNumber);
    }

    private static List<Integer> setWinningNumbers(){
        while (true){
            try{
                outputView.printLottoNumbersInfo();
                String winningNumbers = inputView.enterWinningNumbers();
                return InputParser.parseNumbers(winningNumbers);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static int setBonusNumber(List<Integer> numbers){
        outputView.printBonusNumbersInfo();
        while (true){
            try {
                int bonusNumber = inputView.enterBonusNumber();
                checkDuplicateNumber(numbers, bonusNumber);
                return bonusNumber;
            }
            catch (IllegalArgumentException e){
                System.out.println(e.getMessage());
            }
        }
    }

    private static void checkDuplicateNumber(List<Integer> numbers, int bonusNumber){
        if(numbers.contains(bonusNumber)){
            throw new IllegalArgumentException(LottoException.BONUS_NUMBER_DUPLICATE);
        }
    }

}
