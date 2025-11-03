package lotto.presentation.dto;

import java.util.List;

public record LottoNumbersDTO(List<Integer> winningNumbers, int bonusNumber) {
}
