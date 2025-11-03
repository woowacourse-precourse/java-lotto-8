package lotto.service.repo;

import lotto.domain.money.Money;

public class SingleMoneyRepository implements MoneyRepository<Money> {
    private Money money;

    @Override
    public void save(Money money) {
        this.money = money;
    }

    @Override
    public Money getMoney() {
        return money.copy();
    }
}
