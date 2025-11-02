package lotto;
import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        //로또에 쓸 돈 입력받기(따로 빼기)
        public int inputMoney() {
            System.out.println("구입금액을 입력해 주세요.");
            String moneyinput = Console.readLine();

            int money = Integer.parseInt(moneyinput);
            int lottoCount = money/1000;

            return lottoCount;
        }

        //로또번호 입력받기(따로 빼기)
        String correctNums = Console.readLine();
        String [] listCorrectNum = correctNums.split(",");

        //보너스숫자 입력받기(따로 빼기)
        String bonus = Console.readLine();
        int bonusNumber = Integer.parseInt(bonus);


        // TODO: 프로그램 구현
    }
}
