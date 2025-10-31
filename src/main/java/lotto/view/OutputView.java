package lotto.view;

import java.util.List;
import lotto.model.Lotto;

public class OutputView {

    public void queryForLottoPrice() {
        System.out.println("구입금액을 입력해 주세요.");
    }

    public void queryForPrizeNumbers() {
        System.out.println("당첨 번호를 입력해 주세요.");
    }

    public void queryForBonusNumber() {
        System.out.println("보너스 번호를 입력해 주세요.");
    }

    public void printLottoNumbers(List<Lotto> lottos) {
        for (Lotto lotto : lottos) {
            System.out.println(lotto);
        }
    }

    public void printLottoCount(int lottoCount) {
        System.out.println(lottoCount + "개를 구매했습니다.");
    }
}
