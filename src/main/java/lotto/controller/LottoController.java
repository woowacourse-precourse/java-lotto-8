package lotto.controller;

import lotto.exception.Validator;
import lotto.view.Input;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.stream.Stream;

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
            List<Stream<Integer>> randomLottoNumbers = new ArrayList<>();

            for (int i = 0; i < purchaseCount; i++) {
                List<Integer> lottoNumbers = new ArrayList<>();
                while (lottoNumbers.size() < 6) {
                    int number = random.nextInt(45) + 1; // 1부터 45까지의 숫자 생성
                    if (!lottoNumbers.contains(number)) {
                        lottoNumbers.add(number);
                    }
                }

                randomLottoNumbers.add(lottoNumbers.stream().sorted());
            }

            // 생성된 로또 번호 출력
            for (Stream<Integer> lottoNumberStream : randomLottoNumbers) {
                List<Integer> lottoNumberList = lottoNumberStream.toList();
                System.out.println(lottoNumberList);
            }

            // 당첨 번호 입력
            String winningNumbers;
            Integer[] winningNumbersArray;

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
        } catch (Exception e) {
            throw new IllegalArgumentException(e.getMessage(), e);
        }
    }
}
