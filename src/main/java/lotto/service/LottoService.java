package lotto.service;

import lotto.domain.Lotto;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class LottoService {
  private final Map<String, Integer> prizeCount = new LinkedHashMap<>();
  private final List<Lotto> purchasedLottos = new ArrayList<>();
  private List<Integer> choiceNumbers = new ArrayList<>();

  private static final Map<String, Integer> PRIZES = Map.of(
          "1등", 2_000_000_000,
          "2등", 30_000_000,
          "3등", 1_500_000,
          "4등", 50_000,
          "5등", 5_000
  );

  public List<Lotto> pickNumbers(Integer count){
    for(int i=0; i<count; i++){
      Lotto lotto = Lotto.generate();
      purchasedLottos.add(lotto);
    }
    return purchasedLottos;
  }

  public void setChoiceNumbers(List<Integer> choiceNumbers){
    this.choiceNumbers = choiceNumbers;
    initPrizeCount();
    calculate();
  }
  private void initPrizeCount(){
    prizeCount.clear();
    for (String rank : PRIZES.keySet()) {
      prizeCount.put(rank, 0);
    }
  }

  public void calculate() {
    for (Lotto lotto : purchasedLottos) {
      long match = lotto.numbersPrint().stream().filter(choiceNumbers::contains).count();
      if (match == 6) prizeCount.merge("1등", 1, Integer::sum);
      else if (match == 5 && lotto.numbersPrint().contains(choiceNumbers))
        prizeCount.merge("2등", 1, Integer::sum);
      else if (match == 5) prizeCount.merge("3등", 1, Integer::sum);
      else if (match == 4) prizeCount.merge("4등", 1, Integer::sum);
      else if (match == 3) prizeCount.merge("5등", 1, Integer::sum);
    }
  }

  public void printResult(int money) {
    System.out.println("\n당첨 통계");
    System.out.println("---");
    System.out.printf("3개 일치 (5,000원) - %d개%n", prizeCount.get("5등"));
    System.out.printf("4개 일치 (50,000원) - %d개%n", prizeCount.get("4등"));
    System.out.printf("5개 일치 (1,500,000원) - %d개%n", prizeCount.get("3등"));
    System.out.printf("5개 일치, 보너스 볼 일치 (30,000,000원) - %d개%n", prizeCount.get("2등"));
    System.out.printf("6개 일치 (2,000,000,000원) - %d개%n", prizeCount.get("1등"));

    long totalPrize = prizeCount.entrySet().stream()
            .mapToLong(e -> PRIZES.get(e.getKey()) * e.getValue()).sum();

    double profit = (double) totalPrize / money * 100;
    System.out.printf("총 수익률은 %.1f%%입니다.%n", profit);
  }
}
