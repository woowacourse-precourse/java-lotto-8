package lotto.model.lotto;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.*;

import static lotto.model.lotto.LottoConstant.*;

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
        validateWinningLotto(numbers);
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

    private void validateWinningLotto(List<Integer> numbers) {
        if (numbers.size() != LOTTO_NUMBER_AMOUNT) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 6개여야 합니다.");
        }

        Set<Integer> uniqueNumbers = new HashSet<>(numbers);
        if (uniqueNumbers.size() != numbers.size()) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호에 중복된 숫자가 있습니다.");
        }
    }
}
