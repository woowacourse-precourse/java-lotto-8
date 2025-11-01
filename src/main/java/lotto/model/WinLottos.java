package lotto.model;

import java.util.*;

public class WinLottos {
    private final List<Lotto> lottos;
    private WinLottoNumber winLottoNumber;
    private final int BonusNumber;
    private final Lotto winLotto;
    private Map<LottoRank, Integer> lottoRank = new HashMap<>();

    public WinLottos(WinLottoNumber winLottoNumber, Lottos lottos) {
        this.winLottoNumber = winLottoNumber;
        this.lottos = lottos.getLottos();
        this.winLotto = winLottoNumber.getLotto();
        this.BonusNumber = winLottoNumber.getBonusNumber();
    }

    //당첨 갯수 확인
    private int checkMatchCount(Lotto lotto) {
        //retainAll은 원본을 변경하기 때문에 복사본 생성
        Set<Integer> setLotto = new HashSet<>(lotto.getNumbers());
        setLotto.retainAll(winLotto.getNumbers());
        return setLotto.size();
    }

    private boolean checkMatchBonus(Lotto lotto) {
        return lotto.getNumbers().contains(BonusNumber);
    }

    //열거형 호출 및 결과 반환
    public Map<LottoRank, Integer> getWinResult() {
        for (int i = 0; i < lottos.size(); i++) {
            LottoRank winLotto = LottoRank.valueOf(checkMatchCount(lottos.get(i)), checkMatchBonus(lottos.get(i)));
            lottoRank.put(winLotto, lottoRank.getOrDefault(winLotto, 0) + 1);
        }
        return lottoRank;
    }
}