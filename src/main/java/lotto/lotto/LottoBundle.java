package lotto.lotto;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import lotto.error.ErrorCode;
import lotto.error.LottoException;

public class LottoBundle {

    private final List<Lotto> lottoList;

    public LottoBundle(List<Lotto> lottoList) {
        validate(lottoList);
        this.lottoList = new ArrayList<>(lottoList);
    }

    public Map<LottoRank, Long> countByRank(WinningLotto winningLotto) {
        return lottoList.stream()
                .map(lotto -> lotto.getRank(winningLotto))
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
    }

    public int getLottoCount() {
        return lottoList.size();
    }

    @Override
    public String toString() {
        return lottoList.stream()
                .map(Lotto::toString)
                .collect(Collectors.joining("\n"));
    }

    private void validate(List<Lotto> lottoList) {
        if(lottoList.isEmpty()) {
            throw new LottoException(ErrorCode.NOT_FOUND_LOTTO);
        }
    }

}
