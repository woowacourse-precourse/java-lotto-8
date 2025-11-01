package lotto.view;

import java.util.List;
import lotto.dto.LottoDto;
import lotto.util.ViewMessages;

public class OutputView {

    public void printLottoQuantity(int quantity) {
        System.out.println(String.format(ViewMessages.LOTTO_QUANTITY.get(), quantity));
    }

    public void printIssuedLotto(List<LottoDto> issuedlotto){
        issuedlotto.stream()
                .map(lottoDto -> lottoDto.getNumbers().toString())
                .forEach(string -> System.out.println(string));
        System.out.println();
    }
}
