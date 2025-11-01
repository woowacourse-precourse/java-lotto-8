package lotto;

public class Print {

    private LottoRepository lottoRepository;

    public Print(LottoRepository lottoRepository) {
        this.lottoRepository = lottoRepository;
    }

    public void printLottoList() {
        for(Lotto lotto : lottoRepository.getLottoList()) {
            System.out.println(lotto.getNumbers());
        }
    }

    public void printLotteryStatistics() {
        System.out.println("당첨 통계");
        System.out.println("---");
        System.out.println("3개 일치 (5,000원) - " + lottoRepository.count(Rank.THREE) + "개");
        System.out.println("4개 일치 (50,000원) - " + lottoRepository.count(Rank.FOUR) + "개");
        System.out.println("5개 일치 (1,500,000원) - " + lottoRepository.count(Rank.FIVE) + "개");
        System.out.println("5개 일치, 보너스 볼 일치 (30,000,000원) - " + lottoRepository.count(Rank.FIVE_BONUS) + "개");
        System.out.println("6개 일치 (2,000,000,000원) - " + lottoRepository.count(Rank.SIX) + "개");
    }

    public void printYield(int purchaseAmount) {
        long income = lottoRepository.totalIncome();
        double yield = purchaseAmount == 0 ? 0.0 : (income * 100.0) / purchaseAmount;
        System.out.printf("총 수익률은 %.1f%% 입니다.%n", yield);
    }
}
