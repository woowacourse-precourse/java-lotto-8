package lotto.view;

import camp.nextstep.edu.missionutils.Console;

import java.util.*;

public class InputView {
    private final String LOTTO_PRICE_INPUT_MESSAGE = "구입 금액을 입력해 주세요.";
    private final String LOTTO_NUMBER_SPLIT = ",";
    private final String LOTTO_WINNING_NUMBER_INPUT_MESSAGE = "당첨 번호를 입력해 주세요.";
    private final String LOTTO_BONUS_NUMBER_INPUT_MESSAGE = "보너스 번호를 입력해주세요.";

    private final String ERROR_PREFIX = "[ERROR] ";
    private final String ERROR_PRICE_MUST_BE_THOUSAND_MESSAGE = "가격은 천원 단위여야 합니다.";
    private final String ERROR_PRICE_FORMAT_MESSAGE = "가격은 숫자여야 합니다.";
    private final String ERROR_NUMBER_FORMAT_MESSAGE = "당첨 번호는 숫자를 입력해야 합니다.";
    private final String ERROR_BONUS_NUMBER_FORMAT_MESSAGE = "보너스 번호는 숫자여야 합니다.";
    private final String ERROR_WINNING_NUMBER_COUNT_MESSAGE = "당첨 번호는 6개를 입력해야 합니다.";
    private final String ERROR_NUMBER_OUT_OF_RANGE_MESSAGE = "당첨 번호는 1 이상 45 이하여야 합니다.";
    private final String ERROR_NUMBER_DUPLICATED_MESSAGE = "당첨 번호는 중복될 수 없습니다.";
    private final String ERROR_BONUS_NUMBER_OUT_OF_RANGE_MESSAGE = "보너스 번호는 1이상 45 이하여야 합니다.";


    public int readPurchasePrice(){
        System.out.println(LOTTO_PRICE_INPUT_MESSAGE);
        try{
            int price = Integer.parseInt(Console.readLine());
            priceValidate(price);

            return price;
        }catch (NumberFormatException e){
            throw new IllegalArgumentException(ERROR_PREFIX + ERROR_PRICE_FORMAT_MESSAGE);
        }
    }

    public List<Integer> readWinningNumbers(){
        System.out.println("\n" + LOTTO_WINNING_NUMBER_INPUT_MESSAGE);
        try{
            String input = Console.readLine();

            return (winningNumbersValidate(List.of(input.split(LOTTO_NUMBER_SPLIT))));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ERROR_PREFIX + ERROR_NUMBER_FORMAT_MESSAGE);
        }
    }

    public int readBonusNumber(){
        System.out.println("\n" + LOTTO_BONUS_NUMBER_INPUT_MESSAGE);
        try{
            int bonusNumber = Integer.parseInt(Console.readLine());
            bonusNumberValidate(bonusNumber);

            return bonusNumber;
        }catch (NumberFormatException e){
            throw new IllegalArgumentException(ERROR_PREFIX + ERROR_BONUS_NUMBER_FORMAT_MESSAGE);
        }
    }

    public void priceValidate(int price){
        if (price % 1000 != 0){
            throw new IllegalArgumentException(ERROR_PREFIX + ERROR_PRICE_MUST_BE_THOUSAND_MESSAGE);
        }
    }

    public List<Integer> winningNumbersValidate(List<String> input){
        List<Integer> winningNumbers = new ArrayList<>();
        if (input.size() != 6) throw new IllegalArgumentException(ERROR_PREFIX + ERROR_WINNING_NUMBER_COUNT_MESSAGE);
        for (String str : input) {
            int Number = Integer.parseInt(str);
            if (winningNumbers.contains(Number)) throw new IllegalArgumentException(ERROR_PREFIX + ERROR_NUMBER_DUPLICATED_MESSAGE);
            if (Number < 1 || Number > 45) throw new IllegalArgumentException(ERROR_PREFIX + ERROR_NUMBER_OUT_OF_RANGE_MESSAGE);
            winningNumbers.add(Number);
        }
        return winningNumbers;
    }

    public void bonusNumberValidate(int bonusNumber){
        if (bonusNumber < 1 || bonusNumber > 45 ) {
            throw new IllegalArgumentException(ERROR_PREFIX + ERROR_BONUS_NUMBER_OUT_OF_RANGE_MESSAGE);
        }
    }
}
