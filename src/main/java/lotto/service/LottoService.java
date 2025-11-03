package lotto.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.Map;
import lotto.domain.Lotto;
import lotto.domain.LottoConfig;
import lotto.domain.Rule;

public class LottoService {
    public List<Lotto> buyLottos(int money) {
        int count = money / LottoConfig.PRICE;

        List<Lotto> lottos = new ArrayList<>();

        for (int i = 0; i < count; i++) {
            Lotto lotto = new Lotto(generateLottoNumbers());
            lottos.add(lotto);
        }
        return lottos;
    }

    public int validateAndParseMoney(String moneyInput) {
        int money;
        try {
            money = Integer.parseInt(moneyInput);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 숫자여야 합니다.");
        }
        if (money < LottoConfig.PRICE) {
            throw new IllegalArgumentException("[ERROR] 최소 구입 금액은 " + LottoConfig.PRICE + "원입니다.");
        }
        if (money % LottoConfig.PRICE != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 " + LottoConfig.PRICE + "원 단위여야 합니다.");
        }
        return money;
    }

    public Lotto createWinnerNumbers(String winnerNumbersInput) {
        List<Integer> winnerNumbers = parseWinnerNumbers(winnerNumbersInput);
        return new Lotto(winnerNumbers);
    }

    public int createBonusNumber(String bonusNumberInput) {
        int bonusNumber = validateBonusNumber(bonusNumberInput);
        if (bonusNumber < LottoConfig.MIN_NUMBER || bonusNumber > LottoConfig.MAX_NUMBER) {
            throw new IllegalArgumentException(
                    "[ERROR] 보너스 번호 범위 " + LottoConfig.MIN_NUMBER + " ~ " + LottoConfig.MAX_NUMBER + "를 벗어났습니다."
            );
        }
        return bonusNumber;
    }

    public void validateBonusNumberDuplication(Lotto winnerNumbers, int bonusNumber) {
        if (winnerNumbers.getNumbers().contains(bonusNumber)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }

    public Map<Rule, Integer> calculateResult(List<Lotto> lottos, Lotto winnerNumbers, int bonusNumber) {
        Map<Rule, Integer> result = createEmptyResult();

        for (Lotto lotto : lottos) {
            int matchCount = lotto.countMatchingNumbers(winnerNumbers);
            boolean hasBonus = lotto.contains(bonusNumber);

            Rule rule = Rule.valueOf(matchCount, hasBonus);
            if (rule != Rule.MISS) {
                result.put(rule, result.get(rule) + 1);
            }
        }
        return result;
    }

    public double calculateProfitRate(Map<Rule, Integer> result, int money) {
        long totalPrize = 0;
        for (Map.Entry<Rule, Integer> entry : result.entrySet()) {
            totalPrize += entry.getKey().getPrizeMoney() * entry.getValue();
        }

        return (double) totalPrize / money * 100.0;
    }

    private List<Integer> generateLottoNumbers() {
        return Randoms.pickUniqueNumbersInRange(LottoConfig.MIN_NUMBER, LottoConfig.MAX_NUMBER, LottoConfig.SIZE);
    }

    private List<Integer> parseWinnerNumbers(String winnerNumbersInput) {
        try {
            return Arrays.stream(winnerNumbersInput.split(","))
                    .map(String::trim)
                    .map(Integer::parseInt)
                    .toList();
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 숫자만 입력해야 합니다.");
        }
    }

    private int validateBonusNumber(String bonusNumberInput) {
        try {
            return Integer.parseInt(bonusNumberInput);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 숫자만 입력해야 합니다.");
        }
    }

    private Map<Rule, Integer> createEmptyResult() {
        Map<Rule, Integer> result = new HashMap<>();
        for (Rule rule : Rule.values()) {
            if (rule != Rule.MISS) {
                result.put(rule, 0);
            }
        }
        return result;
    }
}