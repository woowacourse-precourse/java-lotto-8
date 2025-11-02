package lotto;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;

import java.util.*;

public class Application {
    static List<Integer> generateRandomNums(){
        List<Integer> list = Randoms.pickUniqueNumbersInRange(1, 45, 6);
        Collections.sort(list);
        return list;
    }

    public static void main(String[] args) {
        System.out.println("구입금액을 입력해 주세요");
        String price = Console.readLine();
        int loopCount = Integer.parseInt(price)/1000;

        System.out.println("\n" + loopCount + "개를 구매했습니다.");
        List<List<Integer>> list = new ArrayList<>();
        for (int i = 0; i < loopCount; i++) {
            list.add(generateRandomNums());
            System.out.println(list.get(i));
        }

//        System.out.println("당첨 번호를 입력해 주세요.");
//        List<String> winNums = List.of(Console.readLine().split(","));
//
//        System.out.println("보너스 번호를 입력해 주세요.");
//        String additionalNum = Console.readLine();

    }
}
