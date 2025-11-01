package lotto;

import camp.nextstep.edu.missionutils.Console;

import java.util.ArrayList;
import java.util.List;

public class Application {
    public static void main(String[] args) {

        LottoRepository lottoRepository = new LottoRepository();
        LottoGenerator lottoGenerator = new LottoGenerator(lottoRepository);
        Print print = new Print(lottoRepository);

        System.out.println("구입 금액을 입력해주세요.");
        String purchaseAmountInput = Console.readLine();
        int purchaseAmount = Integer.parseInt(purchaseAmountInput);

        System.out.println(purchaseAmount/1000 + "개를 구매했습니다.");

        for(int i = 0; i < purchaseAmount/1000; i++) {
            lottoGenerator.generateLottoNumbers();
        }

        print.printLottoList();

        System.out.println("당첨 번호를 입력해주세요.");
        String prizeNumbersInput = Console.readLine();
        List<String> prizeNumbersInputList = List.of(prizeNumbersInput.split(","));
        List<Integer> prizeNumbers = new ArrayList<>();
        for(String number : prizeNumbersInputList) {
            prizeNumbers.add(Integer.parseInt(number));
        }

        System.out.println("보너스 번호를 입력해주세요.");
        String bonusNumberInput = Console.readLine();
        int bonusNumber = Integer.parseInt(bonusNumberInput);

        for(Lotto lotto : lottoRepository.getLottoList()) {
            Rank rank = lotto.checkLotto(prizeNumbers, bonusNumber);
            lottoRepository.addResult(rank);
        }

        print.printLotteryStatistics();
        print.printYield(purchaseAmount);
    }
}
