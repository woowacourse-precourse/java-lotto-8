package lotto;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class OutputWriter {

    /**
     * 구매한 로또 개수와 각 로또 번호를 출력.
     * 로또 번호는 오름차순으로 정렬.
     */
    public void printLottos(List<Lotto> lottos) {
        System.out.println("\n" + lottos.size() + "개를 구매했습니다.");

        for (Lotto lotto : lottos) {
            printLottoNumbers(lotto.getNumbers());
        }
    }

    // Lotto 번호를 오름차순으로 정렬
    private void printLottoNumbers(List<Integer> numbers) {
        // numbers 리스트가 final 이므로 복사본 생성
        List<Integer> sortedNumbers = new ArrayList<>(numbers);
        Collections.sort(sortedNumbers); // 오름차순 정렬

        System.out.println(sortedNumbers);
    }

    /**
     * 당첨 통계를 출력합니다.
     * 추후 구현
     */
    // public void printResult(Map<Rank, Integer> result, double profitRate) {
    //     // TODO: 당첨 통계 및 수익률 출력 로직 추가
    // }
}