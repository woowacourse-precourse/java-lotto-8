package lotto.dto;

import lotto.model.Lotto;

import java.util.List;

public record PurchaseResult(int amount, List<Lotto> lottos) {}


