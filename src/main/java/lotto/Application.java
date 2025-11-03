package lotto;
import lotto.game.LottoGame;

public class Application {
    public static void main(String[] args) {

        LottoGame game = new LottoGame(); // 2. LottoGame 생성
        game.run(); // 3. 게임 실행
    }
}