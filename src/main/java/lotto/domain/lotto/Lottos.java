package lotto.domain.lotto;

import static java.util.function.Function.identity;
import static java.util.stream.Collectors.counting;
import static java.util.stream.Collectors.groupingBy;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import lotto.domain.numberpicker.NumberPicker;
import lotto.domain.winning.WinningRank;

public class Lottos {

    private final List<Lotto> lottos;

    public Lottos(Integer count, NumberPicker numberPicker) {
        lottos = IntStream.range(0, count)
                .mapToObj(i -> numberPicker.pickUniqueNumbersInRange(1, 45, 6))
                .map(Lotto::new)
                .toList();
    }

    public Map<WinningRank, Long> getWinningResult(List<Integer> winningNumbers, Integer bonusNumber) {
        return lottos.stream()
                .map(lotto -> lotto.getWinningRank(winningNumbers, bonusNumber))
                .collect(groupingBy(identity(), counting()));
    }

    public Integer size() {
        return lottos.size();
    }

    @Override
    public String toString() {
        return lottos.stream().map(Lotto::toString)
                .collect(Collectors.joining("\n"));
    }
}
