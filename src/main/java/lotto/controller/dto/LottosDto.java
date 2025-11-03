package lotto.controller.dto;

import java.util.List;
import lotto.domain.Lotto;
import lotto.domain.Lottos;

public record LottosDto(int count, List<List<Integer>> lottos) {

    public static LottosDto from(Lottos lottos) {
        List<List<Integer>> lottoNumberList = lottos.getLottos().stream()
                .map(Lotto::getNumbers)
                .toList();

        return new LottosDto(lottoNumberList.size(), lottoNumberList);
    }
}
