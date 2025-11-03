package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import lotto.domain.Lotto;
import lotto.enums.Rank;
import lotto.exception.Validator;
import lotto.record.Result;
import lotto.record.WinNumber;

import java.util.List;


public class LottoView {

    public int inputAmount() {
        while (true) {
            try {
                System.out.println("구입금액을 입력해 주세요.");
                String raw = Console.readLine();
                int amount = Validator.parsePositiveInt(raw);
                Validator.validateAmount(amount);
                return amount;
            } catch (IllegalArgumentException e) {
                printError(e);
            }
        }
    }

    public void printLotto(List<Lotto> lottoList) {
        System.out.println(lottoList.size()+"개를 구매했습니다.");

        for(Lotto value : lottoList) {
            System.out.println(value.getNumbers().toString());
        }
    }

    public WinNumber inputWinNumber() {
        while (true) {
            try {
                System.out.println();
                System.out.println("당첨 번호를 입력해 주세요.");
                String raw = Console.readLine();
                List<Integer> nums = Validator.parseWinNumber(raw);
                Validator.validateNumberRange(nums);
                Validator.validateNoDuplicates(nums);
                return WinNumber.set(nums, 0);
            } catch (IllegalArgumentException e) {
                printError(e);
            }
        }
    }

    public int inputBonus(WinNumber winNumber) {
        while (true) {
            try {
                System.out.println();
                System.out.println("보너스 번호를 입력해 주세요.");
                String raw = Console.readLine();
                int bonus = Validator.parsePositiveInt(raw);
                Validator.validateNumberRange(bonus);
                Validator.validateNoDuplicates(winNumber.numbers(), bonus);
                return bonus;
            } catch (IllegalArgumentException e) {
                printError(e);
            }
        }
    }

    public void printStatistics(Result result, int purchaseAmount) {
        System.out.println("당첨 통계");
        System.out.println("---");
        printLine(Rank.FIFTH, result.count(Rank.FIFTH));
        printLine(Rank.FOURTH, result.count(Rank.FOURTH));
        printLine(Rank.THIRD, result.count(Rank.THIRD));
        printLine(Rank.SECOND, result.count(Rank.SECOND));
        printLine(Rank.FIRST, result.count(Rank.FIRST));
        System.out.println("총 수익률은 " + formatPercent(result.total(), purchaseAmount) + "입니다.");
    }

    private void printLine(Rank rank, int count) {
        System.out.println(rank.label() + " - " + count + "개");
    }

    private String formatPercent(long prize, int purchase) {
        if (purchase <= 0) return "0.0%";

        double rate = (double) prize / purchase * 100;
        double rounded = Math.round(rate * 10) / 10.0;

        return String.format("%,.1f%%", rounded);
    }

    private void printError(Exception e) {
        System.out.println(e.getMessage());
    }
}
