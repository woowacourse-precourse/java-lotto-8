package lotto.service;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.domain.LottoRank;
import lotto.domain.WinningLotto;
import lotto.Lotto;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class LottoService {
    private static final int LOTTO_PRICE = 1000;
    private static final int MIN_NUMBER = 1;
    private static final int MAX_NUMBER = 45;
    private static final int LOTTO_SIZE = 6;
    private static final int DECIMAL_PLACE = 1;

    // --- 로또 구매 및 발행 ---

    public List<Lotto> buyLottos(int count) {
        List<Lotto> lottos = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            lottos.add(generateLotto());
        }
        return lottos;
    }

    private Lotto generateLotto() {
        List<Integer> numbers = Randoms.pickUniqueNumbersInRange(MIN_NUMBER, MAX_NUMBER, LOTTO_SIZE);
        return new Lotto(numbers);
    }

    // --- 입력 검증 및 파싱 (이전과 동일) ---

    public long validateAndParseAmount(String input) {
        long amount = parseLong(input);
        validateAmountUnit(amount);
        return amount;
    }

    private long parseLong(String input) {
        try {
            return Long.parseLong(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 숫자여야 합니다.");
        }
    }

    private void validateAmountUnit(long amount) {
        if (amount <= 0 || amount % LOTTO_PRICE != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 단위의 양수여야 합니다.");
        }
    }

    public List<Integer> parseWinningNumbers(String input) {
        try {
            List<Integer> numbers = Arrays.stream(input.split(","))
                    .map(String::trim)
                    .map(Integer::parseInt)
                    .collect(Collectors.toList());
            new Lotto(numbers);
            return numbers;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 쉼표로 구분된 숫자여야 합니다.");
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(e.getMessage());
        }
    }

    public int parseBonusNumber(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 숫자여야 합니다.");
        }
    }

    // --- 결과 계산 및 통계 (이전과 동일) ---

    public Map<LottoRank, Integer> calculateResult(List<Lotto> purchasedLottos, WinningLotto winningLotto) {
        Map<LottoRank, Integer> result = Arrays.stream(LottoRank.values())
                .filter(rank -> !rank.isMiss())
                .collect(Collectors.toMap(rank -> rank, rank -> 0));

        purchasedLottos.forEach(lotto -> {
            LottoRank rank = winningLotto.match(lotto);
            addRankToResult(result, rank);
        });

        return result;
    }

    private void addRankToResult(Map<LottoRank, Integer> result, LottoRank rank) {
        if (!rank.isMiss()) {
            result.put(rank, result.get(rank) + 1);
        }
    }

    // --- 수익률 계산 (수정된 부분) ---

    public double calculateProfitRate(Map<LottoRank, Integer> result, long purchaseAmount) {
        long totalPrize = calculateTotalPrize(result);

        // **[수정]** double로 명시적 형변환을 통해 정수 나눗셈 방지
        double profitRate = (double) totalPrize / purchaseAmount * 100;

        return roundToDecimalPlace(profitRate, DECIMAL_PLACE);
    }

    private long calculateTotalPrize(Map<LottoRank, Integer> result) {
        return result.entrySet().stream()
                .mapToLong(entry -> entry.getKey().getPrizeMoney() * entry.getValue())
                .sum();
    }

    // 수익률 반올림 로직 (소수점 둘째 자리에서 반올림)
    private double roundToDecimalPlace(double number, int decimalPlace) {
        double factor = Math.pow(10, decimalPlace);
        return Math.round(number * factor) / factor;
    }
}