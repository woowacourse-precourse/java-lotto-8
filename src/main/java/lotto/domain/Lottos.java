package lotto.domain;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static lotto.exception.ErrorMassage.NULL_POINTER_EXCEPTION_MASSAGE;

public class Lottos {
    private final List<Lotto> lottos;

    public Lottos(List<Lotto> lottos){
        validate(lottos);
        this.lottos = lottos;
    }

    private void validate(List<Lotto> lottos){
        if(lottos == null){
            throw new NullPointerException(NULL_POINTER_EXCEPTION_MASSAGE.getMessage());
        }
    }

    public int getLottosCount(){
        return lottos.size();
    }

    public String getLottosPrintFormat() {
        StringBuilder sb = new StringBuilder();
        for(Lotto lotto:lottos){
            String lottoFormat = lotto.getNumbersPrintFormat();
            sb.append(lottoFormat);
            sb.append("\n");
        }
        return sb.toString();
    }

    /*
    getter 미사용
    일급컬렉션의 핵심 : 리스트에 대한 행위를 해당 객체가 책임지는 것
    -> 일급 컬렉션 내부에서 당첨 개수를 계산하는 메서드를 활용
     */
    public Map<Rank, Integer> calculateResult(WinningLotto winningLotto){
        Map<Rank, Integer> result = new EnumMap<>(Rank.class);

        for(Lotto lotto:lottos){
            Rank rank = lotto.calculateRank(winningLotto);
            Integer rankCount = result.getOrDefault(rank, 0);
            result.put(rank, rankCount+1);
        }
        return result;
    }
}
