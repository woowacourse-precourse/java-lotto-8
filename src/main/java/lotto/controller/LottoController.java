package lotto.controller;

import lotto.domain.Customer;
import lotto.domain.Lotto;
import lotto.domain.Rank;
import lotto.domain.WinningLotto;
import lotto.exception.CustomException;
import lotto.io.Input;
import lotto.io.Output;
import lotto.service.LottoService;
import lotto.util.Util;

import java.util.List;
import java.util.Map;

public class LottoController {

    private final LottoService lottoService;

    public LottoController(LottoService lottoService) {
        this.lottoService = lottoService;
    }

    public void init() {
        // 로또 구매
        Customer customer = buyLottos();
        Output.printLotto(customer);

        // 당첨 번호 생성
        WinningLotto winningLotto = createWinningLotto();

        // 결과 계산 및 출력
        calculateAndPrintResults(customer, winningLotto);
    }

    private Customer buyLottos() {
        while (true) {
            try {
                String money = Input.inputPrice();
                Integer customerMoney = lottoService.getCustomerMoney(money);
                Integer tickets = Util.getTickets(customerMoney);

                List<Lotto> lottoList = lottoService.buyLotto(tickets);
                Output.printLottoCount(tickets);

                return new Customer(customerMoney, lottoList);
            } catch (CustomException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private WinningLotto createWinningLotto() {
        Lotto mainLotto = createMainWinningLottoWithValidation();
        return createBonusNumberWithValidation(mainLotto);
    }

    private Lotto createMainWinningLottoWithValidation() {
        while (true) {
            try {
                String lottoNumber = Input.inputLottoNumbers();
                List<Integer> winningNumbers = lottoService.winningLottoNumber(lottoNumber);
                return new Lotto(winningNumbers);
            } catch (CustomException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private WinningLotto createBonusNumberWithValidation(Lotto mainLotto) {
        while (true) {
            try {
                String lottoBonus = Input.inputLottoBonus();
                Integer bonusNumber = lottoService.bonusLottoNumber(lottoBonus);

                return new WinningLotto(mainLotto, bonusNumber);
            } catch (CustomException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private void calculateAndPrintResults(Customer customer, WinningLotto winningLotto) {
        // 로또 당첨 계산
        Map<Rank, Integer> rankCounts = lottoService.countMatchLotto(customer, winningLotto);

        // 로또 당첨 결과 출력
        Output.printLottoMessage();
        Output.printLottoRank(rankCounts);

        // 총 수익률
        Long totalProfits = lottoService.totalProfits(rankCounts);
        double rate = lottoService.rateOfReturn(customer.money(), totalProfits);
        Output.printRate(rate);
    }

}
