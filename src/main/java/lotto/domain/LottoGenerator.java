package lotto.domain;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.List;
import java.util.stream.Stream;

public class LottoGenerator {
    private final List<Lotto> lottoNumbers;
    private List<Integer> winningNumbers;

    public LottoGenerator(int count){
        this.lottoNumbers = Stream.generate(() ->
                        new Lotto(Randoms.pickUniqueNumbersInRange(1, 45, 6)
                                .stream().sorted().toList()))
                .limit(count)
                .toList();
    }

    public List<Lotto> getLottoNumbers(){
        return lottoNumbers;
    }
}
