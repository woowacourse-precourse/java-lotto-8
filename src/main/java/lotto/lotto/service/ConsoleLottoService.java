package lotto.lotto.service;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.lotto.dto.ResultDTO;
import lotto.lotto.model.Lotto;
import lotto.config.constant.LottoConstant;
import lotto.lotto.model.Result;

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

    @Override
    public ResultDTO calculateResult(Lotto lottos, List<Integer> resultNumbers, int bonusNumber){
        int count=0;
        boolean isBonus=false;
        for(int number :lottos.getNumbers()){
            if(resultNumbers.contains(number)){
                ++count;
            }
            if(number==bonusNumber) isBonus=true;
        }
        return new ResultDTO(count,isBonus);
    }

    @Override
    public Result calculateTotalResult(List<Lotto> lottos, List<Integer> resultNumbers, int bonusNumber){
        List<ResultDTO> resultDTOs = new ArrayList<>();
        for(Lotto lotto:lottos){
            resultDTOs.add(calculateResult(lotto,resultNumbers,bonusNumber));
        }
        return convertTypeResult(resultDTOs);
    }

    @Override
    public Result convertTypeResult(List<ResultDTO> resultDTOS){
        Result result = new Result(0,0,0,0,0);
        for(ResultDTO resultDTO:resultDTOS){
            if(resultDTO.sameCount==3) result.addFifth();
            else if(resultDTO.sameCount==4) result.addFourth();
            else if(resultDTO.sameCount==5 && !resultDTO.isBonus) result.addThird();
            else if(resultDTO.sameCount==5 && resultDTO.isBonus) result.addSecond();
            else if(resultDTO.sameCount==6) result.addFirst();
        }
        return result;
    }
}
