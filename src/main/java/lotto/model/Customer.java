package lotto.model;

import lotto.Lotto;

import java.util.ArrayList;

public class Customer {
    public int payedMoney;
    public ArrayList<Lotto> drawedLotto = new ArrayList<>();

    public Customer(int money) {
        this.payedMoney = money;
    }

    public void buyLotto() {
        int amount = this.payedMoney / 1000;

        for(int i = 0; i < amount; i++) {
            drawedLotto.add(LottoMachine.generateLotto());
        }
    }
}
