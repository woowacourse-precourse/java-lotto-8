package lotto;

import java.util.ArrayList;
import java.util.List;

public class LottoStore {
    private static final int LOTTO_PRICE_UNIT = 1000;
    private final LottoGenerator generator = new LottoGenerator();

    // 입력한 금액만큼 로또 발행 -> 반환은 로또 번호 리스트 목록
    public List<List<Integer>> issueLottos(int amount) {
        int count = amount / LOTTO_PRICE_UNIT;
        List<List<Integer>> lottos = new ArrayList<>();

        for (int i = 0; i < count; i++) {
            lottos.add(generator.generate());
        }

        printIssuedLottos(lottos);
        return lottos;
    }

    private void printIssuedLottos(List<List<Integer>> lottos) {
        System.out.println(lottos.size() + "개를 구매했습니다.");
        for (List<Integer> lotto : lottos) {
            System.out.println(lotto);
        }
    }
}
