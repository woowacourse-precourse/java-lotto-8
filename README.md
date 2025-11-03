# java-lotto-precourse

## 기능 요구사항

- [x] **로또 구입 금액 입력 기능**
  - [x] 사용자가 로또 구입 금액을 입력한다.
  - [x] 구입 금액은 1,000원 단위로 나누어 떨어져야 한다.
  - [x] 구입 금액이 1,000원 단위가 아닐 경우 예외 발생.

- [x] **로또 번호 생성 기능**
  - [x] 입력한 구입 금액에 따라 발행할 로또 티켓 수를 계산한다.
  - [x] 각 로또 티켓마다 1~45 사이의 **중복되지 않는 6개의 번호**를 생성한다.
  - [x] 번호는 **오름차순으로 정렬**하여 저장한다.

- [x] **로또 티켓 발행 및 출력 기능**
  - [x] 생성된 로또 티켓들을 화면에 출력한다.
  - [x] 출력 형식:
    ```
    8개를 구매했습니다.
    [8, 21, 23, 41, 42, 43]
    [3, 5, 11, 16, 32, 38]
    ...
    ```

- [x] **당첨 번호 입력 기능**
  - [x] 사용자가 쉼표(,)로 구분된 6개의 당첨 번호를 입력한다.
  - [x] 1~45 사이의 숫자여야 하며, 중복이 없어야 한다.

- [x] **보너스 번호 입력 기능**
  - [x] 사용자가 보너스 번호 1개를 입력한다.
  - [x] 1~45 범위 내 숫자여야 하며, 당첨 번호와 중복될 수 없다.

- [x] **로또 당첨 결과 계산 기능**
  - [x] 사용자가 구매한 각 로또 티켓을 당첨 번호와 비교한다.
  - [x] 일치 개수와 보너스 번호 포함 여부에 따라 등수를 계산한다.
  - [x] 당첨 기준은 다음과 같다:
    - 1등: 6개 번호 일치 (2,000,000,000원)
    - 2등: 5개 번호 + 보너스 번호 일치 (30,000,000원)
    - 3등: 5개 번호 일치 (1,500,000원)
    - 4등: 4개 번호 일치 (50,000원)
    - 5등: 3개 번호 일치 (5,000원)
    - 꽝: 2개 이하 일치

- [x] **수익률 계산 기능**
  - [x] 총 당첨 금액과 구입 금액을 바탕으로 수익률을 계산한다.
  - [x] 수익률은 `(총 당첨 금액 / 구입 금액) * 100`으로 계산한다.
  - [x] 소수점 둘째 자리에서 반올림하여 출력한다.

- [x] **당첨 결과 및 수익률 출력 기능**
  - [x] 등수별 당첨 개수와 금액을 출력한다.
  - [x] 출력 순서는 5등 → 1등 순으로 고정한다.
  - [x] 수익률은 퍼센트(%) 단위로 표시한다.
  - [x] 출력 예시:
    ```
    당첨 통계
    ---
    3개 일치 (5,000원) - 1개
    4개 일치 (50,000원) - 0개
    5개 일치 (1,500,000원) - 0개
    5개 일치, 보너스 볼 일치 (30,000,000원) - 0개
    6개 일치 (2,000,000,000원) - 0개
    총 수익률은 62.5%입니다.
    ```

---

## 입력값 유효성 검증

- [x] 구입 금액이 **숫자**가 아닌 경우 예외 발생.
- [x] 구입 금액이 1,000원 단위로 나누어 떨어지지 않을 경우 예외 발생.
- [x] 당첨 번호가 1~45 범위를 벗어날 경우 예외 발생.
- [x] 당첨 번호에 중복된 숫자가 존재할 경우 예외 발생.
- [x] 보너스 번호가 1~45 범위를 벗어날 경우 예외 발생.
- [x] 보너스 번호가 당첨 번호와 중복될 경우 예외 발생.

---

## 예외 처리 규칙

- [x] 모든 예외는 `IllegalArgumentException`으로 처리한다.
- [x] 예외 메시지는 반드시 `"[ERROR]"`로 시작해야 한다.
- [x] 예외 발생 시 해당 입력 단계부터 다시 입력을 받는다.
- 
---

