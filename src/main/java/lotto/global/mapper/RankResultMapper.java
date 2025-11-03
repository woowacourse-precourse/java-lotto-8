package lotto.global.mapper;

import lotto.domain.LottoResult;
import lotto.global.dto.RankResultDto;

public class RankResultMapper {

    public static RankResultDto toDto(LottoResult result) {
        return new RankResultDto(result.getResultMap(), result.calculateProfitRate());
    }
}
