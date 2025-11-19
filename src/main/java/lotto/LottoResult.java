package lotto;

import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/**
 * LottoResult 클래스는 로또 게임의 결과를 계산하고 저장하는 역할을 담당한다.
 * 각 로또의 당첨 결과를 계산하여 등수별 당첨 개수를 관리하며,
 * 총 수익률을 계산하는 기능도 제공한다.
 */
public class LottoResult {

    /** 등수별 당첨 개수를 저장하는 Map (EnumMap 사용으로 성능 최적화) */
    private final Map<Rank, Integer> results = new EnumMap<>(Rank.class);

    /**
     * LottoResult 생성자.
     * - Rank의 모든 등수를 0으로 초기화한 후,
     *   구매한 로또 목록을 순회하며 결과를 계산한다.
     *
     * @param lottos 구매한 로또 목록
     * @param winningNumbers 당첨 번호 6개
     * @param bonusNumber 보너스 번호 1개
     */
    public LottoResult(List<Lotto> lottos, List<Integer> winningNumbers, int bonusNumber) {
        for (Rank rank : Rank.values()) {
            results.put(rank, 0); // 초기값 0 설정
        }
        calculateResults(lottos, winningNumbers, bonusNumber);
    }

    /**
     * 각 로또의 일치 개수를 계산하고 등수별 결과를 누적한다.
     *
     * @param lottos 구매한 로또 목록
     * @param winningNumbers 당첨 번호 6개
     * @param bonusNumber 보너스 번호 1개
     */
    private void calculateResults(List<Lotto> lottos, List<Integer> winningNumbers, int bonusNumber) {
        for (Lotto lotto : lottos) {
            int matchCount = countMatches(lotto, winningNumbers);
            boolean bonusMatch = lotto.getNumbers().contains(bonusNumber);
            Rank rank = Rank.valueOf(matchCount, bonusMatch);
            results.put(rank, results.get(rank) + 1);
        }
    }

    /**
     * 특정 로또의 번호 중 당첨 번호와 일치하는 개수를 계산한다.
     *
     * @param lotto 단일 로또 객체
     * @param winningNumbers 당첨 번호 목록
     * @return 일치한 번호 개수
     */
    private int countMatches(Lotto lotto, List<Integer> winningNumbers) {
        return (int) lotto.getNumbers().stream()
                .filter(winningNumbers::contains)
                .count();
    }

    /**
     * 당첨 결과(Map)를 외부에서 읽을 수 있도록 제공한다.
     * 수정은 불가능하도록 unmodifiableMap으로 반환한다.
     *
     * @return 읽기 전용 Map 형태의 등수별 당첨 결과
     */
    public Map<Rank, Integer> getResults() {
        return Collections.unmodifiableMap(results);
    }

    /**
     * 총 수익률을 계산한다.
     * (총 당첨금 ÷ 구입 금액) × 100의 형태로 계산되며,
     * 소수점 첫째 자리까지 반올림한다.
     *
     * @param totalPurchaseAmount 사용자가 구입한 총 금액
     * @return 수익률 (소수점 한 자리까지 반올림된 값)
     */
    public double calculateProfitRate(int totalPurchaseAmount) {
        long totalPrize = results.entrySet().stream()
                .mapToLong(entry -> (long) entry.getKey().getPrize() * entry.getValue())
                .sum();
        return Math.round(((double) totalPrize / totalPurchaseAmount) * 1000) / 10.0;
    }
}