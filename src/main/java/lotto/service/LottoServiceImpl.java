package lotto.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import lotto.model.Lotto;
import lotto.model.Lottos;
import lotto.model.WinningLotto;

public class LottoServiceImpl implements LottoService {

    private Lottos lottos;
    private WinningLotto winningLotto;

    @Override
    public Lottos generateLottos(int amount) {
        List<Lotto> lottoList = new ArrayList<>();
        for (int i = 0; i < amount; i++) {
            lottoList.add(Lotto.auto());
        }
        lottos = new Lottos(lottoList);
        return lottos;
    }

    @Override
    public WinningLotto winningLottoNumbers(String numbers) {
        List<Integer> winningLottoNumbers = parseNumbers(numbers);
        winningLotto = new WinningLotto(winningLottoNumbers);
        return winningLotto;
    }

    private List<Integer> parseNumbers(String numbers) {
        return Arrays.stream(numbers.split(","))
                .map(String::trim)
                .map(this::parseNumber)
                .toList();
    }

    private int parseNumber(String value) {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException("[ERROR] 숫자를 입력해야 합니다.");
        }
    }

}
