package lotto;

import lotto.Lotto;

import java.util.List;
import java.util.stream.Collectors;

public class LottoView {

    // (1) 발행된 로또 수량 출력
    public void printLottoCount(int count) {
        System.out.printf("%d개를 구매했습니다.%n", count);
    }

    // (2) 발행된 로또 번호 목록 출력
    public void printLottos(List<Lotto> lottos) {
        for (Lotto lotto : lottos) {
            printLottoNumbers(lotto);
        }
    }

    // 로또 한 장의 번호를 출력 형식에 맞게 변환 및 출력 (함수 길이 15라인 미만 유지)
    private void printLottoNumbers(Lotto lotto) {
        String numbersString = lotto.getNumbers().stream()
                .map(String::valueOf) // 숫자를 문자열로 변환
                .collect(Collectors.joining(", ", "[", "]")); // 쉼표와 공백으로 연결하고 대괄호로 감쌈

        System.out.println(numbersString);
    }
}