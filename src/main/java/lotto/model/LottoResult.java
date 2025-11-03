package lotto.model;

/**
 * 당첨 통계와 수익률을 담는다.
 */
public record LottoResult(
        int first,
        int second,
        int third,
        int fourth,
        int fifth,
        double returnValue
) { }
