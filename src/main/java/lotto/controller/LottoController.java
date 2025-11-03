package lotto.controller;

import lotto.exception.Validator;
import lotto.view.Input;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class LottoController {
    Input input = new Input();
    Validator validator = new Validator();

    public void run() {
        try {
            String lottoPrice; // 로또 구입 금액

            while (true) {
                lottoPrice = input.readLottoPrice();
                try {
                    validator.validatePurchasePrice(lottoPrice);
                    break; // 유효성 검증 통과 시 루프 종료
                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage()); // 에러 메시지 출력 후 재입력 요청
                }
            }

            // 구입 개수 계산
            int purchaseCount = Integer.parseInt(lottoPrice) / 1000;
            System.out.println(purchaseCount + "개를 구매했습니다.");

            // 랜덤 로또 번호 생성 및 출력
            Random random = new Random();
            List<List<Integer>> randomLottoNumbers = new ArrayList<>();

            for (int i = 0; i < purchaseCount; i++) {
                List<Integer> lottoNumbers = new ArrayList<>();
                while (lottoNumbers.size() < 6) {
                    int number = random.nextInt(45) + 1; // 1부터 45까지의 숫자 생성
                    if (!lottoNumbers.contains(number)) {
                        lottoNumbers.add(number);
                    }
                }

                lottoNumbers.sort(Integer::compareTo); // 정렬해서 저장
                randomLottoNumbers.add(lottoNumbers);
            }

            // 생성된 로또 번호 출력
            for (List<Integer> lottoNumberList : randomLottoNumbers) {
                System.out.println(lottoNumberList);
            }

            // 당첨 번호 입력
            String winningNumbers;
            int[] winningNumbersArray;

            while (true) {
                winningNumbers = input.readWinningNumbers();
                try {
                    winningNumbersArray = validator.validateWinningNumbers(winningNumbers);
                    break; // 유효성 검증 통과 시 루프 종료
                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage()); // 에러 메시지 출력 후 재입력 요청
                }
            }

            // 보너스 번호 입력
            String bonusNumber;

            while (true) {
                bonusNumber = input.readBonusNumber();
                try {
                    validator.validateBonusNumber(bonusNumber, winningNumbersArray);
                    break; // 유효성 검증 통과 시 루프 종료
                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage()); // 에러 메시지 출력 후 재입력 요청
                }
            }

            // 당첨 통계 계산
            int first = 0;
            int second = 0;
            int third = 0;
            int fourth = 0;
            int fifth = 0;

            for (List<Integer> lottoNumberList : randomLottoNumbers) {
                int[] finalWinningNumbersArray = winningNumbersArray;
                int matchCount = (int) lottoNumberList.stream()
                        .filter(num -> Arrays.stream(finalWinningNumbersArray).anyMatch(w -> w == num))
                        .count();

                boolean isBonusMatch = lottoNumberList.contains(Integer.parseInt(bonusNumber));

                if (matchCount == 6) {
                    first += 1;
                } else if (matchCount == 5 && isBonusMatch) {
                    second += 1;
                } else if (matchCount == 5) {
                    third += 1;
                } else if (matchCount == 4) {
                    fourth += 1;
                } else if (matchCount == 3) {
                    fifth += 1;
                }
            }

            System.out.println("당첨 통계");
            System.out.println("---");
            System.out.println("3개 일치 (5,000원) - " + fifth + "개");
            System.out.println("4개 일치 (50,000원) - " + fourth + "개");
            System.out.println("5개 일치 (1,500,000원) - " + third + "개");
            System.out.println("5개 일치, 보너스 볼 일치 (30,000,000원) - " + second + "개");
            System.out.println("6개 일치 (2,000,000,000원) - " + first + "개");

            // 수익률 계산
            int totalPrize = fifth * 5000 + fourth * 50000 + third * 1500000 + second * 30000000 + first * 2000000000;
            double yield = (double) totalPrize / (purchaseCount * 1000) * 100;
            System.out.printf("총 수익률은 %.1f%%입니다.%n", yield);
        } catch (Exception e) {
            throw new IllegalArgumentException(e.getMessage(), e);
        }
    }
}