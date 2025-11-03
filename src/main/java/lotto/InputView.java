package lotto;

import java.util.*;


import camp.nextstep.edu.missionutils.Console;

public class InputView {

    public LottoParser lottoParser = new LottoParser();

    public int inputMoney() {
        System.out.println("구입금액을 입력해주세요");
        String money = Console.readLine();

        return lottoParser.moneyParser(money);
    }

    public List<Integer> inputWinningNumber(){
        System.out.println("당첨 번호를 입력해 주세요.");
        String winningNumber = Console.readLine();

        return lottoParser.winningNumberParser(winningNumber);
    }

    public int inputBonusNumber(){
        System.out.println("보너스 번호를 입력해 주세요.");
        String bonusNumber = Console.readLine();

        return lottoParser.bonusNumberParser(bonusNumber);
    }
}
