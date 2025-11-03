package lotto;

import camp.nextstep.edu.missionutils.Console;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현

        System.out.println("구입금액을 입력해 주세요.");
        Integer money = Integer.valueOf(Console.readLine());

        //money%1000 검증
        try {
            if (money % 1000 != 0) {
                throw new IllegalArgumentException();
            }
        }catch (IllegalArgumentException e) {
            System.out.println("[ERROR] 구입 금액은 1,000원 단위로 입력해야 합니다.");
            money = Integer.valueOf(Console.readLine());
        }

        Integer counts = money/1000;

        System.out.println("%d개를 구매했습니다.");

        List<List<Integer>> lottoNums= Lotto.getLottoNums(counts);

        for(int i=0; i<counts;i++){
            List<Integer> lottonum=lottoNums.get(i);
            System.out.println();
        }

        System.out.println("당첨 번호를 입력해 주세요.");
        List<String> winningNumString=List.of(Console.readLine().split(","));
        List<Integer> winningNums=new java.util.ArrayList<>();

        for(String num:winningNumString){
            winningNums.add(Integer.valueOf(num));
        }

        System.out.println("보너스 번호를 입력해 주세요.");

        Integer bonus=Integer.valueOf(Console.readLine());

        System.out.println("당첨 통계");
        System.out.println("---");


    }
}
