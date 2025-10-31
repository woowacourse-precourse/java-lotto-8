package lotto.view;

import camp.nextstep.edu.missionutils.Console;

public class InputView {

    public int inputAmount() {
        System.out.println("구입 금액을 입력해 주세요.");
        String inputAmount = Console.readLine().trim();
        //검증
        validateAmount(inputAmount);

        return Integer.parseInt(inputAmount);
    }

    private void validateAmount(String inputAmount) {
        try {
            Integer.parseInt(inputAmount); //변환 실패시 NumberFormatException 예외
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("구입금액은 숫자만 입력 가능합니다");
        }
    }
}
