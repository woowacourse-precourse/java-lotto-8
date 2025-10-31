# java-lotto-precourse
---

# 요구사항 분석

- 이 애플리케이션은 사용자가
```
  로또 구입 금액,
  당첨 번호(1등 번호를 사용자가 지정),
  보너스 번호
```
를 입력하면
  ```
  로또 구입 금액을 통해 구매 가능한 로또 티켓 장수를 계산하고,
  티켓 별로 무작위 숫자 6개를 발급하며(오름차순),
  사용자가 입력한 당첨 번호에 따른 당첨 결과를 출력하고,
  총 수익률을 계산해주는
  ```
애플리케이션 이다

- 사용자는 구입 금액을 입력할 수 있다
    - 구입 금액은 1,000원 단위로 입력 받으며 나누어 떨어지지 않으면 예외 처리한다
    - 구입 금액은 반드시 전액 소진된다, 8,000 -> 반드시 8장
- 사용자는 당첨 번호를 입력할 수 있다
    - 당첨 번호란 1등 번호를 지정하는 것을 말한다
    - 번호는 쉼표를 기준으로 입력 받는다
    - 번호는 1 부터 45 사이의 숫자다
    - 번호는 중복되지 않아야 한다
- 사용자는 보너스 번호를 입력할 수 있다
    - 보너스 번호 는 당첨 번호와 중복되지 않은 1부터 45 사이의 숫자이다
- 로또 티켓 한장의 가격은 1,000 원 이다
- 로또 당첨은 1등부터 5등까지 존재한다
    - 1등, 6개 번호 일치
        - 2,000,000,000 원
    - 2등, 5개 번호 일치, 보너스 번호 일치
        - 30,000,000 원
    - 3등, 5개 번호 일치
        - 1,500,000 원
    - 4등, 4개 번호 일치
        - 50,000 원
    - 5등, 3개 번호 일치
        - 5,000원
    - 꽝
        - 0 원

## 도메인 규칙

- [x] 구입 금액
  - [x] 구입 금액은 항상 1,000원 단위 이다(Money)
    - [x] 구입 금액은 양수여야 한다
    - [x] 구입 금액은 0 일 수 없다
  - [x] 구입 금액은 숫자여야 한다
- [x] 로또
  - [x] 로또 번호는 6개여야 한다
  - [x] 각 숫자는 1부터 45 사이의 숫자이다
  - [x] 6개의 번호는 각자 중복되지 않아야 한다
  - [x] 번호는 오름차순으로 생성한다
- [ ] 1등 번호
  - [ ] `","` 로 분리되어야 한다
- [ ] 보너스 번호
  - [ ] 1부터 45 사이의 숫자이다
  - [ ] 1등 번호의 번호들과 중복되지 않아야 한다
- [ ] 예외
  - [ ] `"[ERROR] "` 예외 메시지 문구를 포함한다
  - [ ] `IllegalArgumentException` 외의 예외도 활용한다
- [ ] 통계
  - [ ] 수익률은 소수점 둘째 자리에서 반올림한다

## 프로그래밍 규칙
- [ ] 기타 코드 작성법
  - [ ] 인덴트를 2까지 허용한다
  - [ ] 3항 연산자를 쓰지 않는다
  - [ ] 함수가 한 가지 일만 하도록 한다
    - [ ] 함수의 길이가 15라인을 넘지 않도록 한다
  - [ ] 테스트 코드를 작성한다
  - [x] Enum 클래스를 활용한다
  - [ ] `else, switch` 문을 금지한다

# 도메인 용어 사전
| 요구사항  | 도메인용어 | 설명                                                          |
| ----- | ----- | ----------------------------------------------------------- |
| 당첨 번호 | 1등 번호 | '당첨 번호'가 '당첨을 기대하는 발급받은 티켓 번호' 와 헷갈릴 수 있어 '1등 번호' 로 칭하도록 한다 |


# 절차적 정리

