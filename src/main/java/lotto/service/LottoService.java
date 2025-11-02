package lotto.service;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.domain.*;

import java.util.*;
import java.util.stream.Collectors;

public class LottoService {

    private static final int LOTTO_PRICE = 1000;
    private static final int MIN_NUMBER = 1;
    private static final int MAX_NUMBER = 45;
    private static final int LOTTO_SIZE = 6;

    //구입 금액 검증 및 로또 생성
    public List<Lotto> generateLottos(int money) {
        validateMoney(money);

        int count = money / LOTTO_PRICE;
        List<Lotto> lottos = new ArrayList<>();

        for (int i = 0; i < count; i++) {
            List<Integer> numbers = Randoms.pickUniqueNumbersInRange(MIN_NUMBER, MAX_NUMBER, LOTTO_SIZE)
                    .stream()
                    .sorted()
                    .collect(Collectors.toList());
            lottos.add(new Lotto(numbers));
        }
        return lottos;
    }

    //구입 금액 검증

    private void validateMoney(int money) {
        if (money <= 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 0보다 커야 합니다.");
        }
        if (money % LOTTO_PRICE != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 단위여야 합니다.");
        }
    }

    //당첨 결과 매칭
    public Map<Rank, Integer> matchResult(List<Lotto> purchasedLottos, WinningLotto winningLotto) {
        Map<Rank, Integer> result = new EnumMap<>(Rank.class);

        for (Lotto lotto : purchasedLottos) {
            int matchCount = winningLotto.countMatch(lotto);
            boolean hasBonus = winningLotto.hasBonusMatch(lotto);
            Rank rank = Rank.valueOf(matchCount, hasBonus);

            result.put(rank, result.getOrDefault(rank, 0) + 1);
        }
        return result;
    }

    //수익률 계산
    public double calculateProfitRate(Map<Rank, Integer> results, int money) {
        long totalPrize = results.entrySet().stream()
                .mapToLong(e -> (long) e.getKey().getPrize() * e.getValue())
                .sum();

        double rate = ((double) totalPrize / money) * 100;
        return Math.round(rate * 10) / 10.0; // 소수점 한 자리까지 반올림
    }
}
