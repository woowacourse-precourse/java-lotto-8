package lotto.domain;

import java.util.List;

public class Lottos {
    private final List<Lotto> values;

    public Lottos(List<Lotto> values) {
        this.values = values;
    }

    public static Lottos from(List<Lotto> values) {
        return new Lottos(values);
    }

    public int getSize() {
        return values.size();
    }

    public List<Lotto> getValues() {
        return values;
    }

}
