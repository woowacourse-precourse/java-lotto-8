# java-lotto-precourse with Inseo :P
# 로또 (Lotto)

---

## 목차
1. [3주차 입출력 요구사항](#3주차-입출력-요구사항)
2. [기획 의도](#기획-의도)
3. [디렉터리 구조](#디렉터리-구조)
4. [클래스 & 메서드 (책임 범위)](#클래스--메서드-책임-범위)
5. [기능 목록](#기능-목록)

---

## 3주차 입출력 요구사항

### 입력
1. **구입 금액**
   ```
   구입금액을 입력해 주세요.
   8000
   ```
   - 1,000원 단위로 입력
   - 1,000원으로 로또 1장 구매

2. **당첨 번호**
   ```
   당첨 번호를 입력해 주세요.
   1,2,3,4,5,6
   ```
   - 쉼표(,)로 구분된 6개의 숫자
   - 1~45 사이의 중복 없는 숫자

3. **보너스 번호**
   ```
   보너스 번호를 입력해 주세요.
   7
   ```
   - 1~45 사이의 숫자
   - 당첨 번호와 중복 불가

### 출력

1. **구매한 로또 출력**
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
   - 각 로또 번호는 오름차순 정렬

2. **당첨 통계 출력**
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
   - 등수별 당첨 개수 표시
   - 수익률은 소수점 둘째 자리에서 반올림

### 예외 처리
- 모든 예외는 `IllegalArgumentException` 발생
- 에러 메시지는 `[ERROR]` 접두사 포함
- 예외 발생 시 해당 입력부터 다시 받기

**예외 메시지 예시**
```
[ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.
[ERROR] 구입 금액은 1,000원 단위여야 합니다.
```

---

## 기획 의도

### 설계 철학
- **작은 클래스, 명확한 책임**: 각 클래스는 하나의 명확한 책임만 가질 수 있도록
- **값 객체 활용**: 불변 객체(Immutable Object)로 안정성을 확보할 수 있도록
- **계층 구조**: Domain - Service - Presentation - Controller 계층 분리를 목표로
- **테스트 가능성**: 모든 도메인 로직은 단위 테스트 작성 가능하도록 설계하기

### 실세계 모델링
실제 로또 시스템을 분석하여 객체로 표현:
- **로또 티켓**: 6개 번호로 구성된 한 장의 로또 (Lotto)
- **당첨 번호**: 6개 당첨 번호 + 1개 보너스 번호 (WinningNumbers)
- **로또 묶음**: 구매한 여러 장의 로또 (LottoTickets)
- **등수**: 1등~5등, 낙첨 (Rank)
- **발매기**: `Randoms.pickUniqueNumbersInRange()`를 사용하여 로또 발행 (LottoMachine)

---

## 디렉터리 구조

```
src/main/java/lotto/
├── Application.java                  # 프로그램 진입점
│
├── controller/
│   └── LottoController.java          # 게임 흐름 제어
│
├── domain/
│   ├── value/                         # 값 객체
│   │   └── Money.java                 # 금액 (1,000원 단위 검증)
│   │
│   ├── Lotto.java                     # 로또 티켓 (6개 번호)
│   ├── LottoTickets.java              # 여러 로또 묶음
│   ├── WinningNumbers.java            # 당첨 번호 + 보너스 번호
│   ├── Rank.java                      # 등수 Enum (1~5등, 낙첨)
│   └── WinningStatistics.java         # 당첨 통계 집계
│
├── service/
│   ├── LottoMachine.java              # 로또 발행기
│   └── ProfitCalculator.java          # 수익률 계산기
│
└── view/
    ├── InputView.java                 # 사용자 입력 처리
    └── OutputView.java                # 결과 출력 처리

src/test/java/lotto/
├── ApplicationTest.java               # 통합 테스트
│
├── domain/
│   ├── value/
│   │   └── MoneyTest.java
│   │
│   ├── LottoTest.java
│   ├── LottoTicketsTest.java
│   ├── WinningNumbersTest.java
│   ├── RankTest.java
│   └── WinningStatisticsTest.java
│
└── service/
    ├── LottoMachineTest.java
    └── ProfitCalculatorTest.java
```

---

## 클래스 & 메서드 (책임 범위)

### 1. Domain Layer (도메인 계층)

#### 1.1 값 객체 (Value Objects)

##### `Money`
**책임**: 금액을 나타내는 값 객체, 1,000원 단위 검증

**주요 메서드**
`int calculateLottoCount()` - 구매 가능한 로또 수량 계산\
`int getAmount()` - 금액 조회\

**예외 상황**
- 1,000원 단위가 아니면 `IllegalArgumentException`
- 음수 금액이면 `IllegalArgumentException`

---

#### 1.2 핵심 도메인

##### `Lotto`
**책임**: 6개의 로또 번호로 구성된 한 장의 로또 티켓

**주요 메서드**
`int countMatches(List<Integer> winning)` - 당첨 번호와 일치하는 개수 \
`boolean containsBonus(int bonus)` - 보너스 번호 포함 여부\
`List<int> getNumbers()` | 번호 목록 조회 (정렬)\

**예외 상황**
- 6개가 아니면 `IllegalArgumentException`
- 중복된 번호가 있으면 `IllegalArgumentException`
- 1~45 범위를 벗어나면 `IllegalArgumentException`

---

##### `Rank` (Enum)
**책임**: 당첨 등수 및 상금 정보 관리

**열거형 상수**
`FIRST` - 6개 - 2,000,000,000원 \
`SECOND` - 5개 - 30,000,000원(보너스 일치) \
`THIRD` - 5개 - 1,500,000원\
`FOURTH` - 4개 - 50,000원\
`FIFTH` - 3개 - 5,000원\
`NONE` - 2개 이하 - 0원

**주요 메서드**
`Rank valueOf(int matchCount, boolean bonusMatch)` - 등수 판정 (static)\
`int getPrize()` - 상금 조회 \
`boolean isWinning()` - 당첨 여부 확인\
`int getMatchCount()` - 일치 개수 조회\
`boolean isRequireBonus()` - 보너스 필요 여부 확인

---

##### `WinningNumbers`
**책임**: 당첨 번호 6개 + 보너스 번호 1개 관리

**주요 메서드**
`int countMatches(Lotto lotto)` - 일치 개수 계산 \
`boolean matchesBonus(Lotto lotto)` - 보너스 번호 일치 확인 \    

**예외 상황**
- 당첨 번호와 보너스 번호가 중복되면 `IllegalArgumentException`

---

##### `LottoTickets`
**책임**: 구매한 여러 장의 로또 티켓 묶음 (일급 컬렉션)

**주요 메서드**
`WinningStatistics generateStatistics(WinningNumbers winning)` - 당첨 통계 생성\
`int getCount()` - 로또 장수 반환\
`List<Lotto> getTickets()` - 티켓 목록 반환

---

##### `WinningStatistics`
**책임**: 당첨 내역 집계 결과 관리

**주요 메서드**
`int getTotalPrize()` - 총 당첨 금액 계산\
`int getCount(Rank rank)` - 특정 등수 당첨 개수\
`Map<Rank, int> getStatistics()` - 전체 통계 조회

---

### 2. Service Layer (서비스 계층)

##### `LottoMachine`
**책임**: 로또 발행기, 랜덤 번호 생성 및 로또 티켓 발행

**주요 메서드**
`Lotto issueLotto()` - 로또 1장 발행 (랜덤)\
`LottoTickets issueMultipleLottos(Money money)` - 금액에 맞게 여러 로또 발행 

**의존성**
- `Randoms.pickUniqueNumbersInRange(1, 45, 6)` 사용

---

##### `ProfitCalculator`
**책임**: 수익률 계산 및 포맷팅

**주요 메서드**
`double calculate(Money investment, int totalPrize)` - 수익률 계산 (반올림) 

**계산 로직**
```
수익률 = (총 당첨 금액 / 구입 금액) × 100
소수점 둘째 자리에서 반올림
```

---

### 3. Presentation Layer (뷰 계층)

##### `InputView`
**책임**: 사용자 입력 처리 및 데이터 변환

**주요 메서드**
`int readPurchaseAmount()` - 구입 금액 입력\
`List<int> readWinningNumbers()` - 당첨 번호 입력 및 파싱\
`int readBonusNumber()` - 보너스 번호 입력

**의존성**
- `camp.nextstep.edu.missionutils.Console` 사용

---

##### `OutputView`
**책임**: 결과 출력 처리

**주요 메서드**
`void printLottos(LottoTickets tickets)` - 구매한 로또 출력\
`void printStatistics(WinningStatistics stats)` - 당첨 통계 출력\
`void printProfitRate(double rate)` - 수익률 출력\
`void printError(String message)` - 에러 메시지 출력

---

### 4. Controller Layer (컨트롤러 계층)

##### `LottoController`
**책임**: 전체 게임 흐름 제어, View와 Service 연결

**주요 메서드**
`void run()` - 게임 전체 흐름 실행\
`LottoTickets purchaseLottos()` - 로또 구매 단계\
`WinningNumbers createWinningNumbers()` - 당첨 번호 입력 단계\
`void showResults()` - 결과 출력 단계

**흐름**
1. 구입 금액 입력 → 로또 발행 → 출력
2. 당첨 번호 입력 → 보너스 번호 입력
3. 당첨 통계 계산 → 수익률 계산
4. 결과 출력

---

## 기능 목록

### 로또 구매 기능
- [ ] 구입 금액을 입력받는다
  - [ ] 입력값이 숫자인지 검증한다
  - [ ] 입력값이 1,000원 단위인지 검증한다
  - [ ] 예외: 1,000원 단위가 아니면 에러 메시지 출력 후 재입력
- [ ] 구입 금액에 맞게 로또를 발행한다
  - [ ] 로또 1장 = 1,000원
  - [ ] 발행한 로또 개수를 출력한다
- [ ] 발행한 로또 번호를 출력한다
  - [ ] 각 로또는 오름차순으로 정렬하여 출력한다

### 로또 번호 생성 기능
- [ ] 1~45 사이의 중복 없는 6개 숫자를 생성한다
  - [ ] Randoms.pickUniqueNumbersInRange() 사용
- [ ] 로또 번호 유효성을 검증한다
  - [ ] 예외: 번호가 6개가 아니면 에러 발생
  - [ ] 예외: 중복된 번호가 있으면 에러 발생
  - [ ] 예외: 1~45 범위를 벗어나면 에러 발생

### 당첨 번호 입력 기능
- [ ] 당첨 번호 6개를 쉼표(,) 구분으로 입력받는다
  - [ ] 입력값을 파싱하여 숫자 리스트로 변환한다
  - [ ] 예외: 숫자가 아닌 값이 있으면 에러 메시지 출력 후 재입력
  - [ ] 예외: 6개가 아니면 에러 메시지 출력 후 재입력
  - [ ] 예외: 중복된 번호가 있으면 에러 메시지 출력 후 재입력
  - [ ] 예외: 1~45 범위를 벗어나면 에러 메시지 출력 후 재입력
- [ ] 보너스 번호 1개를 입력받는다
  - [ ] 예외: 숫자가 아니면 에러 메시지 출력 후 재입력
  - [ ] 예외: 1~45 범위를 벗어나면 에러 메시지 출력 후 재입력
  - [ ] 예외: 당첨 번호와 중복되면 에러 메시지 출력 후 재입력

### 당첨 확인 기능
- [ ] 구매한 각 로또의 당첨 내역을 확인한다
  - [ ] 당첨 번호와 일치하는 개수를 센다
  - [ ] 보너스 번호 일치 여부를 확인한다
- [ ] 일치 개수에 따라 등수를 판정한다
  - [ ] 6개 일치: 1등 (2,000,000,000원)
  - [ ] 5개 일치 + 보너스: 2등 (30,000,000원)
  - [ ] 5개 일치: 3등 (1,500,000원)
  - [ ] 4개 일치: 4등 (50,000원)
  - [ ] 3개 일치: 5등 (5,000원)
  - [ ] 2개 이하: 낙첨

### 당첨 통계 출력 기능
- [ ] 당첨 내역을 등수별로 집계한다
- [ ] 당첨 통계를 출력한다
  - [ ] 3개 일치 (5,000원) - n개
  - [ ] 4개 일치 (50,000원) - n개
  - [ ] 5개 일치 (1,500,000원) - n개
  - [ ] 5개 일치, 보너스 볼 일치 (30,000,000원) - n개
  - [ ] 6개 일치 (2,000,000,000원) - n개

### 수익률 계산 기능
- [ ] 총 당첨 금액을 계산한다
- [ ] 수익률을 계산한다
  - [ ] 수익률 = (총 당첨 금액 / 구입 금액) × 100
  - [ ] 소수점 둘째 자리에서 반올림
- [ ] 수익률을 출력한다
  - [ ] 형식: "총 수익률은 62.5%입니다."

### 예외 처리
- [ ] 모든 예외는 IllegalArgumentException 발생
- [ ] 에러 메시지는 "[ERROR]" 접두사 포함
- [ ] 예외 발생 시 해당 입력부터 재입력

---