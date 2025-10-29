package lotto.domain;

import static lotto.domain.Money.MIN_LOTTO_PRICE;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.List;
import java.util.stream.IntStream;

public class LottoMachine {

    private static final String LOTTO_TICKET_PURCHASE_MESSAGE = "개를 구매했습니다.";

    private final Money money;
    private final List<Lotto> lottos;

    public LottoMachine(final Money money) {
        this.money = money;
        this.lottos = generateLottos();
    }

    public void printLottoTicket() {
        System.out.println();
        System.out.println(countLottoTicket() + LOTTO_TICKET_PURCHASE_MESSAGE);

        for (final Lotto lotto : lottos) {
            System.out.println(lotto);
        }
    }

    public Integer countLottoTicket() {
        return money.getValue() / MIN_LOTTO_PRICE;
    }

    private List<Lotto> generateLottos() {
        return IntStream.range(0, countLottoTicket())
                .mapToObj(it -> {
                    final List<Integer> randomNumbers = Randoms.pickUniqueNumbersInRange(1, 45, 6).stream()
                            .sorted()
                            .toList();

                    return new Lotto(randomNumbers);
                })
                .toList();
    }

    public Integer getMoney() {
        return money.getValue();
    }

    public List<Lotto> getLottos() {
        return lottos;
    }
}
