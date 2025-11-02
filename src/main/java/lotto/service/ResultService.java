package lotto.service;

import lotto.domain.Lottos;
import lotto.domain.Rank;
import lotto.domain.Result;
import lotto.domain.WinningLotto;

import java.util.Map;

public class ResultService {
    private final Rank[] rankKeys = Rank.values();

    public Result createResult(Lottos lottos, WinningLotto winningLotto) {
        Map<Rank, Integer> rankIntegerMap = lottos.calculateResult(winningLotto);
        return new Result(rankIntegerMap);
    }
}
