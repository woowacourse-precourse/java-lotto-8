package lotto.service;

import lotto.domain.Lotto;
import lotto.domain.Lottos;
import lotto.domain.Money;
import lotto.domain.Result;
import lotto.domain.WinningNumbers;
import lotto.domain.generator.RandomLottoGenerator;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class LottoService {

    public Lottos purchase(Money money) {
        List<Lotto> tickets = IntStream.range(0, money.getTicketCount())
                .mapToObj(i -> RandomLottoGenerator.generate())
                .collect(Collectors.toList());
        return new Lottos(tickets);
    }

    public Result evaluate(Lottos lottos, WinningNumbers winning) {
        return lottos.evaluate(winning);
    }
}