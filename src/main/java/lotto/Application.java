package lotto;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;

import java.util.*;

public class Application {
    static List<List<Integer>> generateRandomNums(int loopCount){
        List<List<Integer>> list = new ArrayList<>();
        for (int i = 0; i < loopCount; i++) {
            List<Integer> nums = Randoms.pickUniqueNumbersInRange(1, 45, 6);
            Collections.sort(nums);
            list.add(nums);
            System.out.println(list.get(i));
        }
        return list;
    }

    static List<Integer> setWinNums(){
        String[] nums = Console.readLine().split(",");
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < nums.length; i++){
            list.add(Integer.parseInt(nums[i]));
        }
        return list;
    }

    static Integer setAddtionalNum(){
        String num = Console.readLine();
        return Integer.parseInt(num);
    }

    public static void main(String[] args) {
        System.out.println("구입금액을 입력해 주세요");
        String price = Console.readLine();
        int loopCount = Integer.parseInt(price)/1000;

        System.out.println("\n" + loopCount + "개를 구매했습니다.");
        List<List<Integer>> list = generateRandomNums(loopCount);

        System.out.println("당첨 번호를 입력해 주세요.");
        List<Integer> winNums = setWinNums();

        System.out.println("보너스 번호를 입력해 주세요.");
        Integer additionalNum = setAddtionalNum();

    }
}
