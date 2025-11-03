package lotto;

import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;

public class WinningChecker {

    public WinningChecker() {}

    public Map<String, Integer> getRankCount(List<Lotto> lottos, int bonusNumber, List<Integer> winningNumber){
        Map<String, Integer> result = new HashMap<>();

        for(Lotto lotto : lottos){
            String rank = judgeRank(lotto,  bonusNumber, winningNumber);
            result.put(rank, result.getOrDefault(rank, 0) + 1);
        }

        return result;
    }

    public String judgeRank(Lotto lotto, int bonusNumber, List<Integer> winningNumber){

        List<Integer> temp = new ArrayList<>(lotto.getNumbers());

        temp.retainAll(winningNumber);

        int matchCount = temp.size();

        if(matchCount == 6){
            return "1";
        }
        if(matchCount == 5){
            if(lotto.getNumbers().contains(bonusNumber)){
                return "2";
            }
            return "3";
        }
        if(matchCount == 4){
            return "4";
        }
        if(matchCount == 3){
            return "5";
        }
        return "꽝";
    }
}
