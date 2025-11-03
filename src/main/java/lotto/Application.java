package lotto;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;
import org.w3c.dom.ls.LSOutput;

import java.util.*;

public class Application {
    public static void main(String[] args) {
        List<Lotto> lottos = new ArrayList<Lotto>();

        System.out.println("구입금액을 입력해주세요.");
        String purchasePriceInput = Console.readLine();
        int purchasePrice = Integer.parseInt(purchasePriceInput);

        //if (purchasePrice < 0 && purchasePrice % 1000 != 0)

        int amount = purchasePrice / 1000;

        System.out.println(amount + "개를 구매했습니다.");

        for (int i = 0; i < amount; i++) {
            Lotto lotto = new Lotto(Randoms.pickUniqueNumbersInRange(1, 45, 6));
            lottos.add(lotto);
            System.out.println(lotto.getNumbers());
        }

        System.out.println("당첨 번호를 입력해주세요.");
        String lottoNumberInput = Console.readLine();
        List<String> lottoNumberInputList = List.of(lottoNumberInput.split(","));
        List<Integer> lottoNumbers = new ArrayList<>();
        for(String number : lottoNumberInputList) {
            lottoNumbers.add(Integer.parseInt(number));
        }

        System.out.println("보너스 번호를 입력해주세요.");
        String bonusNumberInput = Console.readLine();
        int bonusNumberFromUser = Integer.parseInt(bonusNumberInput);

        long correctNumberCount = 0;
        int correctLottoCount = 0;
        boolean bonusNumberCorrect = false;

        Map<LottoResult, Integer> results = new EnumMap<>(LottoResult.class);
        for (LottoResult result : LottoResult.values()) {
            results.put(result, 0);
        }

        for (Lotto lotto : lottos) {
            correctNumberCount = lotto.getNumbers().stream()
                    .filter(lottoNumbers::contains)
                    .count();

            bonusNumberCorrect = lotto.getNumbers().contains(bonusNumberFromUser);

            LottoResult result = LottoResult.of(correctNumberCount, bonusNumberCorrect);
            if (result != null) {
                results.put(result, results.get(result) + 1);
            }
        }

        long totalPrize = 0;
        for (LottoResult result : LottoResult.values()) {
            totalPrize += (long) results.get(result) * result.getPrize();
        }

        double profitRate = (double) totalPrize / purchasePrice * 100;

        System.out.println("당첨 통계");
        System.out.println("---");

        System.out.printf("3개 일치 (5,000원) - %d개%n", results.get(LottoResult.THREE));
        System.out.printf("4개 일치 (50,000원) - %d개%n", results.get(LottoResult.FOUR));
        System.out.printf("5개 일치 (1,500,000원) - %d개%n", results.get(LottoResult.FIVE));
        System.out.printf("5개 일치, 보너스 볼 일치 (30,000,000원) - %d개%n", results.get(LottoResult.FIVE_AND_BONUS));
        System.out.printf("6개 일치 (2,000,000,000원) - %d개%n", results.get(LottoResult.SIX));

        System.out.printf("총 수익률은 %.1f입니다.\n", profitRate);
    }
}
