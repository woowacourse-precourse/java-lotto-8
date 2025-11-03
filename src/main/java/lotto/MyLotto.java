package lotto;

import java.util.ArrayList;
import java.util.List;

public class MyLotto {
    private final List<Lotto> lottos;
    private final int initCash;
    private List<Integer> corr;
    private int bonus;

    private final int[] winCount = new int[]{0,0,0,0,0};
    private final int[] winCash = new int[]{5_000,50_000,1_500_000, 30_000_000, 2_000_000_000};
    private final String[] message = new String[]{
            "3개 일치 (5,000원) - ",
            "4개 일치 (50,000원) - ",
            "5개 일치 (1,500,000원) - ",
            "5개 일치, 보너스 볼 일치 (30,000,000원) - ",
            "6개 일치 (2,000,000,000원) - "
    };

    public MyLotto(int cash) {
        this.initCash = cash;
        lottos = new ArrayList<>();
    }

    public void addLotto(Lotto lotto) {
        lottos.add(lotto);
    }

    public void setCorrection(List<Integer> corr, int bonus){
        this.corr = corr;
        this.bonus = bonus;
    }

    public void checkResult(){
        for(Lotto lotto : lottos){
            checkWin(lotto);
        }

        long total = 0;
        for(int i=0; i<winCount.length; i++){
            total += ((long) winCount[i] * winCash[i]);
        }

        for(int i=0; i<winCount.length; i++){
            System.out.println(message[i] + winCount[i] +"개");
        }

        double result = ((double) total / initCash) * 100;
        System.out.printf("총 수익률은 %.1f%%입니다.%n", result);
    }

    public void checkWin(Lotto lotto){
        int count = 0;
        for(Integer l : lotto.getNumbers()){
            if(corr.contains(l)) count++;
        }
        if(count==6) winCount[4]++;
        else if(count==5){
            if(lotto.getNumbers().contains(bonus)) winCount[3]++;
            else winCount[2]++;
        }
        else if(count==4) winCount[1]++;
        else if(count==3) winCount[0]++;
    }
}
