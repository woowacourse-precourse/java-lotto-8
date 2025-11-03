package lotto.domain;

import lotto.dto.MatchCount;
import lotto.enums.WinningRecordStandard;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class WinningRecord {
    private final Map<WinningRecordStandard, Integer> records;

    public WinningRecord() {
        this.records = new HashMap<>();
        for (WinningRecordStandard winningRecordStandard : WinningRecordStandard.values()) {
            records.put(winningRecordStandard, 0);
        }
    }

    public void match(WinningNumber winningNumber, LottosManager lottosManager) {
        List<MatchCount> matchResults = lottosManager.check(winningNumber);
        matchResults.stream()
                .map(WinningRecordStandard::of)
                .forEach(record ->
                        records.compute(record, (k, now) -> now + 1)
                );
    }
}
