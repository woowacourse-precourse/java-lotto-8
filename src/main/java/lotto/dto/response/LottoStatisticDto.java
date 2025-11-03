package lotto.dto.response;

import java.util.Map;
import lotto.domain.lotto.LottoGrade;

public record LottoStatisticDto(
    Map<LottoGrade, Integer> lottoGradeIntegerMap
) {
}
