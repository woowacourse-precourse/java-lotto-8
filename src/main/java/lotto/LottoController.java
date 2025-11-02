package lotto;

import java.util.ArrayList;
import java.util.List;
import camp.nextstep.edu.missionutils.Console;

/**
 * LottoController
 * - 전체 로또 실행 흐름을 관리
 * - 입력 → 검증 → 구매 → 결과 계산 → 출력
 */
class LottoController {

    private final LottoMachine lottoMachine;

    public LottoController(LottoMachine lottoMachine) {
        this.lottoMachine = lottoMachine;
    }

    /**
     * 프로그램 전체 실행 로직
     */
    public void run() {
        List<Lotto> purchasedLottos;
        int purchaseAmount = 0;

        // 1. 구입 금액 입력 및 검증
        while (true) {
            try {
                System.out.println("구입금액을 입력해 주세요.");
                String input = Console.readLine().trim();
                purchaseAmount = Integer.parseInt(input);
                if (purchaseAmount <= 0) {
                    throw new IllegalArgumentException("구입 금액은 0보다 커야 합니다.");
                }
                break;
            } catch (IllegalArgumentException e) {
                System.out.println("[ERROR] " + e.getMessage());
            }
        }

        // 2. 로또 구매 및 출력
        purchasedLottos = lottoMachine.buyLottos(purchaseAmount);
        ResultView.printLottos(purchasedLottos);
/*
        // 3. 당첨 번호 입력
        List<Integer> winningNumbers = new ArrayList<>();
        while (true) {
            try {
                System.out.println("당첨 번호를 입력해 주세요.");
                String input = Console.readLine().trim();
                String[] tokens = input.split(",");
                if (tokens.length != 6) {
                    throw new IllegalArgumentException("당첨 번호는 6개여야 합니다.");
                }
                winningNumbers.clear();
                for (String token : tokens) {
                    int number = Integer.parseInt(token.trim());
                    winningNumbers.add(number);
                }
                break;
            } catch (IllegalArgumentException e) {
                System.out.println("[ERROR] " + e.getMessage());
            }
        }

        // 4. 보너스 번호 입력
        int bonusNumber = 0;
        while (true) {
            try {
                System.out.println("보너스 번호를 입력해 주세요.");
                String input = Console.readLine().trim();
                bonusNumber = Integer.parseInt(input);
                if (winningNumbers.contains(bonusNumber)) {
                    throw new IllegalArgumentException("보너스 번호는 당첨 번호와 중복될 수 없습니다.");
                }
                break;
            } catch (IllegalArgumentException e) {
                System.out.println("[ERROR] " + e.getMessage());
            }
        }

        // 5. 결과 계산 및 출력
        LottoResult lottoResult = new LottoResult(purchasedLottos, winningNumbers, bonusNumber);
        ResultView.printStatistics(lottoResult, purchaseAmount);
    }
}*/