package lotto.controller;

import camp.nextstep.edu.missionutils.Console;
import lotto.Lotto;
import lotto.domain.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LottoController {

    private final LottoStore store = new LottoStore();

    public void run() {
        println("구입금액을 입력해 주세요.");
        int money = parseIntOrError(Console.readLine(), "[ERROR] 구입 금액은 숫자여야 합니다.");

        List<Lotto> tickets = store.buy(money);
        println(tickets.size() + "개를 구매했습니다.");
        for (Lotto t : tickets) {
            List<Integer> view = new ArrayList<>(t.getNumbers());
            Collections.sort(view);
            println(view.toString());
        }

        println("");
        println("당첨 번호를 입력해 주세요.");
        List<Integer> winningNums = parseCsvOrError(Console.readLine());

        println("보너스 번호를 입력해 주세요.");
        int bonus = parseIntOrError(Console.readLine(), "[ERROR] 보너스 번호는 숫자여야 합니다.");

        WinningNumbers winning = new WinningNumbers(winningNums, bonus);

        LottoResult result = new LottoResult();
        result.accumulate(tickets, winning);

        println("");
        println("당첨 통계");
        println("---");
        println("3개 일치 (5,000원) - " + result.count(Rank.FIFTH) + "개");
        println("4개 일치 (50,000원) - " + result.count(Rank.FOURTH) + "개");
        println("5개 일치 (1,500,000원) - " + result.count(Rank.THIRD) + "개");
        println("5개 일치, 보너스 볼 일치 (30,000,000원) - " + result.count(Rank.SECOND) + "개");
        println("6개 일치 (2,000,000,000원) - " + result.count(Rank.FIRST) + "개");
        println("총 수익률은 " + String.format("%.1f%%", result.yieldPercent(tickets.size() * LottoStore.PRICE_PER_TICKET)) + "입니다.");
    }

    private int parseIntOrError(String text, String errorMessage) {
        try {
            return Integer.parseInt(text.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(errorMessage);
        }
    }

    private List<Integer> parseCsvOrError(String csv) {
        String[] tokens = csv.split(",");
        List<Integer> list = new ArrayList<>();
        for (String raw : tokens) {
            String s = raw.trim();
            if (s.isEmpty()) throw new IllegalArgumentException("[ERROR] 빈 값은 허용되지 않습니다.");
            try {
                list.add(Integer.parseInt(s));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("[ERROR] 로또 번호는 숫자여야 합니다.");
            }
        }
        return list;
    }

    private void println(String s) {
        System.out.println(s);
    }
}
