package lotto.view.io;


import lotto.dto.Lottos;

public interface IOHandler {

    int getAmount();
    void renderLottos(Lottos lottos);
    String getMainWinningNumbers();
    int getBonusWinningNumber();
}
