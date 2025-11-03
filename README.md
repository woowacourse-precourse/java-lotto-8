# 💰 로또 발매기

> 로또 시뮬레이션 애플리케이션입니다.  
> 사용자가 금액을 입력하면, 해당 금액만큼 로또를 발행하고 당첨 결과와 수익률을 계산합니다.

## 기능 요구 사항

- 로또 번호의 숫자 범위는 1 ~ 45까지이다.
- 1개의 로또를 발행할 때 중복되지 않는 6개의 숫자를 뽑는다.
- 당첨 번호 추첨 시 중복되지 않는 숫자 6개와 보너스 번호 1개를 뽑는다.
- 당첨은 1등부터 5등까지 있다. 당첨 기준과 금액은 아래와 같다.
    - 1등: 6개 번호 일치 / 2,000,000,000원
    - 2등: 5개 번호 + 보너스 번호 일치 / 30,000,000원
    - 3등: 5개 번호 일치 / 1,500,000원
    - 4등: 4개 번호 일치 / 50,000원
    - 5등: 3개 번호 일치 / 5,000원
- 로또 구입 금액을 입력하면 구입 금액에 해당하는 만큼 로또를 발행해야 한다.
- 로또 1장의 가격은 1,000원이다.
- 당첨 번호와 보너스 번호를 입력받는다.
- 사용자가 구매한 로또 번호와 당첨 번호를 비교하여 당첨 내역 및 수익률을 출력하고 로또 게임을 종료한다.
    - 수익률 = (로또 당첨 금액) / (로또 구입 금액) * 100
- 사용자가 잘못된 값을 입력할 경우 IllegalArgumentException을 발생시키고, "[ERROR]"로 시작하는 에러 메시지를 출력 후 그 부분부터 입력을 다시 받는다.
    - Exception이 아닌 IllegalArgumentException, IllegalStateException 등과 같은 명확한 유형을 처리한다.

<br>

---

## 입출력 요구 사항

### 입력

- 로또 구입 금액을 입력 받는다. 구입 금액은 1,000원 단위로 입력 받으며 1,000원으로 나누어 떨어지지 않는 경우 예외 처리한다.

```
14000
```

- 당첨 번호를 입력 받는다. 번호는 쉼표(,)를 기준으로 구분한다.

```
1,2,3,4,5,6
```

- 보너스 번호를 입력 받는다.

```
7
```

### 출력

- 발행한 로또 수량 및 번호를 출력한다. 로또 번호는 오름차순으로 정렬하여 보여준다.

```
8개를 구매했습니다.
[8, 21, 23, 41, 42, 43] 
[3, 5, 11, 16, 32, 38] 
[7, 11, 16, 35, 36, 44] 
[1, 8, 11, 31, 41, 42] 
[13, 14, 16, 38, 42, 45] 
[7, 11, 30, 40, 42, 43] 
[2, 13, 22, 32, 38, 45] 
[1, 3, 5, 14, 22, 45]
```

- 당첨 내역을 출력한다.

```
3개 일치 (5,000원) - 1개
4개 일치 (50,000원) - 0개
5개 일치 (1,500,000원) - 0개
5개 일치, 보너스 볼 일치 (30,000,000원) - 0개
6개 일치 (2,000,000,000원) - 0개
```

- 수익률은 소수점 둘째 자리에서 반올림한다. (ex. 100.0%, 51.5%, 1,000,000.0%)

```
총 수익률은 62.5%입니다.
```

- 예외 상황 시 에러 문구를 출력해야 한다. 단, 에러 문구는 "[ERROR]"로 시작해야 한다.

```
[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.
```

### 실행 결과 예시

```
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
```

<br>

---

## 프로그래밍 요구 사항

- indent depth가 3이 넘지 않도록 구현한다.
- 3항 연산자를 쓰지 않는다.
- 메서드의 길이가 15라인을 넘어가지 않도록 구현한다.
- 메서드가 한 가지 일만 잘 하도록 구현한다.
- else 예약어를 쓰지 않는다.
- Enum을 적용하여 프로그램을 구현한다.
- 구현한 기능에 대한 단위 테스트를 작성한다. 단, UI(System.out, System.in, Scanner) 로직은 제외한다.

<br>

---

## 기능 목록

- [x] 구입 금액 입력 기능
    - [x] 사용자에게서 구입 금액을 입력받는다.
    - [x] 양수이면서 1,000원 단위로 나누어 떨어지는지 검증한다.
    - [x] 잘못된 입력값일 경우 `IllegalArgumentException`을 발생시키고, 다시 입력받는다.

- [x] 로또 발행 기능
    - [x] 구입 금액에 따라 발행할 로또 개수를 계산한다.
    - [x] 각 로또는 1 ~ 45 사이의 중복되지 않는 6개의 번호로 구성한다.
    - [x] 발행된 로또 번호를 오름차순으로 정렬한다.
    - [x] 발행된 로또 목록을 출력한다.

- [x] 당첨 번호 입력 기능
    - [x] 사용자에게서 쉼표(,)로 구분된 6개의 당첨 번호를 입력받는다.
    - [x] 1 ~ 45 범위 검증 및 중복 여부를 검사한다.
    - [x] 잘못된 입력값일 경우 `IllegalArgumentException`을 발생시키고, 다시 입력받는다.

