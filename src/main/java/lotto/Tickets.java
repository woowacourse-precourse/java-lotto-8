package lotto;


import java.util.ArrayList;
import java.util.List;


public class Tickets {
    private static final int PRICE = 1000;
    private final List<Lotto> values;


    private Tickets(List<Lotto> values) {
        this.values = values;
    }


    public static Tickets buy(int amount, LottoNumberGenerator generator) {
        int count = amount / PRICE;
        List<Lotto> list = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            list.add(new Lotto(generator.generate()));
        }
        return new Tickets(list);
    }


    public int size() {
        return values.size();
    }

    public List<Lotto> asList() {
        return values;
    }
}
