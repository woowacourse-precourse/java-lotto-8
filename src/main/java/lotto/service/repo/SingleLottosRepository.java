package lotto.service.repo;

import lotto.domain.lotto.Lottos;
import lotto.domain.lotto.WinningLotto;

public class SingleLottosRepository implements LottoRepository<Lottos, WinningLotto> {
    private Lottos lottos;
    private WinningLotto wiiningLotto;

    @Override
    public void saveLottos(Lottos lottos) {
        this.lottos = Lottos.from(lottos.getLottoList());
    }

    @Override
    public void saveWinningLottos(WinningLotto lotto) {
        this.wiiningLotto = lotto;
    }

    @Override
    public Lottos getLottos() {
        return Lottos.from(lottos.getLottoList());
    }

    @Override
    public WinningLotto getWinningLotto() {
        return wiiningLotto;
    }
}
