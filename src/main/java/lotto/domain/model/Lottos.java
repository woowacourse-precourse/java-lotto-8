package lotto.domain.model;

import java.util.List;
import java.util.Objects;

public final class Lottos {
    private static final String MSG_NULL_LIST = "로또 목록은 null일 수 없습니다.";
    private static final String MSG_EMPTY_LIST = "로또를 최소 1장 이상 구매해야 합니다.";
    private static final String MSG_NULL_ELEMENT = "로또 목록에 null 항목이 포함될 수 없습니다.";

    private final List<Lotto> tickets;

    private Lottos(List<Lotto> tickets) {
        this.tickets = tickets;
    }

    public static Lottos of(List<Lotto> list) {
        requireNonNullList(list);
        requireNoNullElements(list);
        requireNonEmpty(list);
        return new Lottos(List.copyOf(list));
    }

    private static void requireNonNullList(List<Lotto> list) {
        if (list == null) {
            throw new IllegalArgumentException(MSG_NULL_LIST);
        }
    }

    private static void requireNoNullElements(List<Lotto> list) {
        if (list.stream().anyMatch(Objects::isNull)) {
            throw new IllegalArgumentException(MSG_NULL_ELEMENT);
        }
    }

    private static void requireNonEmpty(List<Lotto> list) {
        if (list.isEmpty()) {
            throw new IllegalArgumentException(MSG_EMPTY_LIST);
        }
    }

    public List<Lotto> view() {
        return tickets; // List.copyOf로 이미 불변
    }

    public int count() {
        return tickets.size();
    }

    @Deprecated
    public int size() {
        return count();
    }
}
