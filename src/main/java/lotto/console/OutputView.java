package lotto.console;

import lotto.dto.LottoResultResponseDto;
import lotto.domain.Lotto;

import java.util.List;

public class OutputView {
    public void moneyInputView() {
        System.out.println("구입금액을 입력해 주세요.");
    }

    public void boughtLottoAmountView(int amount) {
        System.out.println(amount + " 개를 구매했습니다.");
    }

    public void boughtLottoDetailView(List<Lotto> lottoPackage) {
        for(Lotto lotto: lottoPackage) {
            System.out.println(lotto);
        }
    }

    public void lottoInputView() {
        System.out.println("당첨 번호를 입력해 주세요.");
    }

    public void bonusInputView() {
        System.out.println("보너스 번호를 입력해 주세요.");
    }

    public void statusView(LottoResultResponseDto dto) {
        System.out.println("당첨 통계\n---");
        System.out.printf("3개 일치 (5,000원) - %d개\n", dto.match3Count());
        System.out.printf("4개 일치 (50,000원) - %d개\n", dto.match4Count());
        System.out.printf("5개 일치 (1,500,000원) - %d개\n", dto.match5Count());
        System.out.printf("5개 일치, 보너스 볼 일치 (30,000,000원) - %d개\n", dto.matchBonusCount());
        System.out.printf("6개 일치 (2,000,000,000원) - %d개\n", dto.match6Count());
        System.out.printf("총 수익률은 %.1f%%입니다.\n", dto.profitRate());
    }

    public void indent() {
        System.out.println();
    }
}
