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

        System.out.println("\n"+buyNum+"개를 구매했습니다.");

        MyLotto myLotto = new MyLotto(cash);

        for(int i=0;i<buyNum;i++){
            Lotto lotto = new Lotto(Randoms.pickUniqueNumbersInRange(1,45,6));
            lotto.print();
            myLotto.addLotto(lotto);
        }


        System.out.println("\n당첨 번호를 입력해 주세요");
        List<Integer> corr;
        while(true){
            String corrStr = Console.readLine();
            try{
                String[] arr = corrStr.split(",");

                if(arr.length != 6){
                    throw new IllegalArgumentException("[ERROR] 당첨 번호는 6개 입니다.");
                }

                List<Integer> temp = new ArrayList<>();

                for(String s : arr){
                    int num;
                    try{
                        num = Integer.parseInt(s.trim());
                    }catch(NumberFormatException e){
                        throw new IllegalArgumentException("[ERROR} 숫자만 입력하세요");
                    }

                    if(temp.contains(num)){
                        throw new IllegalArgumentException("[ERROR] 숫자는 중복될 수 없습니다.");
                    }

                    temp.add(num);
                }
                corr = temp;
                break;
            }catch (IllegalArgumentException e){
                System.out.println(e.getMessage());
            }
        }



        System.out.println("\n보너스 번호를 입력해 주세요.");
        int bonus;
        while(true){
            String input = Console.readLine();
            try{
                int num = Integer.parseInt(input);

                if(num < 1 || num > 45){
                    throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
                }

                if(corr.contains(num)){
                    throw new IllegalArgumentException("[ERROR] 숫자는 중복될 수 없습니다.");
                }

                bonus = num;
                break;
            }catch(NumberFormatException e){
                throw new IllegalArgumentException("[ERROR} 숫자만 입력하세요");
            }catch (IllegalArgumentException e){
                System.out.println(e.getMessage());
            }
        }

        myLotto.setCorrection(corr, bonus);

        System.out.println("\n당첨 통계");
        System.out.println("---");
        myLotto.checkResult();

    }
}
