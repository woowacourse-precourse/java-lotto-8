package lotto.model;

import static lotto.constants.LottoConstant.LOTTO_NUMBER_COUNT;
import static lotto.constants.LottoConstant.MAXIMUM_NUMBER;
import static lotto.constants.LottoConstant.MINIMUM_NUMBER;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.List;
import lotto.validator.LottoValidator;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers;
    }

    public static Lotto ofRandomNumbers() {
        List<Integer> randomNumbers = Randoms.pickUniqueNumbersInRange(
                MINIMUM_NUMBER, MAXIMUM_NUMBER, LOTTO_NUMBER_COUNT);
        Lotto lotto = new Lotto(new ArrayList<>(randomNumbers));
        lotto.sort();
        return lotto;
    }

    public List<Integer> getNumbers() {
        return this.numbers;
    }

    private void validate(List<Integer> numbers) {
        int count = numbers.size();

        LottoValidator.validateLottoCount(count);
        LottoValidator.validateDuplicatedLottoNumber(numbers);
    }

    public void sort() {
        numbers.sort(Integer::compareTo);
    }
}
