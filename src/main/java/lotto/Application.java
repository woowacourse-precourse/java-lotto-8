package lotto;

public class Application {
    public static void main(String[] args) {

        lotto.controller.LottoGame lottoGame = new lotto.controller.LottoGame();
        lottoGame.start();
    }
}