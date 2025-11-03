package lotto;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.Lotto;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

//LottoMachine 클래스는 사용자의 구입 금액을 받아
//해당 금액만큼 로또를 자동 발행하는 역할을 담당
public class LottoMachine {
    private static final int LOTTO_PRICE = 1000;
    private static final int LOTTO_NUMBER_COUNT = 6;
    private static final int MIN_NUMBER = 1;
    private static final int MAX_NUMBER = 45;  // 로또 1장의 가격

    //사용자의 구입 금액을 입력받아 로또를 발행
    //@param purchaseAmount 사용자가 입력한 구입 금액
    //@return 발행된 Lotto 객체 리스트
    public List<Lotto> generateLottos(int purchaseAmount) {
        int count = calculateCount(purchaseAmount);
        System.out.println(count + "개를 구매했습니다.");

        List<Lotto> lottos = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            List<Integer> numbers = new ArrayList<>(Randoms.pickUniqueNumbersInRange(MIN_NUMBER, MAX_NUMBER, LOTTO_NUMBER_COUNT));
            Collections.sort(numbers);
            lottos.add(new Lotto(numbers));
        }

        return lottos;
    }

    private int calculateCount(int purchaseAmount) {
        return purchaseAmount / LOTTO_PRICE;
    }
}