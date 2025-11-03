package lotto;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;

import java.text.DecimalFormat;
import java.util.*;

public class Application {
    static List<List<Integer>> generateRandomNums(int loopCount){
        List<List<Integer>> list = new ArrayList<>();
        for (int i = 0; i < loopCount; i++) {
            List<Integer> immutableNums = Randoms.pickUniqueNumbersInRange(1, 45, 6);
            List<Integer> nums = new ArrayList<>(immutableNums);
            Collections.sort(nums);
            list.add(nums);
            System.out.println(list.get(i));
        }
        return list;
    }

    static List<Integer> setWinNums(List<Integer> checkNums){
        String[] nums = Console.readLine().split(",");
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < nums.length; i++){
            int n = validateNum(nums[i], checkNums);
            list.add(n);
        }
        return list;
    }

    static Integer setAddtionalNum(List<Integer> checkNums){
        String num = Console.readLine();
        int n = validateNum(num, checkNums);
        return n;
    }

    static void gameResult(List<List<Integer>> list, List<Integer> winNums, Integer addtionalNum){
        int t = list.size();
        Lotto lotto = new Lotto(winNums);
        int sum = 0;
        int[] resultPrice = {5000, 50000, 1500000, 30000000, 2000000000};
        int[] stats = {0, 0, 0, 0, 0};
        for (int i = 0; i < t; i++){
            List<Integer> nums = list.get(i);
            int n = lotto.result(nums, addtionalNum);
            if (n >= 0){
                stats[n] += 1;
                sum += resultPrice[n];
            }
        }
        double yield = (double) sum / (t*1000) * 100; // 수익률
        printResult(stats, resultPrice, yield);
    }

    static void printResult(int[] stats, int[] resultPrice, double yield){
        for(int i = 0; i < stats.length; i++){
            DecimalFormat df = new DecimalFormat("###,###");
            String format = df.format(resultPrice[i]);
            if(i == 3){
                System.out.printf("5개 일치, 보너스 볼 일치 (%s원) - %d개\n", format, stats[i]);
                continue;
            }
            if(i == 4){
                System.out.printf("6개 일치 (%s원) - %d개\n", format, stats[i]);
                continue;
            }
            System.out.printf("%d개 일치 (%s원) - %d개\n", i+3, format, stats[i]);
        }
        System.out.printf("총 수익률은 %.1f%%입니다.\n", yield);
    }

    static int validatePrice(){
        String price = Console.readLine();
        int n;
        try {
            n = Integer.parseInt(price);
        } catch(NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 정수 값만 허용 됩니다.");
        }
        if (n <= 0) {
            throw new IllegalArgumentException("[ERROR] 1000원 이상의 금액을 입력해야 합니다.");
        }
        if (n % 1000 != 0){
            throw new IllegalArgumentException("[ERROR] 1000의 배수만 가능합니다.");
        }
        return n / 1000;
    }

    static int validateNum(String num, List<Integer> checkNums){
        int n;
        try{
            n = Integer.parseInt(num);
        }
        catch(IllegalArgumentException e){

            throw new IllegalArgumentException("[ERROR] 정수 값만 허용 됩니다.");
        }
        if (n < 0 || n > 45){
            throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
        if (checkNums.contains(n)){
            throw new IllegalArgumentException("[ERROR] 당첨번호들과 보너스 번호는 서로 달라야 합니다.");
        }
        checkNums.add(n);
        return n;
    }

    public static void main(String[] args) {
        try {
            System.out.println("구입금액을 입력해 주세요.");
            int loopCount = validatePrice();

            System.out.println("\n" + loopCount + "개를 구매했습니다.");
            List<List<Integer>> list = generateRandomNums(loopCount);

            List<Integer> checkNums = new ArrayList<>();
            System.out.println("\n당첨 번호를 입력해 주세요.");
            List<Integer> winNums = setWinNums(checkNums);

            System.out.println("\n보너스 번호를 입력해 주세요.");
            Integer additionalNum = setAddtionalNum(checkNums);

            System.out.println("\n당첨 통계\n---");
            gameResult(list, winNums, additionalNum);
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
}
