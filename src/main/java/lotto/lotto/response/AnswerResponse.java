package lotto.lotto.response;

import java.util.List;

public record AnswerResponse(List<Integer> winningNumbers, Integer bonusNumber) {
}
