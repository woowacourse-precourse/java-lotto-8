package lotto.model;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static lotto.model.LottoConstant.*;

public class LottoGenerator {

    public Lottos generateAutoLottos(int lottoAmount) {
        List<Lotto> lottoRepository = new ArrayList<>();

        for (int i = 0; i < lottoAmount; i++) {
            List<Integer> numbers = Randoms.pickUniqueNumbersInRange(LOTTO_START_NUMBER, LOTTO_END_NUMBER, LOTTO_NUMBER_AMOUNT);
            Lotto lotto = new Lotto(numbers);
            lottoRepository.add(lotto);
        }

        return new Lottos(lottoRepository);
    }

    public Lotto generateWinningLotto(String input) {
        List<Integer> numbers = parseToNumbers(input);
        return new Lotto(numbers);
    }

    private List<Integer> parseToNumbers(String winningNumbers) {
        List<String> rawNumbers = splitNumber(winningNumbers);

        List<Integer> numbers = new ArrayList<>();
        try {
            for (String s : rawNumbers) {
                numbers.add(Integer.parseInt(s.trim()));
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 숫자만 입력 가능합니다.");
        }

        return numbers;
    }

    private List<String> splitNumber(String winningNumbers) {
        return Arrays.stream(winningNumbers.split(LOTTO_DELIMITER))
                .map(String::trim)
                .toList();
    }
}
