package lotto.view;

import java.util.List;
import lotto.controller.LottoDto;

public class Output {

    public void requestPurchaseAmount() {
        System.out.println("구입금액을 입력해 주세요.");
    }

    public void errorMessage(String message) {
        System.out.println(message);
    }

    public void buyTicket(int ticket) {
        System.out.println(ticket + "개를 구매했습니다.");
    }

    public void printLottoBundle(List<LottoDto> lottoBundleDto) {
        lottoBundleDto.forEach(lottoDto -> System.out.println(lottoDto.numbers()));
    }

    public void requestWinningNumber() {
        System.out.println("당첨 번호를 입력해 주세요.");
    }

    public void requestBonusNumber() {
        System.out.println("보너스 번호를 입력해 주세요.");
    }

}
