package lotto.infra;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.domain.model.Lotto;
import lotto.domain.model.support.TicketSupplier;

import java.util.List;

public class RandomTicketSupplier implements TicketSupplier {
    @Override
    public Lotto issue() {
        List<Integer> numbers = Randoms.pickUniqueNumbersInRange(1, 45, 6);
        return new Lotto(numbers);
    }
}
