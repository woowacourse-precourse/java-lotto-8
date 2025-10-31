package lotto;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static camp.nextstep.edu.missionutils.Randoms.pickUniqueNumbersInRange;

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

    public List<Integer> getNumbers(){
        return numbers;
    }

    //parameter 개수만큼 랜덤 로또 생성
    public static List<Lotto> createRandomLottos(int ticketCount){
        List<Lotto> lottos = new ArrayList<>();

        for(int i = 0; i < ticketCount; i++){
            List<Integer> lottoNumbers = Randoms.pickUniqueNumbersInRange(1, 45, 6);
            Collections.sort(lottoNumbers);
            Lotto lotto = new Lotto(lottoNumbers);
            lottos.add(lotto);
        }
        return lottos;
    }

    //내가 입력한 값을 바탕으로 lotto 생성
    public static Lotto createWinningLotto(List<Integer> lottoNumbers){
        Collections.sort(lottoNumbers);
        Lotto lotto = new Lotto(lottoNumbers);

        return lotto;
    }
    // TODO: 추가 기능 구현
}
