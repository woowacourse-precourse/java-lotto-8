package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import lotto.domain.Lotto;
import lotto.dto.LottoWinningNumber;
import lotto.model.StringParser;

import java.util.List;
import java.util.function.Function;

public class InputView {
    private static final String amountInputInstruction = "구입금액을 입력해 주세요.";
    private static final String numbersInputInstruction = "당첨 번호를 입력해 주세요.";
    private static final String bonusNumberInputInstruction = "보너스 번호를 입력해 주세요.";
    
    public static int readAmount(){
        int amount = readUntilNoException(amountInputInstruction, StringParser::parseInt);
        validateThousands(amount);
        return amount;
    }

    public static LottoWinningNumber readWinningNumbers(){
        List<Integer> numbers = readUntilNoException(numbersInputInstruction, InputView::convertToLottoNumbers);

        int bonusNumber = readUntilNoException(bonusNumberInputInstruction, StringParser::parseInt);
        validateLottoNumberRange(bonusNumber);

        return new LottoWinningNumber(new Lotto(numbers), bonusNumber);
    }

    private static List<Integer> convertToLottoNumbers(String text){
        List<Integer> splitNumbers = StringParser.splitToIntArray(text);
        splitNumbers.forEach(InputView::validateLottoNumberRange);
        return splitNumbers;
    }

    private static <T> T readUntilNoException(String instruction, Function<String, T> parser){
        try{
            System.out.println(instruction);
            return parser.apply(Console.readLine());
        }catch (IllegalArgumentException | IllegalStateException e){
            OutputView.printError(e.getMessage());
            return readUntilNoException(instruction, parser);
        }
    }



    private static void validateThousands(int num){
        if(num % 1000 != 0){
            throw new IllegalArgumentException("금액은 1,000원 단위여야 합니다.");
        }
    }

    private static void validateLottoNumberRange(int num){
        if(num < 1 || num > 45){
            throw new IllegalArgumentException("로또 번호의 범위는 1 ~ 45 사이여야 합니다.");
        }
    }


}
