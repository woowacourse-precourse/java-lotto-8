package lotto.io;

import lotto.domain.Lotto;

import java.util.List;

public class Output {
  public void printBuyStatus(Integer count){
    System.out.println("\n"+count+"개를 구매했습니다.");
  }
  public void printLottoPickNum(List<Lotto> list){
    for(Lotto lotto : list){
      System.out.println(lotto.numbersPrint());
    }
    System.out.println();
  }
}
