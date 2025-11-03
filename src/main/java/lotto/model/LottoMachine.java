package lotto.model;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.List;

/**
 * 로또 발행 및 당첨 순위를 결정하는 로직을 담당하는 클래스입니다.
 * <p>
 * {@link Randoms}를 사용하여 무작위 로또 번호를 생성하며, 구매한 로또 묶음의 최종 당첨 순위를 계산합니다.
 */
public class LottoMachine {

    /**
     * 주어진 개수만큼의 로또를 생성하여 {@link Lotto} 객체 리스트로 반환합니다.
     * <p>
     * 각 로또는 1부터 45 사이의 중복 없는 6개 번호로 구성됩니다.
     *
     * @param numberOfLottos 발행할 로또의 총 개수.
     * @return 발행된 {@link Lotto} 객체들의 리스트.
     */
    public List<Lotto> generateLotto(int numberOfLottos) {
        List<Lotto> lottos = new ArrayList<>();

        for(int i=0; i<numberOfLottos; i++) {
            List<Integer> lottoNumbers = Randoms.pickUniqueNumbersInRange(1, 45, 6);
            lottos.add(new Lotto(lottoNumbers));
        }

        return lottos;
    }

    /**
     * 구매된 로또 목록의 당첨 순위를 결정하여 {@link LottoRank} 리스트로 반환합니다.
     * <p>
     * 각 구매 로또를 당첨 번호와 비교하여 일치 개수와 보너스 번호 일치 여부를 바탕으로 순위를 결정합니다.
     *
     * @param purchasedLottos 사용자가 구매한 {@link Lotto} 객체들의 리스트.
     * @param winningLotto    당첨 번호를 가진 {@link Lotto} 객체.
     * @param bonusNumber     보너스 번호.
     * @return 각 구매 로또에 해당하는 {@link LottoRank} 객체들의 리스트.
     */
    public List<LottoRank> determineRank(List<Lotto> purchasedLottos, Lotto winningLotto, int bonusNumber) {
        List<LottoRank> ranks = new ArrayList<>();

        for (Lotto lotto : purchasedLottos) {
            int matchCount = lotto.countMatches(winningLotto);

            boolean hasBonus = lotto.contains(bonusNumber);

            LottoRank rank = LottoRank.valueOf(matchCount, hasBonus);

            ranks.add(rank);
        }

        return ranks;
    }
}
