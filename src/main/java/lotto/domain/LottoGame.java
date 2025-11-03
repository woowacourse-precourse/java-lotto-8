package lotto.domain;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LottoGame {

    private List<Integer> winningNumbers;

    private Integer bonusNumber;

    public LottoGame(List<Integer> winningNumbers, Integer bonusNumber){
        this.winningNumbers = winningNumbers;
        this.bonusNumber = bonusNumber;
    }

    public Map<Rank, Integer> getRank(LottoWallet lottoWallet){
        Map<Rank, Integer> rankCounter = new HashMap<>();
        List<Lotto> lottoList = lottoWallet.getMyLottery();
        for(Lotto lotto : lottoList){
            Rank rank = getRank(lotto.getNumbers());
            if(rankCounter.get(rank) == null){
                rankCounter.put(rank, 0);
            }
            int count = rankCounter.get(rank);
            rankCounter.put(rank, count + 1);
        }
        return rankCounter;
    }

    private Rank getRank(List<Integer> myNumber){
        int count = countMatchedNumber(myNumber);
        boolean hasBonus = hasBonusNumber(myNumber);
        return Rank.toRank(count, hasBonus);
    }

    private int countMatchedNumber(List<Integer> myNumber){
        List<Integer> myLottoNumbers = new ArrayList<>(myNumber);
        myLottoNumbers.retainAll(winningNumbers);
        return myLottoNumbers.size();
    }

    private boolean hasBonusNumber(List<Integer> myNumber){
        return myNumber.contains(bonusNumber);
    }

}
