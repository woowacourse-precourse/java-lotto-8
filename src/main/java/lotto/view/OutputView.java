package lotto.view;

import lotto.model.Lotto;
import lotto.model.LottoConfig;

import java.util.List;
import java.util.stream.Collectors;

public class OutputView {

    public static void printLottoInfo(List<Lotto> lottoList) {
        StringBuilder sb = new StringBuilder();
        sb.append(lottoList.size()).append("개를 구매했습니다.\n");
        for (Lotto lotto : lottoList) {
            sb.append("[");
            sb.append(lotto.getNumbers().stream()
                    .map(String::valueOf)
                    .collect(Collectors.joining(", ")));
            sb.append("]\n");
        }
        System.out.println(sb);
    }

    public static void print(int[] rankCount) {
        StringBuilder sb = new StringBuilder();
        sb.append("당첨 통계\n---\n");

        sb.append("3개 일치 (5,000원) - ").append(rankCount[5]).append("개\n");
        sb.append("4개 일치 (50,000원) - ").append(rankCount[4]).append("개\n");
        sb.append("5개 일치 (1,500,000원) - ").append(rankCount[3]).append("개\n");
        sb.append("5개 일치, 보너스 볼 일치 (30,000,000원) - ").append(rankCount[2]).append("개\n");
        sb.append("6개 일치 (2,000,000,000원) - ").append(rankCount[1]).append("개\n");
        System.out.println(sb);
    }

    public static void calculate(int amount, int[] rankCount) {
        double total = 0;
        for (int i = 0; i < rankCount.length; i++) {
            total += rankCount[i] * LottoConfig.DEFAULT.getWinnings()[i];
        }
        double rate = total / amount * 100;
        System.out.println("총 수익률은 " + (Math.round(rate * 10) / 10.0) + "%입니다.");
    }

}
