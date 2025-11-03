package lotto.Model;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static java.lang.Integer.max;

public class LottoChecker {

    private static final int LOTTO_NUMBER_COUNT = 6; // 로또 번호 개수.

    public void compareBetweenLottoNumbersAndWinningNumbers(
            Lottos lottos,
            WinningNumber winningNumber,
            BonusNumber bonusNumber,
            LottoResult lottoResult
    ){
        Set<Integer> winning = new HashSet<>(winningNumber.getWinningNumbers());
        int bonus = bonusNumber.getBonusNumber();

        for (Lotto lotto : lottos.getLottos()){
            Set<Integer> currentLotto = new HashSet<>(lotto.getNumbers());

            int matchCount = countMatchedNumbers(winning, currentLotto);
            boolean bonusMatch = currentLotto.contains(bonus);

            Rank rank = Rank.from(matchCount, bonusMatch);
            lottoResult.add(rank);
        }
    }

    private int countMatchedNumbers(Set<Integer> winning, Set<Integer> lotto){
        // 원본이 변형될 것을 방지하여 copy본을 만들어 사용.
        Set<Integer> copy = new HashSet<>(winning);

        copy.retainAll(lotto);
        return copy.size();
    }

}
