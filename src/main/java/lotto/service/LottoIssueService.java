package lotto.service;

import lotto.Lotto;
import lotto.Payment;

import java.util.List;

public interface LottoIssueService {
    int calculateLottoCount(Payment payment);
    List<Lotto> issueLottos(Payment payment);
}