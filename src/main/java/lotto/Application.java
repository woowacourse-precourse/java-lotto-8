package lotto;

import java.util.ArrayList;
import java.util.List;

public class Application {
    public static void main(String[] args) {

    }

    public void run(){
        int money = inputMoney();


        Lotto winNumber = inputWinNumber();


    }

    private int inputMoney(){
        while(true){
            try{
                System.out.println("구입금액을 입력해 주세요.");
                String input = camp.nextstep.edu.missionutils.Console.readLine();
                int money = Integer.parseInt(input);

                validateMoney(money);

                return money;
            } catch(IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private void validateMoney(int money){
        if (money % 1000 != 0 | money < 1000){
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 단위이어야 합니다.");
        }
    }

    private void printLotto(int money){
        int count = money / 1000;
        LottoGenerator lottogenerator = new LottoGenerator();
        List<Lotto> lottos = new ArrayList<>();

        for(int i=0; i< count; i++){
            lottos.add(lottogenerator.generate());
        }

        System.out.println(count + "개를 구매했습니다.");
        for(Lotto lotto : lottos){
            System.out.println(lotto.getNubers());
        }
    }

    private Lotto inputWinNumber(){
        while(true){
            try{
                System.out.println("당첨 번호를 입력해 주세요.");
                String input = camp.nextstep.edu.missionutils.Console.readLine();

                String[] winNumber = input.split(",");
                List<Integer> numbers = new ArrayList<>();
                for(String num : winNumber){
                    int number = Integer.parseInt(num.trim());
                    numbers.add(number);
                }

                return new Lotto(numbers);
            } catch(IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }


}
