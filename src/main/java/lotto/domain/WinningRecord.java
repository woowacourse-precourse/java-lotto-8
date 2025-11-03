package lotto.domain;

import lotto.dto.MatchCount;
import lotto.enums.WinningRecordStandard;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class WinningRecord {
    private final Map<WinningRecordStandard, Integer> records;
    private final long purchaseAmount;

    public WinningRecord(long purchaseAmount) {
        this.purchaseAmount = purchaseAmount;
        this.records = new HashMap<>();
        for (WinningRecordStandard winningRecordStandard : WinningRecordStandard.values()) {
            records.put(winningRecordStandard, 0);
        }
    }

    public void match(WinningNumber winningNumber, LottosManager lottosManager) {
        List<MatchCount> matchResults = lottosManager.check(winningNumber);
        matchResults.stream()
                .map(WinningRecordStandard::of)
                .forEach(record -> records.merge(record, 1, Integer::sum));
    }

    public Integer getCount(WinningRecordStandard standard) {
        return records.get(standard);
    }

    public float calculateProfit() {
        long rewardSum = records.entrySet().stream()
                .mapToLong(entry -> entry.getKey().getPrize() * entry.getValue())
                .sum();
        System.out.println("rewardSum = " + rewardSum);
        System.out.println("purchaseAmount = " + purchaseAmount);
        if (purchaseAmount == 0) {
            return 0f;
        }
        return rewardSum / (float) purchaseAmount;
    }
}
