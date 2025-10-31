package lotto.model;

import java.util.*;

import camp.nextstep.edu.missionutils.Randoms;

public class LottoMachine {
    private final int issueCount;

    public LottoMachine(Amount amount) {
        this.issueCount = amount.getIssue();
    }

    //로또 생성
    private Lotto creationLotto() {
        return new Lotto(Randoms.pickUniqueNumbersInRange(1, 45, 6));
    }

    //로또 발행
    public List<Lotto> issueLotto() {
        List<Lotto> lottos = new ArrayList<>();
        for (int i = 0; i < issueCount; i++) {
            lottos.add(creationLotto());
        }
        return lottos;
    }

    //발행된 로또들
    public Lottos getLottos() {
        return new Lottos(issueLotto());
    }
}
