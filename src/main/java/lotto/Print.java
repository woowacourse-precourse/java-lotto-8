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
}
