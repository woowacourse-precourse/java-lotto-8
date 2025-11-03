package lotto.view.io;


import camp.nextstep.edu.missionutils.Console;
import java.util.List;
import lotto.domain.Lotto;
import lotto.dto.Lottos;
import lotto.exception.ErrorMessage;
import lotto.view.Message;

public class IOConsoleHandler implements IOHandler {

    @Override
    public int getAmount() {
        System.out.println(Message.REQUEST_AMOUNT_MESSAGE.getDisplayText());
        return readInteger();
    }

    @Override
    public void renderLottos(Lottos lottos) {
        renderLottoCount(lottos.value());
        renderLottoNumbers(lottos.value());
    }

    @Override
    public String getMainWinningNumbers() {
        System.out.println(Message.REQUEST_MAIN_WINNING_NUMBERS_MESSAGE.getDisplayText());
        return Console.readLine();
    }

    @Override
    public int getBonusWinningNumber() {
        System.out.println(Message.REQUEST_BONUS_WINNING_NUMBERS_MESSAGE.getDisplayText());
        return readInteger();
    }

    private void renderLottoCount(List<Lotto> lottos){
        System.out.println(lottos.size() + Message.RENDER_LOTTO_COUNT.getDisplayText());
    }

    private void renderLottoNumbers(List<Lotto> lottos){
        lottos.stream()
            .map(Lotto::getDisplayLottoNumber)
            .forEach(System.out::println);
    }

    private int readInteger(){
        try {
            return Integer.parseInt(Console.readLine());
        }catch (NumberFormatException e){
            throw new IllegalArgumentException(ErrorMessage.INVALID_AMOUNT.getMessage());
        }
    }
}
