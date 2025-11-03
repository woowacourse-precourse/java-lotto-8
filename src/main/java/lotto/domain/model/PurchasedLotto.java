package lotto.domain.model;

import java.util.List;

public record PurchasedLotto(int ticketCount, List<List<Integer>> lottos) {
}
