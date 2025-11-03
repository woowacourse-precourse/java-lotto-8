package lotto;
import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.List;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        System.out.println("구입금액을 입력해 주세요.");
        int cash;
        int buyNum;

        while(true){
            String input = Console.readLine();
            try{
                int c = Integer.parseInt(input);

                if(c <= 0){
                    throw new IllegalArgumentException("[ERROR] 1,000원 이상만 구입 가능합니다.");
                }

                if(c % 1000 != 0){
                    throw new IllegalArgumentException("[ERROR] 1,000원 단위만 구입 가능합니다.");
                }
                cash = c;
                buyNum = cash / 1000;
                break;
            } catch(NumberFormatException e){
                System.out.println("[ERROR] 숫자만 입력하세요");
            } catch(IllegalArgumentException e){
                System.out.println(e.getMessage());
            }
        }

        System.out.println("\n"+buyNum+"개를 구매했습니다");

        MyLotto myLotto = new MyLotto(cash);

        for(int i=0;i<buyNum;i++){
            Lotto lotto = new Lotto(Randoms.pickUniqueNumbersInRange(1,45,6));
            lotto.print();
            myLotto.addLotto(lotto);
        }

        System.out.println("\n당첨 번호를 입력해 주세요");
        String corrStr = Console.readLine();
        String[] arr = corrStr.split(",");
        List<Integer> corr = new ArrayList<>();
        for(String s : arr){
            corr.add(Integer.parseInt(s.trim()));
        }

        System.out.println("\n보너스 번호를 입력해 주세요.");
        int bonus = Integer.parseInt(Console.readLine());
        myLotto.setCorrection(corr, bonus);

        System.out.println("\n당첨 통계");
        System.out.println("---");
        myLotto.checkResult();

    }
}
