package lotto.dto;

public record LottoResult (
    int prize,
    int matchedCount,
    boolean matchedWithBonusNumber
) {

}