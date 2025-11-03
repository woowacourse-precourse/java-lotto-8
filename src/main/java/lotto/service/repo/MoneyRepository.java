package lotto.service.repo;

public interface MoneyRepository<T> {
    void save(T t);

    T getMoney();
}
