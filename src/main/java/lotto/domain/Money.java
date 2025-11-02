package lotto.domain;

import lotto.util.MoneyValidator;

import static lotto.constant.Constants.LOTTO_PRICE;

public class Money {

    private int amount;
    private final int startMoney;

    public Money(int amount) {
        MoneyValidator.validateMoney(amount);
        this.amount = amount;
        this.startMoney = amount;
    }

    public int getAmount() {
        return amount;
    }

    public boolean canBuyLotto() {
        return amount >= LOTTO_PRICE;
    }

    public int buyLotto(){
        if(!canBuyLotto()){
            throw new IllegalStateException("잔액이 부족합니다.");
        }
        this.amount -= LOTTO_PRICE;
        return this.amount;
    }

    public int getStartMoney(){
        return this.startMoney;
    }
}
