package lotto.domain;

import java.util.List;

public record Customer(int money, List<Lotto> lottoList) {
}
