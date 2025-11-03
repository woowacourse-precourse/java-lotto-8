package lotto.dto;

import java.util.List;

public class StatisticsDTO {
    private final List<RankResultDTO> rankResultDTOList;
    private final double rateOfReturn;

    public StatisticsDTO(List<RankResultDTO> rankResultDTOList, double rateOfReturn) {
        this.rankResultDTOList = rankResultDTOList;
        this.rateOfReturn = rateOfReturn;
    }

    public List<RankResultDTO> getRankResultDTOList() {
        return rankResultDTOList;
    }

    public double getRateOfReturn() {
        return rateOfReturn;
    }
}
