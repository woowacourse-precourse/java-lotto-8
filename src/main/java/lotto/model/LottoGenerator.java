package lotto.model;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.ArrayList;
import java.util.List;

public class LottoGenerator {
    private static final int LOTTO_START_NUMBER = 1;
    private static final int LOTTO_END_NUMBER = 45;
    private static final int LOTTO_NUMBER_AMOUNT = 6;

    public Lottos generateAutoLottos(int lottoAmount){
        List<Lotto> lottoRepository = new ArrayList<>();

        for (int i = 0; i < lottoAmount; i++) {
            List<Integer> numbers = Randoms.pickUniqueNumbersInRange(LOTTO_START_NUMBER, LOTTO_END_NUMBER, LOTTO_NUMBER_AMOUNT);
            Lotto lotto = new Lotto(numbers);
            lottoRepository.add(lotto);
        }

        return new Lottos(lottoRepository);
    }
}
