package lotto;

public class Print {

    private LottoRepository lottoRepository = new LottoRepository();

    public Print() {
    }

    public void printLottoList() {
        for(Lotto lotto : lottoRepository.getLottoList()) {
            System.out.println(lotto.getNumbers());
        }
    }

    public void printLotteryStatistics() {
        System.out.println("당첨 통계");
        System.out.println("---");
        System.out.println("3개 일치 (5,000원) - " + lottoRepository.getPrizeNumber(3) + "개");
        System.out.println("4개 일치 (50,000원) - " + lottoRepository.getPrizeNumber(4) + "개");
        System.out.println("5개 일치 (1,500,000원) - " + lottoRepository.getPrizeNumber(5) + "개");
        System.out.println("5개 일치, 보너스 볼 일치 (30,000,000원) - " + lottoRepository.getPrizeNumber(7) + "개");
        System.out.println("6개 일치 (2,000,000,000원) - " + lottoRepository.getPrizeNumber(6) + "개");
    }
}
