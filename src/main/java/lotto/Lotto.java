package lotto;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.*;

import static camp.nextstep.edu.missionutils.Randoms.pickUniqueNumbersInRange;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        hasNoDuplicate(numbers);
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
    private void hasNoDuplicate(List<Integer> numbers) {
        Set<Integer> unique = new HashSet<>();

        for (int number : numbers) {
            if (!unique.add(number)) {
                throw new IllegalArgumentException("[ERROR] 로또 번호에 중복된 숫자가 있습니다.");
            }
        }
    }

    //1등 로또와 보너스 로또 중복 확인
    public static void validateBonusNotInWinning(Lotto winningLotto, int bonusLotto) {
        if (winningLotto.getNumbers().contains(bonusLotto)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }



    //랜덤 6개 생성
    public static List<Lotto> createRandomLottos(int ticketCount) {
        List<Lotto> lottos = new ArrayList<>();

        for (int i = 0; i < ticketCount; i++) {
            List<Integer> lottoNumbers = new ArrayList<>(Randoms.pickUniqueNumbersInRange(1, 45, 6));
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
        LottoRank rank = LottoRank.from(matchCount, lotto.getNumbers().contains(bonusLotto));
        int index = rank.ordinal() - 1;
        return index;
    }

    // TODO: 추가 기능 구현
}