1. `Application` 프로그램 진입
2. `Application` 이 `LottoController` 에게 `run()` 요청
    1. `LottoController` 는 `InputView` 에게 구입금액 입력 처리를 요청
        1. `InputView` 는 사용자에게 안내 프롬프트를 출력, 입력값을 받아 리턴
    2. `LottoController` 는 `Parser` 에게 숫자로 변환 요청
        1. `Parser` 는 문자열이 숫자가 맞는지 검증하고 숫자로 변환해서 반환
    3. `LottoController` 는 `LottoService` 에게 금액 저장을 요청
        1. `LottoService` 는 전달받은 금액으로 `Money` 를 생성
            1. `Money` 는 금액이 1,000원 단위 인지 검증
        2. `LottoService` 는 `Wallet` 객체를 생성
        3. `LottoService` 는 `WalletRepository` 에게 `Wallet` 저장을 요청
    4.  `LottoController` 는 `LottoService` 에게 로또 구매를 요청
        1. `LottoService` 는 `WalletRepository` 에게 `Wallet` 객체 조회 요청
        2. `LottoService` 는 `Wallet` 에게 구매 가능 티켓 장수 계산을 요청
        3. `LottoService` 는 `LottoMachine` 에게 `Lottos` 발급 요청
        4. `LottoService` 는 `Wallet` 에게 금액 차감을 요청
        5. `LottoService` 는 `WalletRepository` 에게 차감된 `Wallet` 저장 요청
        6. `LottoService` 는 `LottoRepository` 에게 `Lottos` 저장 요청
    5. `LottoController` 는 `OutputView` 에게 발급된 로또 티켓 출력 요청
    6. `LottoController` 는 `InputView` 에게 1등 번호 입력 처리를 요청
        1. `InputView` 는 사용자에게 안내 프롬프트를 출력, 입력값을 받아 리턴
    7. `LottoController` 는 `Parser` 에게 숫자로 변환 요청
        1. `Parser` 는 문자열이 숫자가 맞는지 검증하고 "," 로 분해하여 숫자로 변환해서 반환
    8. `LottoController` 는 `InputView` 에게 보너스 번호 입력 처리를 요청
        1. `InputView` 는 사용자에게 안내 프롬프트를 출력, 입력값을 받아 반환
    9. `LottoController` 는 `Parser` 에게 숫자로 변환 요청
        1. `Parser` 는 문자열이 숫자가 맞는지 검증하고 숫자로 변환해서 반환
    10. `LottoController` 는 `LottoService` 에게 통계 결과 요청
        1. `LottoService` 는 `WalletRepository` 에게 `Wallet` 객체 조회 요청
        2. `LottoService` 는 `Wallet` 에게 초기 투자 금액 요청
        3. `LottoService` 는 `WinningLotto` 생성
        4. `LottoService` 는 `LottoRepository` 에게 티켓 조회 요청
        5. `LottoService` 는 `WinningStatisticsCalculator` 에게 통계 요청 후 반환
    12. `LottoController` 는 `OutputView` 에게 통계 출력 요청

# 디렉토리 구조

```
lotto/ 
│ 
├── Application.java
│ 
├── controller/ 
│    ├── LottoController.java 
│    ├── Parser.java
│    └── dto/ 
│        └── StatisticsDto.java
│        └── LottosDto.java 
│
├── domain/ 
│    ├── Lotto.java 
│    ├── Lottos.java
│    ├── WinningLotto.java 
│    ├── Money.java 
│    ├── Wallet.java 
│    ├── Rank.java
│    ├── Statistics.java
│    │ 
│    ├── WinningStatisticsCalculator.java
│    │ 
│    └── repository/ 
│        ├── LottoRepository.java (Interface)
│        └── WalletRepository.java (Interface)
│ 
├── service/
│    ├── LottoService.java 
│    └── LottoMachine.java 
│
├── data/ 
│    ├── InMemoryLottoRepository.java 
│    └── InMemoryWalletRepository.java 
│
└── view/ 
    ├── InputView.java 
    └── OutputView.java

```

# 핵심 개념

## Presentation Layer
- `LottoController` : 애플리케이션의 전체 흐름 처리
    - `run()`
- `InputView` : 사용자에게 안내 프롬프트로 입력을 요청하고 받아 반환
    - `String <- readMoneyInput()`
    - `String <- readWinningLottoInput()`
    - `String <- readBonusNumberInput()`
- `OutputView` : 사용자에게 결과를 출력해 보여줌
    - `printPurchasedLottos(LottosDto lottosDto)`
    - `printStatistics(StatisticsDto statisticsDto)`
- `LottoParser` : 사용자에게 입력받은 원시 문자열을 도메인에 맞게 가공
    - `List<Integer> <- parseToInteger(String userInput)`
    - `List<String> <- parseWithDelimiter(String userInput)`
- `LottosDto` : 로또 티켓 DTO
- `StatisticsDto` : 통계 결과 DTO

## Application Layer
- `LottoService` : 비즈니스 전체 흐름 처리
    - `saveMoney(Integer money)`
    - `buyLotto()`
    - `StatisticsDto <- calculateStatistics(List<Integer> winningNumbers, int bonusNumber)`
- `LottoMachine` : 외부 API 와 협력해 로또 발급 객체 생성 담당

## Domain Layer
- `Money` : 돈을 나타내는 VO
- `Wallet` : 돈을 관리하는 객체
- `Lottos` : 발급된 로또들을 관리하는 객체
- `Lotto` : 로또 티켓 1장을 나타내는 객체
- `WinningLotto` : 1등 번호와 보너스 번호를 나타내는 객체
- `Rank` : 당첨 등수와 상금에 관한 객체, `Enum`
- `WinningStatisticsCalculator` : 통계 계산을 처리하는 객체

- `LottoRepository` : 구매한 로또 정보를 저장할 인터페이스
- `WalletRepository` : 지갑을 저장할 인터페이스

## Data
- `InMemoryLottoRepository` : `LottoRepository` 구현체
- `InMemoryWalletRepository` : `WalletRepository` 구현체
