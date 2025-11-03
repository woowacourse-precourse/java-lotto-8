package lotto.domain;

import java.util.Map;

public class LottoCalculator {

    private final Map<Rank, Integer> result;

    private final int money;

    public LottoCalculator(Map<Rank, Integer> result, int money) {
        this.result = result;
        this.money = money;
    }

    public String calculate(){
        int sum = getSum(0);
        double revenue = getRevenue(sum);
        return roundRevenue(revenue);
    }

    private int getSum(int sum){
        for(Rank rank : result.keySet()){
            sum += (rank.getPrice() * result.get(rank));
        }
        return sum;
    }

    private double getRevenue(int price){
        return (double) (price) / money * 100;
    }

    private String roundRevenue(double revenue){
        return String.format("%.1f", revenue);
    }


}
