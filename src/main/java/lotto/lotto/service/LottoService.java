package lotto.lotto.service;

import lotto.lotto.dto.ResultDTO;
import lotto.lotto.model.Lotto;
import lotto.lotto.model.Result;

import java.util.List;

public interface LottoService {
    public List<Integer> generateLotto();
    public List<Lotto> generateLottos(int number);
    public List<Integer> convertToList(String number);
    public ResultDTO calculateResult(Lotto lottos, List<Integer> resultNumbers, int bonusNumber);
    public Result calculateTotalResult(List<Lotto> lottos, List<Integer> resultNumbers, int bonusNumber);
    public Result convertTypeResult(List<ResultDTO> resultDTOS);
}
