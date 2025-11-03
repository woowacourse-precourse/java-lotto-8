package lotto;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import lotto.domain.Rank;
import lotto.domain.WinningNumbers;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers;
    }

    private void validate(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }

        for (int number : numbers) {
            if (number < 1 || number > 45) {
                throw new IllegalArgumentException("[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.");
            }
        }

        for (int number : numbers) {
            if (numbers.stream().filter(n -> n == number).count() > 1) {
                throw new IllegalArgumentException("[ERROR] 로또 번호는 중복될 수 없습니다.");
            }
        }
    }

    public List<Integer> getNumbers() {
        return numbers;
    }

    public static List<Lotto> createLottosByInputAmount(long amount) {
        long numberOfLottos = amount / 1000;
        List<Lotto> lottos = new ArrayList<>();

        for (int i = 0; i < numberOfLottos; i++) {
            List<Integer> numbers = new ArrayList<>(Randoms.pickUniqueNumbersInRange(1, 45, 6));
            Collections.sort(numbers);
            lottos.add(new Lotto(numbers));
        }

        return List.copyOf(lottos);
    }

    public static Map<Rank, Long> summarizeResults(WinningNumbers winningNumbers, List<Lotto> playerLottos) {
        Map<Rank, Long> result = new EnumMap<>(Rank.class);
        for (Rank r : Rank.values()) result.put(r, 0L);

        List<Integer> win = winningNumbers.getWinningLotto().getNumbers();
        int bonus = winningNumbers.getBonusNumber();

        for (Lotto lotto : playerLottos) {
            int match = (int) lotto.getNumbers().stream().filter(win::contains).count();
            boolean bonusMatch = lotto.getNumbers().contains(bonus);
            Rank rank = Rank.of(match, bonusMatch);
            result.put(rank, result.get(rank) + 1);
        }
        return result;
    }
}
