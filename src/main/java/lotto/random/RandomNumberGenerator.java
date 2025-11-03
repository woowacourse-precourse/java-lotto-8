package lotto.random;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.domain.LottoNumber;
import lotto.domain.WinningNumbers;

import java.util.List;

public final class RandomNumberGenerator implements NumberGenerator {
    @Override
    public List<Integer> generateSixUnique() {
        return Randoms.pickUniqueNumbersInRange(LottoNumber.MIN_VALUE, LottoNumber.MAX_VALUE, WinningNumbers.REQUIRED_SIZE).stream()
                .sorted()
                .toList();
    }
}


