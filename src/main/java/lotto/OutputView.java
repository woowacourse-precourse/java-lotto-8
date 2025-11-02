package lotto;


public class OutputView {
    public static void print(String s) {
        System.out.println(s);
    }


    public static void printCount(int count) {
        System.out.println(count + "개를 구매했습니다.");
    }


    public static void printTickets(Tickets tickets) {
        for (var l : tickets.asList()) {
            System.out.println(l.numbers());
        }
    }


    public static void printRanks(ResultCounter c) {
        System.out.println("3개 일치 (5,000원) - " + c.count(Rank.FIFTH) + "개");
        System.out.println("4개 일치 (50,000원) - " + c.count(Rank.FOURTH) + "개");
        System.out.println("5개 일치 (1,500,000원) - " + c.count(Rank.THIRD) + "개");
        System.out.println("5개 일치, 보너스 볼 일치 (30,000,000원) - " + c.count(Rank.SECOND) + "개");
        System.out.println("6개 일치 (2,000,000,000원) - " + c.count(Rank.FIRST) + "개");
    }


    public static void printProfit(String s) {
        System.out.println(s);
    }
}
