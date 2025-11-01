package lotto.domain.service;

import java.util.ArrayList;
import java.util.List;
import lotto.domain.model.Lotto;
import lotto.domain.model.Lottos;
import lotto.port.random.NumberPickerPort;

public final class LottoGenerator {
    // TODO: messages console 사용 여부 고려하기
    private static final String MSG_COUNT = "구매 장수는 1장 이상이어야 합니다.";

    private final NumberPickerPort picker;

    public LottoGenerator(NumberPickerPort picker) {
        this.picker = picker;
    }

    public Lottos generate(int count) {
        if (count <= 0) {
            throw new IllegalArgumentException(MSG_COUNT);
        }
        List<Lotto> list = new ArrayList<>(count);
        for (int i = 0; i < count; i++) {
            // picker가 반환한 리스트를 그대로 Lotto에 위임
            list.add(new Lotto(picker.pickSix()));
        }
        return Lottos.of(list);
    }
}
