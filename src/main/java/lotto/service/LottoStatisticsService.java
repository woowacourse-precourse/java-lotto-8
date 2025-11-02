package lotto.service;

import lotto.Payment;
import lotto.Rank;

import java.util.Map;

public interface LottoStatisticsService {
    int calculateTotalPrizeMoney(Map<Rank, Integer> statistics);
    double calculateProfitRate(Payment payment, Map<Rank, Integer> statistics);
}