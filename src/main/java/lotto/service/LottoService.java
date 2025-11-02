package lotto.service;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.Lotto;
import lotto.LottoRank;

import java.util.*;

public class LottoService {

    public void validateCost(int cost){
        if(cost%1000 != 0){
            throw new IllegalArgumentException("[ERROR] 1,000원 단위로 입력해주세요.");
        }
    }

    public List<Lotto> generateLottos(int cost){
        int count = cost/1000;
        List<Lotto> lottos = new ArrayList<>();
        for(int i=0; i<count; i++){
            List<Integer> numbers = Randoms.pickUniqueNumbersInRange(1, 45, 6);
            validateNumber(numbers);
            lottos.add(new Lotto(numbers));
        }
        return lottos;
    }

    public void validateNumbers(List<Integer> numbers){
        for(Integer number : numbers){
            if(number < 1 || number > 45){
                throw new IllegalArgumentException("[ERROR] 로또 번호가 유효한 범위가 아닙니다.");
            }
        }
    }

    public void validateNumber(int number) {
        if (number < 1 || number > 45) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호가 유효한 범위가 아닙니다.");
        }
    }

    public void validateWinningNumbers(List<Integer> winningNumbers){
        Set<Integer> numbers = new HashSet<>(winningNumbers);

        validateNumbers(winningNumbers);
        if(numbers.size() != winningNumbers.size()){
            throw new IllegalArgumentException("[ERROR] 당첨 번호가 중복되지 않아야합니다.");
        }

    }
    public void validateBonusNumber(List<Integer> numbers, int number){

        validateNumber(number);
        if(numbers.contains(number)){
            throw new IllegalArgumentException("[ERROR] 보너스 번호가 당첨 번호에 중복되지 않아야합니다.");
        }
    }



    public Map<LottoRank, Integer> calculatorLotto(List<Lotto> lottos, List<Integer> winningNumber, int bonusNumber){
        Map<LottoRank, Integer> resultCount = new HashMap<>();

        for(Lotto lotto : lottos) {
            int matchLotto = lotto.countMatchingNumbers(winningNumber);

            boolean matchBonusNumber = lotto.matchBonusNumber(bonusNumber);

            LottoRank rank = LottoRank.findByRank(matchLotto, matchBonusNumber);
            resultCount.put(rank, resultCount.getOrDefault(rank, 0) + 1);
        }
        return resultCount;
    }

    public double calculateRate(Map<LottoRank, Integer> resultCount, int totalLottoCount){
        int totalReward = 0;
        for (LottoRank rank : resultCount.keySet()) {
            totalReward += rank.getReward() * resultCount.get(rank);
        }
        int totalCost = totalLottoCount*1000;
        double rate = ((double) totalReward / totalCost) * 100;

        return rate;
    }
}
