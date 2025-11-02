package lotto;
import lotto.view.InputView;

import java.util.ArrayList;
import java.util.List;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        int money = InputView.readMoney();
        int n = money/1000;
        System.out.println(n + "개를 구매했습니다.");
        List<List> lists = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            List<Integer> list =  InputView.readList();
            lists.add(list);
            Lotto lotto = new Lotto(list);
            System.out.println(lotto);
        }
    }
}
