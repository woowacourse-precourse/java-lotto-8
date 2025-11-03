package lotto.model;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.ArrayList;
import java.util.List;

public class LottoMachine {
    private final int issueCount;
    private List<Lotto> lotto = new ArrayList<>();
    private Lottos lottos;


    public LottoMachine(Amount amount) {
        this.issueCount = amount.getIssue();
        issueLotto();
        lottos = new Lottos(lotto);
    }

    //로또 생성
    private Lotto creationLotto() {
        List<Integer> numbers = new ArrayList<>(Randoms.pickUniqueNumbersInRange(1, 45, 6));
        return new Lotto(numbers);
    }

    //로또 발행
    public void issueLotto() {
        for (int i = 0; i < issueCount; i++) {
            lotto.add(creationLotto());
        }
    }

    public Lottos getLottos() {
        return lottos;
    }

    public int getIssueCount() {
        return issueCount;
    }
}
