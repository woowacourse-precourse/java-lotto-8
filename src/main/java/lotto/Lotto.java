package lotto;

import java.util.List;

public class Lotto {
    private final List<Integer> numbers;
    private LottoRepository lottoRepository = new LottoRepository();

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers;
    }

    private void validate(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }
    }

    public List<Integer> getNumbers() {
        return numbers;
    }

    public void checkLotto(Lotto lotto, List<Integer> prizeNumbers, int bonusNumber) {
        int matchCount = 0;
        boolean inBonusNumber = false;
        for(int lottoNumber : lotto.numbers) {
           if(prizeNumbers.contains(lottoNumber)) matchCount++;
           if(bonusNumber == lottoNumber) inBonusNumber = true;
        }
        if(matchCount == 5 && inBonusNumber) matchCount = 7;
        lottoRepository.addPrizeNumberList(matchCount);
    }

    public float calculationOfYield(int purchaseAmount) {
        float income = 0;
        income += lottoRepository.getPrizeNumber(3)*5000;
        income += lottoRepository.getPrizeNumber(4)*50000;
        income += lottoRepository.getPrizeNumber(5)*1500000;
        income += lottoRepository.getPrizeNumber(6)*2000000000;
        income += lottoRepository.getPrizeNumber(7)*30000000;

        return income /purchaseAmount*100;
    }
}
