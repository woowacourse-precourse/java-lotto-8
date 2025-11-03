package lotto;

import java.util.List;

/**
 * 결과를 출력하는 클래스
 */
public class OutputView {

    /**
     * 발행한 로또 개수와 번호를 출력한다.
     *
     * @param lottos 발행된 로또 리스트
     */
    public void printLottos(List<Lotto> lottos) {
        System.out.println();
        System.out.println(lottos.size() + "개를 구매했습니다.");
        for (Lotto lotto : lottos) {
            System.out.println(lotto.getNumbers());
        }
    }
}
