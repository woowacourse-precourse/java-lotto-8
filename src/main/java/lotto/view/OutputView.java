package lotto.view;

import java.util.List; // import
import lotto.Lotto; // import

public class OutputView {

    public void printLottoCount(int count) {
        System.out.println();
        System.out.println(count + "개를 구매했습니다.");
    }

    /**
     * 구매한 로또 번호 목록을 오름차순으로 정렬하여 출력합니다.
     *
     * @param lottos 생성된 Lotto 객체 리스트
     */
    public void printLottos(List<Lotto> lottos) {
        lottos.forEach(lotto -> System.out.println(lotto.getSortedNumbers()));
    }
}