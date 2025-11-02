package lotto.generator;

import java.util.List;
import lotto.model.Lotto;

public interface LottoGenerator {
    int LOTTO_NUMBER_START = 1;
    int LOTTO_NUMBER_END = 45;
    int LOTTO_SIZE = 6;

     Lotto generate();
}