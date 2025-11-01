package lotto.service;

import lotto.Lotto;
import lotto.Lottos;
import lotto.util.LottoGenerator;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class LottoService {
    private static final int LOTTO_PRICE = 1000;

    public Lottos createLottos(int money) {
        int count = money / LOTTO_PRICE;

        List<Lotto> tickets = IntStream.range(0, count)
                .mapToObj(i -> new Lotto(LottoGenerator.generate()))
                .collect(Collectors.toList());

        return new Lottos(tickets);
    }
}
