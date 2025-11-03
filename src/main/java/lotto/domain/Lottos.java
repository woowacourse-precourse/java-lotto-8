package lotto.domain;

import java.util.*;

public class Lottos {

    private final List<Lotto> lottos;

    public Lottos(List<Lotto> lottos) {
        this.lottos = lottos;
    }

    /**
     * 모든 로또에 대해 당첨 통계를 계산하여 Statistics 객체로 반환
     */
    public Statistics calculateStatistics(WinningLotto winningLotto) {
        Map<Rank, Integer> results = new EnumMap<>(Rank.class);
        Arrays.stream(Rank.values()).forEach(rank -> results.put(rank, 0));

        for (Lotto lotto : lottos) {
            Rank rank = lotto.compare(winningLotto);
            results.put(rank, results.get(rank) + 1);
        }

        results.remove(Rank.MISS);

        return new Statistics(results);
    }

    /**
     * OutputView가 발행된 로또 목록을 출력할 때 사용
     */
    public List<Lotto> getLottos() {
        return Collections.unmodifiableList(lottos);
    }
}