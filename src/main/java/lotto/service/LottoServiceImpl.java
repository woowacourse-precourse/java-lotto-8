package lotto.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import lotto.model.BonusNumber;
import lotto.model.Lotto;
import lotto.model.Lottos;
import lotto.model.WinningLotto;

public class LottoServiceImpl implements LottoService {

    private Lottos lottos;
    private WinningLotto winningLotto;
    private BonusNumber bonusNumber;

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

    @Override
    public BonusNumber createBonusNumber(int number) {
        validateWinningLottoExists();
        bonusNumber = new BonusNumber(number, winningLotto);
        return bonusNumber;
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

    private void validateWinningLottoExists() {
        if (winningLotto == null) {
            throw new IllegalStateException("[ERROR] 당첨 번호가 먼저 입력되어야 합니다.");
        }
    }
}
