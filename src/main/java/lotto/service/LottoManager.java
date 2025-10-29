package lotto.service;

import lotto.util.LottoNumberGenerator;
import lotto.view.InputView;
import lotto.view.OutputView;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static lotto.service.LottoConfig.*;

public class LottoManager {
    private void validateLottoBuyPrice(int price) {
        if (price < 1) {
            throw new IllegalArgumentException("로또 구입 금액은 1,000원 단위의 자연수여야 합니다.");
        }
        if (price % 1000 != 0) {
            throw new IllegalArgumentException("로또 구입 금액은 1,000원 단위의 자연수여야 합니다.");
        }
    }


    private int calculateLottoAmount(int price) {
        return price / LOTTO_PRICE;
    }

    private List<Lotto> generateLottos(int amount) {
        List<Lotto> lottos = new ArrayList<>();
        for (int i = 0; i < amount; i++) {
            lottos.add(new Lotto(LottoNumberGenerator.generateLottoNumber()));
        }
        return lottos;
    }


}
