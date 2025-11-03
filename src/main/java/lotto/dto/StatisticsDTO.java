package lotto.dto;

import java.util.List;

public record StatisticsDTO(List<StatisticsRowDTO> rows, double profitRate) {
}
