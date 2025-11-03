package lotto;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;

import java.util.ArrayList;
import java.util.List;

public class Application {
    int lottoCount;
    List<List<Integer>> lottoList = new ArrayList<>();
    List<Integer> correctNumsList = new ArrayList<>();

    public static void main(String[] args) {
        // TODO: 프로그램 구현
    }

    public int inputMoney() {
        System.out.println("구입금액을 입력해 주세요.");
        String moneyinput = Console.readLine();

        int money = Integer.parseInt(moneyinput);
        this.lottoCount = money/1000;

        return lottoCount;
    }

    public void randomLotto() {
        System.out.println(lottoCount + "개를 구매했습니다.");

        for(int i = 0; i < lottoCount; i++) {
            List<Integer> oneLotto = Randoms.pickUniqueNumbersInRange(1, 45, 6);
            lottoList.add(oneLotto);
        }

        for (int i = 0; i < lottoCount; i++) {
            System.out.println(lottoList.get(i));
        }
    }

    public void answerNumbers() {
        System.out.println("당첨 번호를 입력해주세요.");
        String correctNums = Console.readLine();

        String[] tokens = correctNums.split(",");

        for (String token : tokens) {
            correctNumsList.add(Integer.parseInt(token));
        }
    }

    public void bonusNumber() {
        System.out.println("보너스 번호를 입력해 주세요.");
        String bonus = Console.readLine();
        int bonusNum = Integer.parseInt(bonus);
        correctNumsList.add(bonusNum);
    }
}
