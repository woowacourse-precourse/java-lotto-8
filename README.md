# java-lotto-precourse

### 1. 도메인 모델

#### Lotto (로또 번호)
- **책임**: 6개의 중복되지 않는 1~45 사이의 번호 보유
- **검증**: 번호가 정확히 6개인지, 1~45 범위 내인지, 중복되지 않는지 검증
- **기능**: 다른 번호와 일치하는 개수 계산, 특정 번호 포함 여부 확인

#### Money (금액)
- **책임**: 로또 구매 금액 표현
- **검증**: 1,000원 단위인지, 양수인지 검증
- **기능**: 구매 가능한 로또 수량 계산

#### Rank (당첨 등수)
- **책임**: 각 등수별 당첨 조건과 상금 정의
- **기능**: 일치 개수와 보너스 일치 여부로 등수 판별

#### WinningNumbers (당첨 번호)
- **책임**: 당첨 번호 6개와 보너스 번호 1개 보유
- **검증**: 당첨 번호와 보너스 번호가 중복되지 않는지 검증
- **기능**: 구매한 로또와 비교하여 등수 판별

#### LottoTickets (로또 묶음)
- **책임**: 구매한 여러 장의 로또 보유
- **기능**: 로또 수량 반환, 전체 로또 목록 반환

#### WinningStatistics (당첨 통계)
- **책임**: 각 등수별 당첨 개수 보유
- **기능**: 총 상금 계산, 수익률 계산

### 2. 서비스 계층

#### LottoService
- **기능**: 금액에 맞는 로또 발행 (랜덤 번호 생성)

### 3. 입출력 계층

#### InputView
- **기능**: 구입 금액, 당첨 번호, 보너스 번호 입력 요청 및 파싱

#### OutputView
- **기능**: 구매 로또, 당첨 통계, 수익률 출력

#### InputFacade
- **책임**: 입력 검증 및 재시도 로직 집약화
- **기능**: 잘못된 입력 시 에러 메시지 출력 후 재입력

#### LottoController
- **책임**: 전체 게임 흐름 제어
- **기능**: 입력 → 로또 발행 → 당첨 확인 → 결과 출력

## 패키지 구조
```
src
├── main
│   └── java
│       └── lotto
│           ├── Application.java
│           ├── controller
│           │   └── LottoController.java
│           ├── domain
│           │   ├── Lotto.java
│           │   ├── LottoTickets.java
│           │   ├── Money.java
│           │   ├── Rank.java
│           │   ├── WinningNumbers.java
│           │   └── WinningStatistics.java
│           ├── service
│           │   └── LottoService.java
│           └── view
│               ├── InputFacade.java
│               ├── InputView.java
│               └── OutputView.java
└── test
    └── java
        └── lotto
            ├── LottoTest.java
            ├── LottoTicketsTest.java
            ├── MoneyTest.java
            ├── RankTest.java
            ├── WinningNumbersTest.java
            └── WinningStatisticsTest.java
```
