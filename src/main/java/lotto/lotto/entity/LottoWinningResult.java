package lotto.lotto.entity;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import lotto.common.exception.LottoException;

public class LottoWinningResult {
    private static final Map<LottoWinningResult, LottoResult> results = makeResults();
    private final int correctWinningNumberCount;
    private final boolean isCorrectBonusNumber;

    private LottoWinningResult(int winningNumberCount, boolean isCorrectBonusNumber) {
        this.correctWinningNumberCount = winningNumberCount;
        this.isCorrectBonusNumber = isCorrectBonusNumber;
    }

    private static Map<LottoWinningResult, LottoResult> makeResults() {
        Map<LottoWinningResult, LottoResult> result = new HashMap<>();
        result.put(new LottoWinningResult(3, false), LottoResult.FIFTH);
        result.put(new LottoWinningResult(4, false), LottoResult.FOURTH);
        result.put(new LottoWinningResult(5, false), LottoResult.THIRD);
        result.put(new LottoWinningResult(5, true), LottoResult.SECOND);
        result.put(new LottoWinningResult(6, false), LottoResult.FIRST);
        return result;
    }

    public static LottoWinningResult of(int winningNumberCount, boolean isCorrectBonusNumber) {
        return new LottoWinningResult(winningNumberCount, isCorrectBonusNumber);
    }

    public static LottoResult calcualteLottoResult(LottoWinningResult winningResult) {
        return results.getOrDefault(winningResult, LottoResult.LOSE);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        LottoWinningResult that = (LottoWinningResult) o;
        return correctWinningNumberCount == that.correctWinningNumberCount
                && isCorrectBonusNumber == that.isCorrectBonusNumber;
    }

    @Override
    public int hashCode() {
        return Objects.hash(correctWinningNumberCount, isCorrectBonusNumber);
    }
}
