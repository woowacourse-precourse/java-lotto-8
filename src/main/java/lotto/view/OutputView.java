package lotto.view;

import lotto.domain.Lotto;

import java.util.List;

public class OutputView {

    public void printPurchaseCount(int count) {
        System.out.println(); // 실행 결과 예시에 맞춰 한 줄 띄움
        System.out.println(count + "개를 구매했습니다.");
    }

    public void printLottos(List<Lotto> lottos) {
        for (Lotto lotto : lottos) {
            System.out.println(lotto.toString());
        }
    }

    // TODO: 3단계에서 당첨 통계 출력 메서드 추가
}