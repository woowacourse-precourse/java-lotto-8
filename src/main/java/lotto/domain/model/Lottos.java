package lotto.domain.model;

import java.util.List;

public final class Lottos {
    private static final String MSG_NULL_LIST = "로또 목록은 null일 수 없습니다.";
    private static final String MSG_EMPTY_LIST = "로또를 최소 1장 이상 구매해야 합니다.";
    private static final String MSG_NULL_ELEMENT = "로또 목록에 null 항목이 포함될 수 없습니다.";

    private final List<Lotto> tickets; // 불변 리스트 (삽입 순서 유지)

    private Lottos(List<Lotto> tickets) {
        this.tickets = tickets;
    }

    public static Lottos of(List<Lotto> list) {
        requireNonNullList(list);
        requireNonEmpty(list);
        requireNoNullElements(list);
        // 방어적 복사 + 불변화 (입력 순서 보존)
        return new Lottos(List.copyOf(list));
    }

    private static void requireNonNullList(List<Lotto> list) {
        if (list == null) {
            throw new IllegalArgumentException(MSG_NULL_LIST);
        }
    }

    private static void requireNonEmpty(List<Lotto> list) {
        if (list.isEmpty()) {
            throw new IllegalArgumentException(MSG_EMPTY_LIST);
        }
    }

    private static void requireNoNullElements(List<Lotto> list) {
        for (Lotto lotto : list) {
            if (lotto == null) {
                throw new IllegalArgumentException(MSG_NULL_ELEMENT);
            }
        }
    }

    /**
     * 외부 수정 불가한 읽기 전용 뷰 (UnsupportedOperationException)
     */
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
