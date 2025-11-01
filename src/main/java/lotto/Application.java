package lotto;

public class Application {
    public static void main(String[] args) {
        try {
            LottoGame game = new LottoGame();
            game.start();
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}