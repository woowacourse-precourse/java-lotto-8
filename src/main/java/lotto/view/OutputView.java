package lotto.view;

import lotto.domain.Lotto;

import java.util.List;

public class OutputView
{
    public void printInitPrompt()
    {
        System.out.println(Message.INIT.getMessage());
    }

    public void printWinningNumbersPrompt()
    {
        System.out.println(Message.WINNINGNUMBER.getMessage());
    }

    public void printBonusNumberPrompt()
    {
        System.out.println(Message.BONUSNUMBER.getMessage());
    }

    public void printPurchaseCount(int count)
    {
        System.out.println();
        System.out.println(count + Message.AMOUNT.getMessage());
    }

    public void printLottos(List<Lotto> lottos)
    {
        for (Lotto lotto : lottos) {
            System.out.println(lotto.getNumbers());
        }
    }

    public void printStatisticsHeader()
    {
        System.out.println();
        System.out.println(Message.STATISTICS.getMessage());
        System.out.println(Message.SEPARATION.getMessage());
    }

    public void printWinningStatistics(List<Integer> statistics)
    {
        System.out.println(Message.MATCH3.getMessage() +
                Message.HYPHEN.getMessage() +
                statistics.get(0) +
                Message.NUMBER.getMessage());

        System.out.println(Message.MATCH4.getMessage() +
                Message.HYPHEN.getMessage() +
                statistics.get(1) +
                Message.NUMBER.getMessage());

        System.out.println(Message.MATCH5.getMessage() +
                Message.HYPHEN.getMessage() +
                statistics.get(2) +
                Message.NUMBER.getMessage());

        System.out.println(Message.MATCH5ANDBONUS.getMessage() +
                Message.HYPHEN.getMessage() +
                statistics.get(3) +
                Message.NUMBER.getMessage());

        System.out.println(Message.MATCH6.getMessage() +
                Message.HYPHEN.getMessage() +
                statistics.get(4) +
                Message.NUMBER.getMessage());
    }

    public void printProfitRate(double rate)
    {
        System.out.printf(Message.TOTAL.getMessage() + "%.1f" + Message.PERCENT.getMessage(), rate);
    }



    public void printError(String message)
    {
        System.out.println(message);
    }
}
