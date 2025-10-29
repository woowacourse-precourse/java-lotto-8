package lotto.view;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

import lotto.domain.Lotto;

/*
 * 출력 전용 뷰.
 * 안내 문구, 구매 개수, 발행 번호 목록, 에러 메시지를 출력한다.
 */
public class OutputView {

    // 금액 입력 안내 문구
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
    }

    // [ERROR]로 시작하는 에러 메시지 출력
    public void printError(String message) {
        System.out.println(message);
    }
}