- [x] 보너스 번호 입력 기능
    - [x] 사용자에게서 보너스 번호를 입력받는다.
    - [x] 1 ~ 45 범위 검증 및 당첨 번호와 중복되지 않는지 확인한다.
    - [x] 잘못된 입력값일 경우 `IllegalArgumentException`을 발생시키고, 다시 입력받는다.

- [x] 당첨 결과 계산 기능
    - [x] 발행된 각 로또 번호와 당첨 번호를 비교한다.
    - [x] 일치 개수 및 보너스 번호 일치 여부에 따라 등수를 판단한다.
    - [x] 각 등수별 당첨 개수를 집계한다.

- [x] 수익률 계산 기능
    - [x] 당첨 금액의 총합을 계산한다.
    - [x] 구입 금액 대비 수익률을 계산한다.

- [x] 결과 출력 기능
    - [x] 등수별 당첨 내역과 수익률을 형식에 맞게 출력한다.
    - [x] 수익률을 소수점 둘째 자리에서 반올림한다.

<br>

---

## 패키지 구조

```
└── src
    ├── main
    │   └── java
    │       └── lotto
    │           ├── Application.java
    │           ├── constant
    │           │   ├── LottoConstants.java
    │           │   └── Message.java
    │           ├── controller
    │           │   └── LottoController.java
    │           ├── domain
    │           │   ├── Lotto.java
    │           │   ├── LottoMachine.java
    │           │   ├── LottoNumber.java
    │           │   ├── LottosStatistic.java
    │           │   ├── Money.java
    │           │   ├── ProfitRate.java
    │           │   ├── PurchasedLottos.java
    │           │   ├── Rank.java
    │           │   └── WinningLotto.java
    │           ├── formatter
    │           │   └── LottoFormatter.java
    │           ├── generator
    │           │   ├── LottoGenerator.java
    │           │   └── RandomLottoGenerator.java
    │           ├── parser
    │           │   └── LottoParser.java
    │           ├── util
    │           │   ├── NumberUtil.java
    │           │   └── StringUtil.java
    │           ├── validator
    │           │   └── InputValidator.java
    │           └── view
    │               ├── input
    │               │   ├── ConsoleInputView.java
    │               │   └── InputView.java
    │               └── output
    │                   ├── ConsoleOutputView.java
    │                   └── OutputView.java
    └── test
        └── java
            └── lotto
                ├── ApplicationTest.java
                ├── domain
                │   ├── LottoMachineTest.java
                │   ├── LottoNumberTest.java
                │   ├── LottosStatisticTest.java
                │   ├── LottoTest.java
                │   ├── MoneyTest.java
                │   ├── ProfitRateTest.java
                │   ├── PurchasedLottosTest.java
                │   ├── RankTest.java
                │   └── WinningLottoTest.java
                ├── formatter
                │   └── LottoFormatterTest.java
                ├── parser
                │   └── LottoParserTest.java
                ├── util
                │   └── NumberUtilTest.java
                └── validator
                    └── InputValidatorTest.java
```

<br>

---

## 패키지별 클래스 설명

### lotto

- **Application**: 로또 애플리케이션의 진입점

#### constant

- **LottoConstants**: 로또 관련 상수 정의 (예: 번호 범위, 로또 가격)
- **Message**: 사용자에게 출력할 메시지 상수 정의

#### controller

- **LottoController**: 입력과 출력을 조정하고 도메인 객체와 상호작용

#### domain

- **Lotto**: 하나의 로또 번호 집합을 나타내며, 번호 검증 및 일치 개수 계산 기능 제공
- **LottoMachine**: 사용자가 구입한 금액에 맞춰 로또를 발행
- **LottoNumber**: 로또 번호 단일 값 객체, 범위 검증 수행
- **LottosStatistic**: 로또 결과 통계를 관리하며 등수별 개수와 수익률 계산
- **Money**: 금액 값 객체, 로또 구입 수량 계산 기능 포함
- **ProfitRate**: 수익률 계산 및 출력 형식 제공
- **PurchasedLottos**: 사용자가 구입한 로또 컬렉션 관리, 통계 계산 가능
- **Rank**: 당첨 등수와 상금 정의, 매칭 결과로부터 등수 결정
- **WinningLotto**: 당첨 로또 번호와 보너스 번호 관리, 매칭 결과 반환

#### formatter

- **LottoFormatter**: 로또 객체를 문자열 형태로 포맷

#### generator

- **LottoGenerator**: 로또 생성 인터페이스
- **RandomLottoGenerator**: 무작위 로또 번호 생성 구현체

#### parser

- **LottoParser**: 문자열 입력을 Lotto 객체로 변환, 공백 및 빈 문자열 처리

#### util

- **NumberUtil**: 숫자 관련 유틸, 문자열을 정수로 변환
- **StringUtil**: 문자열 관련 공통 유틸

#### validator

- **InputValidator**: 사용자 입력 검증, 비어있거나 잘못된 입력 예외 처리

#### view

- **InputView**: 입력 인터페이스 정의
- **ConsoleInputView**: 콘솔 입력 구현체
- **OutputView**: 출력 인터페이스 정의
- **ConsoleOutputView**: 콘솔 출력 구현체
