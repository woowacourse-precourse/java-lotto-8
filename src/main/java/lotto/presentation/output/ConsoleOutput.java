package lotto.presentation.output;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import lotto.domain.lotto.Lotto;
import lotto.domain.lotto.LottoGrade;
import lotto.domain.lotto.Lottos;
import lotto.dto.response.LottoStatisticDto;
import lotto.dto.response.RateOfReturnDto;

public class ConsoleOutput implements Output {

    @Override
    public void displayRequestMessage(String message) {
        System.out.println(message);
    }

    @Override
    public void showNumberOfLottoCount(long numberOfLottoCount) {
        System.out.println(OutputMessage.NUMBER_OF_LOTTO_VIEW_MESSAGE.format(numberOfLottoCount));
    }

    @Override
    public void showPurchaseLottoNumbers(Lottos lottos) {
        List<Lotto> lottoList = lottos.getLottoList();
        StringBuilder sb = new StringBuilder();
        for (Lotto lotto : lottoList) {
            sb.append(lotto.getNumbers()).append("\n");
        }
        System.out.println(sb);
    }

    @Override
    public void showLottoStatistic(LottoStatisticDto lottoStatisticDto) {
        String statisticsBody = lottoStatisticDto.lottoGradeIntegerMap().entrySet().stream()
            .filter(entry -> entry.getKey() != LottoGrade.MISS_GRADE)
            .sorted(Comparator.comparing(entry -> entry.getKey().getOrder()))
            .map(entry -> entry.getKey().getStatisticMessage(entry.getValue()))
            .collect(Collectors.joining("\n"));

        System.out.println(OutputMessage.LOTTO_STATISTIC_VIEW_MESSAGE.format(statisticsBody));
    }

    @Override
    public void showRateOfReturn(RateOfReturnDto rateOfReturnDto) {
        System.out.println(OutputMessage.RATE_OF_RETURN_VIEW_MESSAGE.format(rateOfReturnDto.finalRate()));
    }
}
