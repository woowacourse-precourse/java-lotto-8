package lotto;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;

import java.util.*;
import java.util.function.Supplier;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        System.out.println("구매금액을 입력해 주세요.");

        int money;

        while(true) {
            try {
                money = Integer.parseInt(Console.readLine());

                if(money < 1000) {
                    throw new IllegalArgumentException("[ERROR] 금액이 너무 적습니다 ");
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
            System.out.println(lotto);
        }

        // 진퉁 번호 입력 받기
        Lotto answer;
        while(true) {
            System.out.println();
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
        int bonus;
        while(true) {
            System.out.println();
            System.out.println("보너스 번호를 입력해 주세요.");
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

        // 이넘으로 결과 저장하기
        for(Lotto lotto: lottos) {
            int matches = 0;
            LottoResult result;
            for(int num : lotto.getNumbers()) {
                if(answer.getNumbers().contains(num)) {
                    matches++;
                }
            }
            boolean hasBonus = answer.getNumbers().contains(bonus);

            result = LottoResult.findGrade(matches, hasBonus);
            Counter.increment(result);
        }


        int totalEarnedMoney = 0;
        System.out.println();
        System.out.println("당첨 통계");
        System.out.println("---");
        LottoResult[] results = LottoResult.values();
        for (int i = results.length - 1; i >= 0; i--) {
            if(results[i].getMatches() == -1) continue;
            String matchCount = results[i].getMatches() + "개 일치";

            String ifHasBonus = "";
            if(results[i].getHasBonus()) {
                ifHasBonus = ", 보너스 볼 일치";
            }

            String prizeMoney = " (" + String.format("%,d", results[i].getPrize()) + "원)";

            String winningCount = Counter.getCount(results[i]) + "개";

            totalEarnedMoney += results[i].getPrize() * Counter.getCount(results[i]);

            System.out.println(matchCount + ifHasBonus + prizeMoney + " - " +winningCount);
        }

        double divide = ((double)totalEarnedMoney / money) * 100;
        double percent = Math.round(divide * 10) / 10.0;
        System.out.println("총 수익률은 " + percent + "%입니다.");
    }

    private static Lotto createLotto() {
        return new Lotto(Randoms.pickUniqueNumbersInRange(1,45, 6));
    }

    public enum LottoResult {
        FIRST(6, false, () -> 2000000000),
        SECOND(5, true, () -> 30000000),
        THIRD(5, false, () -> 1500000),
        FOURTH(4, false, () -> 50000),
        FIFTH(3, false, () -> 5000),
        ETC(-1, false, () -> 0);

        private final int matches;
        private final boolean hasBonus;
        private final Supplier<Integer> prize;

        LottoResult(int matches, boolean hasBonus, Supplier<Integer> prize) {
            this.matches = matches;
            this.hasBonus = hasBonus;
            this.prize = prize;
        }

        public int getMatches() {
            return matches;
        }

        public boolean getHasBonus() {
            return hasBonus;
        }

        public Integer getPrize() {
            return prize.get();
        }

        public static LottoResult findGrade(int matches, boolean hasBonus) {
            for(LottoResult result: values()) {
                if(result.matches == matches && result.hasBonus == hasBonus) return result;
            }

            return ETC;
        }
    }

    public static class Counter {
        private static final Map<LottoResult, Integer> counts = new EnumMap<>(LottoResult.class);

        static {
            for(LottoResult result: LottoResult.values()) {
                counts.put(result, 0);
            }
        }

        public static void increment(LottoResult result) {
            counts.put(result, counts.get(result) + 1);
        }

        public static int getCount(LottoResult result) {
            return counts.get(result);
        }
    }
}
