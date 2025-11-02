package domain;

import java.util.Iterator;
import java.util.List;

import static domain.DomainError.*;

/**
 * Lotto 일급 컬렉션
 */
public final class Lottos implements Iterable<Lotto> {

    private final List<Lotto> lottos;

    /**
     * 방어적 복사 생성자
     *
     * @param lottos
     */
    public Lottos(List<Lotto> lottos) {
        validate(lottos);
        this.lottos = List.copyOf(lottos);
    }

    private void validate(List<Lotto> lottos) {
        if (lottos == null) {
            throw new IllegalArgumentException(LOTTOS_NULL_ERROR.getMessage());
        }
    }

    public int size() {
        return lottos.size();
    }

    @Override
    public Iterator<Lotto> iterator() {
        return lottos.iterator();
    }
}
