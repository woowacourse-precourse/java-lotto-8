package lotto.view;

import camp.nextstep.edu.missionutils.Console;

public class InputView {
    private static final String INPUT_MONEY_MESSAGE = "구입금액을 입력해 주세요.";
    private static final String INPUT_LOTTO_NUMBERS_MESSAGE = "당첨 번호를 입력해 주세요.";
    private static final String INPUT_BONUS_NUMBER_MESSAGE = "보너스 번호를 입력해 주세요.";

    // == 입력 요청 메서드 == //
    public String askForMoney() {
        printInputMoneyMessage();
        return readLine();
    }

    public String askForLottoNumbers() {
        printInputLottoNumbersMessage();
        return readLine();
    }

    public String askForBonusNumbers() {
        printInputBonusNumbersMessage();
        return readLine();
    }

    // == 메시지 출력 메서드 == //
    public void printError(String errorMessage) {
        System.out.println(errorMessage);
    }
    
    private void printInputLottoNumbersMessage() {
        System.out.println(INPUT_LOTTO_NUMBERS_MESSAGE);
    }

    private void printInputMoneyMessage() {
        System.out.println(INPUT_MONEY_MESSAGE);
    }

    private void printInputBonusNumbersMessage() {
        System.out.println(INPUT_BONUS_NUMBER_MESSAGE);
    }

    // == 입력 메서드 == //
    private String readLine() {
        return Console.readLine();
    }
}
