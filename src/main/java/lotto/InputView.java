package lotto;

import camp.nextstep.edu.missionutils.Console;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class InputView {
    public static Integer readPurchaseAmount() {
        int ticketAmount, ticketCount;

        while (true) {
            System.out.println("구입금액을 입력해 주세요.");
            String input = Console.readLine();

            try {
                InputValidator.isNullOrEmpty(input);
                ticketAmount = InputValidator.parseToInt(input);
                ticketCount = InputValidator.dividedByThousand(ticketAmount);
                return ticketCount;
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public static Lotto readWinningLotto() {
        int lottoNum;

        while(true){
            System.out.println("\n당첨 번호를 입력해 주세요.");
            String input = Console.readLine();

            try{
                //유효성 검증
                InputValidator.isNullOrEmpty(input);
                List<String> stringWinnigLotto = InputValidator.parseWithComma(input);

                List<Integer> winningLotto = new ArrayList<>();
                for(String str : stringWinnigLotto){
                    lottoNum = InputValidator.parseToInt(str);
                    InputValidator.isOutOfRange(lottoNum);
                    winningLotto.add(lottoNum);
                }
                Lotto lotto = new Lotto(winningLotto);
                return lotto;
            }
            catch(IllegalArgumentException e){
                System.out.println(e.getMessage());
            }
        }
    }

    public static Integer readBonusLotto() {
        int bonusLotto;
        while(true){
            System.out.println("보너스 번호를 입력해 주세요.");
            String input = Console.readLine();

            try{
                InputValidator.isNullOrEmpty(input);
                bonusLotto = InputValidator.parseToInt(input);
                InputValidator.isOutOfRange(bonusLotto);
                return bonusLotto;
            }
            catch(IllegalArgumentException e){
                System.out.println(e.getMessage());
            }
        }
    }
}
