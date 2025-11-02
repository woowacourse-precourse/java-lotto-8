package lotto.lotto.service;

import lotto.lotto.model.Lotto;

import java.util.List;

public interface LottoService {
    public List<Integer> generateLotto();
    public List<Lotto> generateLottos(int number);
    public List<Integer> convertToList(String number);
}
