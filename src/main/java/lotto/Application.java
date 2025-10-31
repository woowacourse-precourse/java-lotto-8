package lotto;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

public class Application {
    public static void main(String[] args) {
        System.out.println("구입금액을 입력해 주세요.");
        String input = Console.readLine();
        List<Lotto> lottoList = new ArrayList<>();
        int amount;
        int LottoCount;

        try {
            amount = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 올바른 숫자를 입력해 주세요.");
        }
        if(amount <= 0 || amount % 1000 != 0) {
            throw new IllegalArgumentException("[ERROR] 구입금액은 1000원 단위로 입력해 주세요.");
        } else {
            LottoCount = amount / 1000;
            System.out.println("\n" + LottoCount + "개를 구매했습니다.");
        }

        for(int i = 0; i < LottoCount; i++) {
            HashSet<Integer> set = new HashSet<>();
            while(set.size() < 6) {
                set.add(Randoms.pickNumberInRange(1, 45));
            }
            List<Integer> numList = new ArrayList<>(set);
            Collections.sort(numList);
            lottoList.add(new Lotto(numList));
            System.out.println(numList);
        }
    }
}
