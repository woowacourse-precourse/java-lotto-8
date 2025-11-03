# 로또 과제

---

## 요구 사항

---
- 기능
    - 로또 구입 금액을 입력한다. (1,000원 단위며 나머지는 예외로 처리)
    - 당첨 번호를 쉽표(,)를 통해 구분하여 입력고 추가로 보너스 번호를 입력받는다.
    - 당첨은 1등부터 5등까지 있고 당첨 금액은 다음과 같다.
      - 1등 : 6개 일치 / 2,000,000,000원(20억원)
      - 2등 : 5개 + 보너스 번호 일치 / 30,000,000원(3천만원)
      - 3등 : 5개 일치 / 1,500,000원 (150만원)
      - 4등 : 4개 번호 일치 / 50,000원 (5만원)
      - 5등 : 3개 번호 일치 / 5,000원
    - 사용자가 구매한 로또 번호와 당첨 번호를 비교하며 당첨 내역과 수익률을 출력하고 로또 게임을 종료한다.
    - 출력 양식은 아래 `실행 결과 예시`를 참고

- 주요 사항
    - 로또 번호의 숫자 범위는 1~45까지이다.
    - 사용자가 잘못된 값을 입력할 경우 `IllegalArgumentException`을 발생시키고, "[ERROR]"로 시작하는 에러 메시지를 출력 후 그 부분부터 입력을 다시 받는다.
      - `Exception`이 아닌 `IllegalArgumentException`, `IllegalStateException` 등과 같은 명확한 유형을 처리한다.
    - `camp.nextstep.edu.missionutils`에서 제공하는 `Randoms` 및 `Console` API를 사용하여 구현해야 한다.
      - Random 값 추출은 `camp.nextstep.edu.missionutils.Randoms`의 `pickUniqueNumbersInRange()`를 활용한다.
      - 사용자가 입력하는 값은 `camp.nextstep.edu.missionutils.Console`의 `readLine()`을 활용
    - Lotto 클래스 사용
      - 제공된 Lotto 클래스를 사용하여 구현해야한다.
      - numbers 외에 필드를 추가할 수 없다.
      - numbers의 접근 제어자인 private은 변경할 수 없다.
      - Lotto의 패키지를 변경할 수 없다.
      - <details>
            <summary>Lotto 클래스</summary>
            
            public class Lotto {
                private final List<Integer> numbers;
                public Lotto(List<Integer> numbers) {
                    validate(numbers);
                    this.numbers = numbers;
                }

                private void validate(List<Integer> numbers) {
                    if (numbers.size() != 6) {
                        throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
                    }
                }

                // TODO: 추가 기능 구현
            }
        </details>





## 실행 결과 예시

---

~~~
구입금액을 입력해 주세요.
8000

8개를 구매했습니다.
[8, 21, 23, 41, 42, 43] 
[3, 5, 11, 16, 32, 38] 
[7, 11, 16, 35, 36, 44] 
[1, 8, 11, 31, 41, 42] 
[13, 14, 16, 38, 42, 45] 
[7, 11, 30, 40, 42, 43] 
[2, 13, 22, 32, 38, 45] 
[1, 3, 5, 14, 22, 45]

당첨 번호를 입력해 주세요.
1,2,3,4,5,6

보너스 번호를 입력해 주세요.
7

당첨 통계
---
3개 일치 (5,000원) - 1개
4개 일치 (50,000원) - 0개
5개 일치 (1,500,000원) - 0개
5개 일치, 보너스 볼 일치 (30,000,000원) - 0개
6개 일치 (2,000,000,000원) - 0개
총 수익률은 62.5%입니다.
~~~

## 패키지 구조

---

~~~
src
 └─ main
    └─ java
       └─racingcar
         ├── Application.java          
         ├── controller
         │   └── LottoController.java 
         ├── model
         │   └── Lotto.java
         │   └── Rank.java (enum) // 당첨 등수와 상금을 관리
         │   └── LottoLogic.java // 당첨 계산 로직         
         └── view
             ├── InputView.java       
             └── OutputView.java 
~~~

## 구현할 기능 목록

---

1. 패키지 구조 구축
    - controller / model / view 생성
    - 제공된 Lotto 클래스를 활용
2. Model 
    - Lotto 
      - 값: 로또 숫자 
      - 기능 : 로또 생성, 자동 숫자 로또 생성 
    - Rank
      - 로또 당청 등급과 상금 관리
    - LottoLogic
      - Rank enum을 활용해 사용자의 로또가 당첨인지 계산하고 결과를 전송
3. View
    - 입력: 구매금액, 당첨 번호, 보너스 번호
    - 출력: 구매 로또 출력, 당첨 통계 출력
4. Controller
    - run() : 로또 번호 입력 → 로또 출력 → 당첨 번호 입력 → 당첨 결과 계산 → 당첨 결과 출력
5. Application main()에서 Controller 실행
6. 테스트 실행
