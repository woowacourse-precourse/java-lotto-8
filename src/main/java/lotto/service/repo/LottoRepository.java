package lotto.service.repo;

public interface LottoRepository<T, H> {
    void saveLottos(T t);

    void saveWinningLottos(H h);

    T getLottos();

    H getWinningLotto();
}
