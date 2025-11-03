package lotto.port.input;

import java.util.List;
import lotto.domain.model.Money;

public interface InputPort {
    Money readMoney();

    List<Integer> readWinningSix();

    int readBonus(List<Integer> winningSix);
}
