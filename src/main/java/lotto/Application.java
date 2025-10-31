package lotto;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        System.out.println("구매금액을 입력해 주세요.");

        int money = 0;

        while(true) {
            try {
                money = Integer.parseInt(Console.readLine());

                if(money < 1000) {
                    throw new IllegalArgumentException("[ERROR] 금액이 너무 적습니다 " + money);
                }

                break;

            } catch(NumberFormatException e) {
                System.out.println("[ERROR] 숫자만 입력 가능합니다 ");
            } catch(IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        System.out.println();
        int lottoCount = money / 1000;

        System.out.println(lottoCount + "개를 구매했습니다.");
        List<Lotto> lottos = new ArrayList<>(List.of());
        for (int i = 0; i <lottoCount; i++) {
            Lotto lotto = createLotto();
            lotto.sort();
            lottos.add(lotto);
            System.out.println(lotto.toString());
        }

        // 진퉁 번호 입력 받기
        Lotto answer = null;
        while(true) {
            System.out.println("당첨 번호를 입력해 주세요.");
            try {
                String input = Console.readLine();
                answer = new Lotto(Arrays.stream(input.split(","))
                        .map(num -> {
                            int parsedNum = Integer.parseInt(num.trim());
                            if(parsedNum >= 46 || parsedNum <= 0) {
                                throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
                            }
                            return parsedNum;
                        })
                        .toList());
                //System.out.println(answer);)
                break;
            } catch(NumberFormatException e) {
                System.out.println("[ERROR] 숫자만 입력 가능합니다 ");
            } catch(IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        // 보너스 번호 입력 받기
        int bonus = 0;
        while(true) {
            System.out.println("당첨 번호를 입력해 주세요.");
            try {
                String input = Console.readLine();
                bonus = Integer.parseInt(input);

                if(answer.getNumbers().contains(bonus)) {
                    throw new IllegalArgumentException("[ERROR] 이미 당첨 번호에 있는 번호입니다.");
                }

                if(bonus >= 46 || bonus <= 0) {
                    throw new IllegalArgumentException("[ERROR] 보너스 번호는 1부터 45 사이의 숫자여야 합니다.");
                }

                break;
            } catch(NumberFormatException e) {
                System.out.println("[ERROR] 숫자만 입력 가능합니다 ");
            } catch(IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

    }


    private static Lotto createLotto() {
        return new Lotto(Randoms.pickUniqueNumbersInRange(1,45, 6));
    }
}
