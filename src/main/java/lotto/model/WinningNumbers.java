package lotto.model;

import java.util.List;
import lotto.util.Constants;

public class WinningNumbers {
    private final List<Integer> lottos;
    private final int bonus;

    public WinningNumbers(List<Integer> lottos, int bonus) {
        validate(lottos, bonus);
        this.lottos = List.copyOf(lottos);
        this.bonus = bonus;
    }

    public static WinningNumbers of(List<Integer> lottos, int bonus) {
        return new WinningNumbers(lottos, bonus);
    }

    private void validate(List<Integer> lottos, int bonus) {
        if (lottos.size() != Constants.LOTTO_COUNT) {
            throw new IllegalArgumentException("[ERROR] 당첨 번호는 6개여야 합니다.");
        }
        if (lottos.contains(bonus)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }

    public List<Integer> getLottos() {
        return lottos;
    }

    public int getBonus() {
        return bonus;
    }
}