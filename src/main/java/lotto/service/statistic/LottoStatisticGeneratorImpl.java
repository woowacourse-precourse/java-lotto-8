package lotto.service.statistic;

import java.util.List;
import java.util.Map;
import lotto.domain.lotto.LottoGrade;
import lotto.domain.lotto.Lottos;
import lotto.domain.lotto.WinningLotto;
import lotto.dto.response.LottoStatisticDto;

public class LottoStatisticGeneratorImpl implements LottoStatisticGenerator {
    @Override
    public LottoStatisticDto createLottoStatistic(Lottos lottos, WinningLotto winningLotto) {
        List<LottoGrade> lottoGrades = lottos.getLottoGrades(winningLotto);

        Map<LottoGrade, Integer> gradeMap = aggregateGrades(lottoGrades);

        return new LottoStatisticDto(gradeMap);
    }

    private static Map<LottoGrade, Integer> aggregateGrades(List<LottoGrade> lottoGrades) {
        Map<LottoGrade, Integer> gradeMap = LottoGrade.getInitalGradeMap();
        for (LottoGrade lottoGrade : lottoGrades) {
            gradeMap.put(lottoGrade, gradeMap.get(lottoGrade) + 1);
        }
        return gradeMap;
    }
}
