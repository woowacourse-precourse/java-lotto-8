package lotto.View;

import camp.nextstep.edu.missionutils.Console;

public class InputView {

    public static int inputPurchaseAmount(){
        System.out.println("구입 금액을 입력해주세요");

        try{
            int amount = Integer.parseInt(Console.readLine());

        }
    }
}
