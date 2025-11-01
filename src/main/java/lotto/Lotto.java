package lotto;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static camp.nextstep.edu.missionutils.Randoms.pickUniqueNumbersInRange;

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
    }

    public List<Integer> getNumbers() {
        return numbers;
    }

    //랜덤 6개 생성
    public static List<Lotto> createRandomLottos(int ticketCount) {
        List<Lotto> lottos = new ArrayList<>();

        for (int i = 0; i < ticketCount; i++) {
            List<Integer> lottoNumbers = Randoms.pickUniqueNumbersInRange(1, 45, 6);
            Collections.sort(lottoNumbers);
            Lotto lotto = new Lotto(lottoNumbers);
            lottos.add(lotto);
        }
        return lottos;
    }

    public static List<Integer> calculateWinningStatistics(List<Lotto> lottos, Lotto winningLotto, Integer bonusLotto) {
        //winningStatistics index 0번부터 5,4,3,2,1등 티켓 개수
        List<Integer> winningStatistics = new ArrayList<>(Arrays.asList(0, 0, 0, 0, 0));
        List<Integer> winningNumbers = winningLotto.getNumbers();

        for (Lotto lotto : lottos) {
            int matchCount = 0;
            for (int number : lotto.getNumbers()) {
                if (winningNumbers.contains(number)) {
                    matchCount++;
                }
            }

            int rank = getRank(matchCount, lotto, bonusLotto);
            if (rank == -1) continue;
            winningStatistics.set(rank, winningStatistics.get(rank) + 1);
        }

        return winningStatistics;
    }

    //index 반환
    private static int getRank(int matchCount, Lotto lotto, int bonusLotto) {
        if (matchCount == 6) {
            return 4; // 1등
        }

        if (matchCount == 5 && lotto.getNumbers().contains(bonusLotto)) {
            return 3; // 2등
        }

        if (matchCount == 5) {
            return 2; // 3등
        }

        if (matchCount == 4) {
            return 1; // 4등
        }

        if (matchCount == 3) {
            return 0; // 5등
        }

        return -1;
    }

    // TODO: 추가 기능 구현
}
