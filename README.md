# java-lotto-precourse
- 간단한 로또 발매기를 구현한다.

## 프로그래밍 요구 사항
- indent depth를 3이 넘지 않도록 구현한다.
- 3항 연산자를 쓰지 않는다.
- 함수의 길이가 15라인을 넘어가지 않도록 구현한다.
- 함수가 한 가지 일만 하도록 구현한다.
- 구현한 기능에 대한 단위 테스트를 작성한다.
- else 예약어를 쓰지 않는다.
- Java Enum을 적용하여 프로그램을 구현한다.

## 예외처리 요구 사항
- 사용자가 잘못된 값을 입력할 경우 IllegalArgumentException을 발생시킨다.
- "[ERROR]"로 시작하는 에러 메시지를 출력 후 그 부분부터 입력을 다시 받는다.

## 라이브러리 요구 사항
- Random 값 추출은 camp.nextstep.edu.missionutils.Randoms의 pickUniqueNumbersInRange()를 활용한다.
- 사용자가 입력하는 값은 camp.nextstep.edu.missionutils.Console의 readLine()을 활용한다.

## 구현할 기능 목록
### 입력
- [] 로또 구입 금액을 입력 받는다.
- [] 당첨 번호를 입력 받는다.
- [] 보너스 번호를 입력 받는다.

### 비즈니스 로직
- [] 로또 구입 금액에 해당하는 만큼 로또를 발행한다.
- [] 발행된 로또 번호와 당첨 번호를 비교하여 당첨 내역 및 수익률을 계산한다.

### 출력
- [] 발행한 로또 수량 및 번호를 출력한다.
- [] 당첨 내역을 출력한다.
- [] 수익률을 출력한다.

## 폴더 구조
```
lotto/
├── config/
│   └── constants/
│       ├── LottoConstants.java     
│       ├── InputMessage.java
│       ├── OutputMessage.java
│       └── ErrorMessage.java
├── domain/
│   ├── purchase/
│   │   ├── PurchaseLottos.java     // 구입 금액으로 로또를 발행
│   │   └── Lottos.java             // 발행된 로또 묶음 저장
│   ├── lotto/
│   │   ├── Lotto.java              // 로또 번호 검증
│   │   └── WinningLotto.java       // 당첨 로또 확인
│   └── result/
│       ├── LottoResult.java        // 당첨 내역 및 수익률 계산
│       └── Rank.java               // 일치 개수 및 상금을 정의한 Enum
├── service/
│   └── LottoService.java           
├── view/
│   ├── InputView.java              
│   └── OutputView.java             
└── Application.java                // Controller 역할
```