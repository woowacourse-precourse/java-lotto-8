package lotto.view;

import java.text.NumberFormat;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import lotto.domain.Lotto;
import lotto.domain.Rank;

/*
 * 출력 전용 뷰.
 * 안내 문구, 구매 개수, 발행 번호 목록, 에러 메시지를 출력한다.
 */
public class OutputView {

    // 구입금액 입력 안내 문구
    public void purchaseAmount() {
        System.out.println("구입금액을 입력해 주세요.");
    }

    // 구매 장수 출력
    public void buyCount(int count) {
        System.out.printf("%d개를 구매했습니다.%n", count);
    }

    // 발행된 로또 번호 한 줄씩 출력
    public void ticketsNum(List<Lotto> tickets) {
        Deque<String> lines = new ArrayDeque<>();
        for (Lotto lotto : tickets) {
            lines.addLast(lotto.numbers().toString());
        }
        while (!lines.isEmpty()) {
            System.out.println(lines.removeFirst());
        }
        System.out.println();
    }

    // 당첨 통계 출력
    public void statistics(Map<Rank, Integer> counts, String yieldPercent) {
        System.out.println("당첨 통계");
        System.out.println("---");
        NumberFormat nf = NumberFormat.getInstance(Locale.KOREA);
        System.out.printf("3개 일치 (%s원) - %d개%n", nf.format(Rank.FIFTH.prize()), counts.getOrDefault(Rank.FIFTH, 0));
        System.out.printf("4개 일치 (%s원) - %d개%n", nf.format(Rank.FOURTH.prize()), counts.getOrDefault(Rank.FOURTH, 0));
        System.out.printf("5개 일치 (%s원) - %d개%n", nf.format(Rank.THIRD.prize()), counts.getOrDefault(Rank.THIRD, 0));
        System.out.printf("5개 일치, 보너스 볼 일치 (%s원) - %d개%n", nf.format(Rank.SECOND.prize()), counts.getOrDefault(Rank.SECOND, 0));
        System.out.printf("6개 일치 (%s원) - %d개%n", nf.format(Rank.FIRST.prize()), counts.getOrDefault(Rank.FIRST, 0));
        System.out.printf("총 수익률은 %s입니다.%n", yieldPercent);
    }

    // [ERROR]로 시작하는 에러 메시지 출력
    public void printError(String message) {
        System.out.println(message);
    }
}