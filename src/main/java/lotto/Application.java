package lotto;

import camp.nextstep.edu.missionutils.Console;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import lotto.adapter.RandomNumberGenerator;
import lotto.adapter.ResultFormatter;
import lotto.application.LottoGenerator;
import lotto.domain.aggregate.PurchasedLottos;
import lotto.domain.aggregate.PurchasedLottosStatistics;
import lotto.domain.entity.Lotto;
import lotto.domain.rule.LottoRank;
import lotto.domain.vo.Money;
import lotto.domain.vo.WinningLotto;
import lotto.exception.CustomException;

public class Application {
    public static void main(String[] args) {
        try {
            run();
        } catch (RuntimeException e) {
            if (e instanceof CustomException) {
                System.out.println(e.getMessage());
                return;
            }

            System.out.println("[ERROR] " + e.getMessage());
        }
    }

    private static void run() {
        Money money = readMoney();
        PurchasedLottos purchased = buyLottos(money);
        printPurchased(purchased);

        WinningLotto winning = readWinning();

        printStatistics(purchased, winning, money);
    }

    private static Money readMoney() {
        System.out.println("구입금액을 입력해 주세요.");
        String line = Console.readLine();
        int amount = Integer.parseInt(line);
        return new Money(amount);
    }

    private static PurchasedLottos buyLottos(Money money) {
        int count = money.lottoCount();
        LottoGenerator generator = new LottoGenerator(new RandomNumberGenerator());
        List<Lotto> created = IntStream.range(0, count)
                .mapToObj(i -> generator.generate())
                .collect(Collectors.toList());

        return new PurchasedLottos(created);
    }

    private static void printPurchased(PurchasedLottos purchased) {
        System.out.println(purchased.size() + "개를 구매했습니다.");
        for (Lotto lotto : purchased.getLottos()) {
            System.out.println(lotto.numbers());
        }
    }

    private static WinningLotto readWinning() {
        System.out.println("당첨 번호를 입력해 주세요.");
        String numbersLine = Console.readLine();
        List<Integer> numbers = Arrays.stream(numbersLine.split(","))
                .map(String::trim)
                .map(Integer::parseInt)
                .collect(Collectors.toList());

        System.out.println("보너스 번호를 입력해 주세요.");
        int bonus = Integer.parseInt(Console.readLine());

        return new WinningLotto(numbers, bonus);
    }

    private static void printStatistics(PurchasedLottos purchased, WinningLotto winning, Money money) {
        System.out.println("당첨 통계");
        System.out.println("---");

        Map<LottoRank, Integer> counts = purchased.countRanks(winning);
        ResultFormatter formatter = new ResultFormatter();

        LottoRank[] order = {LottoRank.FIFTH, LottoRank.FOURTH, LottoRank.THIRD, LottoRank.SECOND, LottoRank.FIRST};
        for (LottoRank rank : order) {
            System.out.println(formatter.formatRankCount(rank, counts.get(rank)));
        }

        PurchasedLottosStatistics stats = new PurchasedLottosStatistics(counts, money);
        System.out.println(formatter.formatProfitRate(stats.profitRate()));
    }
}
