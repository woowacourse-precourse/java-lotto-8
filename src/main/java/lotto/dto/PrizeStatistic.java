package lotto.dto;

import lotto.domain.Prize;

public record PrizeStatistic(
    Prize prize,
    int count
) {

}
