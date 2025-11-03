package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import lotto.domain.WinningNumbers;
import lotto.support.Parser;


import java.util.List;

public class InputView {

    public int readLottoCount(){

        System.out.println("구입금액을 입력해 주세요.");
        int purchaseAmount = Integer.parseInt(Console.readLine());
        System.out.println();

        if (purchaseAmount % 1000 != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 단위여야 합니다");

        }

        return purchaseAmount/1000;
    }

    public WinningNumbers readWinningNumbersAndBonus(){
        System.out.println("당첨 번호를 입력해 주세요.");
        String winningNumbersInput = Console.readLine();
        System.out.println();

        System.out.println("보너스 번호를 입력해 주세요.");
        String bonusNumberInput = Console.readLine();

        List<Integer> winningNumbers = Parser.parseWinningNumbers(winningNumbersInput);
        int bonusNumber = Parser.parseBonusNumber(bonusNumberInput);

        return new WinningNumbers(winningNumbers, bonusNumber);
    }


}
