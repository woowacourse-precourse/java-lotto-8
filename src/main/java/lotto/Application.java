package lotto;
import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {

        String moneyinput = Console.readLine();
        int money = Integer.parseInt(moneyinput);
        int lottoCount = money/1000;

        String correctNums = Console.readLine();
        String [] listCorrectNum = correctNums.split(",");

        String bonus = Console.readLine();
        int bonusNumber = Integer.parseInt(bonus);


        // TODO: 프로그램 구현
    }
}
