package lotto.view;

import lotto.constant.LottoMessages;
import lotto.dto.LottoDto;
import lotto.dto.LottoResultDto;

import java.util.List;

public class OutputView {

    public void printOfBuyLotto(List<LottoDto> lottoDtoss) {
        System.out.printf(LottoMessages.BUY_LOTTO_MESSAGE, lottoDtoss.size());
        for (LottoDto lottoDto : lottoDtoss) {
            System.out.println(lottoDto.numbers());
        }
    }


}
