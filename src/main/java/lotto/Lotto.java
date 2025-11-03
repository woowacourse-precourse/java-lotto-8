package lotto;

import java.util.List;
import camp.nextstep.edu.missionutils.Randoms;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers;
    }

    private void validate(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }
    }

    public List<List<Integer>> getLottoNums(Integer n){

        List<List<Integer>> lottoNums=new java.util.ArrayList<>();

        for(int i=0;i<n;i++){
            List<Integer> nums= Randoms.pickUniqueNumbersInRange(1,45,6);
            lottoNums.add(i,nums);
        }

        return lottoNums;
    }


}
