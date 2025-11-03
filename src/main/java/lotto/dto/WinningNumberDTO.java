package lotto.dto;

import java.util.List;

public record WinningNumberDTO(List<Integer> winning, int bonus) {
}
