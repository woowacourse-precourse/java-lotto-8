package lotto.lotto.service;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.lotto.model.Lotto;
import lotto.config.constant.LottoConstant;

import java.util.ArrayList;
import java.util.List;

public class ConsoleLottoService implements LottoService {
    @Override
    public List<Integer> generateLotto(){
        return Randoms.pickUniqueNumbersInRange(
                LottoConstant.LOTTO_START_NUMBER,
                LottoConstant.LOTTO_END_NUMBER,
                LottoConstant.LOTTO_TOTAL_NUMBERS
        );
    }

    @Override
    public List<Lotto> generateLottos(int number){
        List<Lotto> lottos = new ArrayList<>();
        for(int i=0;i<number;++i){
            Lotto lotto = new Lotto(generateLotto());
            lottos.add(lotto);
        }
        return lottos;
    }

    @Override
    public List<Integer> convertToList(String number){
        String numbers[] = number.split(",");
        List<Integer> numberLIst = new ArrayList<>();
        for(String num:numbers){
            numberLIst.add(Integer.parseInt(num));
        }
        return numberLIst;
    }
}