## 테스트 항목

- [x] 구입 금액 유효성 검증 테스트  
- [x] 로또 번호 생성 시 중복/정렬 검증 테스트  
- [x] 당첨 번호 및 보너스 번호 검증 테스트  
- [x] 당첨 결과 계산 테스트 (등수별)  
- [x] 수익률 계산 및 반올림 테스트  
- [x] 예외 발생 및 재입력 처리 테스트 (입력/출력 분리)

---

## 패키지 구조
```
lotto
├─ config
│   └─ AppConfig.java
│
├─ controller
│   └─ LottoController.java
│
├─ error
│   └─ ErrorMessages.java
│
├─ model
│   ├─ generator
│   │   ├─ LottoNumberGenerator.java
│   │   └─ LottoNumberGeneratorImpl.java
│   ├─ Lotto.java
│   ├─ LottoRank.java
│   ├─ LottoResult.java
│   ├─ LottoTickets.java
│   ├─ Money.java
│   ├─ Profit.java
│   ├─ ResultEvaluator.java
│   └─ WinningLotto.java
│
├─ service
│   ├─ LottoService.java
│   └─ LottoServiceImpl.java
│
├─ util
│   ├─ LottoConstants.java
│   └─ LottoFormatter.java
│
├─ validation
│   ├─ AmountValidator.java
│   ├─ BonusNumberValidator.java
│   ├─ LottoInputParser.java
│   ├─ LottoNumberValidator.java
│   ├─ NumberListValidation.java
│   ├─ NumberValidation.java
│   └─ ValidationFacade.java
│
├─ view
│   ├─ InputView.java
│   └─ OutputView.java
│
└─ Application.java

test/java/lotto
 ├─ controller
 │   └─ LottoControllerTest.java
 │
 ├─ model
 │   ├─ generator
 │   │   └─ LottoNumberGeneratorImplTest.java
 │   ├─ LottoRankTest.java
 │   ├─ LottoResultTest.java
 │   ├─ LottoTicketsTest.java
 │   ├─ MoneyTest.java
 │   ├─ ProfitTest.java
 │   ├─ ResultEvaluatorTest.java
 │   └─ WinningLottoTest.java
 │
 ├─ service
 │   └─ LottoServiceImplTest.java
 │
 ├─ util
 │   └─ LottoFormatterTest.java
 │
 ├─ validation
 │   ├─ AmountValidatorTest.java
 │   ├─ BonusNumberValidatorTest.java
 │   ├─ LottoInputParserTest.java
 │   ├─ LottoNumberValidatorTest.java
 │   └─ ValidationFacadeTest.java
 │
 ├─ ApplicationTest.java
 └─ LottoTest.java
```

## 핵심 도메인 로직
```
odel
 ├─ Lotto               // 로또 한 장을 표현, 6개 번호 검증 및 일치 개수 계산
 ├─ WinningLotto        // 당첨 번호 + 보너스 번호 관리, 등수 평가 수행
 ├─ LottoRank           // 일치 개수와 보너스 여부에 따른 등수 및 상금 정의 (Enum)
 ├─ LottoTickets        // 여러 장의 로또를 관리하는 집합 객체
 ├─ LottoResult         // 등수별 당첨 개수 집계 및 총 상금 계산
 ├─ ResultEvaluator     // 전체 로또 결과를 평가하여 LottoResult 생성
 ├─ Money               // 구입 금액 검증 및 구매 가능한 티켓 수 계산
 ├─ Profit              // 총 상금 대비 수익률 계산
 └─ generator           // 로또 번호 생성 전략 인터페이스 및 구현체
```

```
Money → LottoTickets → Lotto → (비교) WinningLotto → LottoRank
↓
ResultEvaluator
↓
LottoResult → Profit
```


## 참고

- Java 버전: **JDK 21**
- Random API: `camp.nextstep.edu.missionutils.Randoms.pickUniqueNumbersInRange(1, 45, 6)`
- Console API: `camp.nextstep.edu.missionutils.Console.readLine()`
- 테스트 프레임워크: **JUnit5 + AssertJ**
- 출력 형식 불일치 시 **0점 처리**되므로 예시 출력과 동일하게 맞출 것.
