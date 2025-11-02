package lotto;

import lotto.service.LottoManager;

public class Application {
    public static void main(String[] args) {
        LottoManager lottoManager = new LottoManager();
        lottoManager.runLottoManager();
    }
}
