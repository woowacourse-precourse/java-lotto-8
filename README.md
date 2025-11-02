# java-lotto-precourse

## 구현 기능 목록

- 입력
  - 구입 금액이 1000원으로 나누어 떨어지지 않으면 예외
  - 당첨 번호는 쉼표(,)로 구분
  - 보너스 번호 입력

- 출력
  - 발행한 로또 수량 및 번호 (번호는 오름차순 정렬)
  - 당첨 내역
  - 수익률 (소수점 둘째 자리에서 반올림)

- 로또
  - 숫자 범위는 1~45
  - 1개 발행 시 중복되지 않는 6개 숫자
  - 사용자의 숫자 입력에 대한 당첨 등수 계산

- 당첨
  - 5명
    - 1등: 6개 전부 일치 (20억)
    - 2등: 5개 + 보너스 번호 일치 (3천만)
    - 3등: 5개 일치 (150만)
    - 4등: 4개 일치 (5만)
    - 5등: 3개 일치 (5천)
    - 꽝: 2개 이하 일치
  - 보너스 번호는 5개가 일치한 상황에서 2,3등을 판별하기 위해 사용

- 당첨 내역
  - 일치 개수(보너스 번호 포함)
  - 수익률 (당첨 금액 / 구입 금액)

- 구입
  - 개당 1000원
  - 구입 금액 만큼 로또 발행

## 기능 요구사항

### 로또 구매
- 구입 금액은 1,000원 단위로 입력
- 1,000원으로 나누어떨어지지 않으면 예외 발생
- 구입 금액에 해당하는 만큼 로또 발행

### 로또 번호
- 1부터 45 사이의 숫자 중 중복되지 않는 6개의 번호로 구성
- 로또 번호는 오름차순으로 정렬되어 출력

### 당첨 번호 입력
- 당첨 번호 6개를 쉼표(,)로 구분하여 입력
- 보너스 번호 1개를 별도로 입력

### 당첨 등급
| 등급 | 일치 개수 | 조건 | 당첨 금액 |
|------|-----------|------|-----------|
| 1등 | 6개 | - | 2,000,000,000원 |
| 2등 | 5개 | 보너스 번호 일치 | 30,000,000원 |
| 3등 | 5개 | - | 1,500,000원 |
| 4등 | 4개 | - | 50,000원 |
| 5등 | 3개 | - | 5,000원 |
| 꽝 | 2개 이하 | - | 0원 |

### 결과 출력

- 구매한 로또 수량 및 번호 출력
- 당첨 내역 출력 (일치 개수, 보너스 일치 여부, 당첨 금액, 당첨 개수)
- 수익률 출력 (소수점 둘째 자리에서 반올림)

## 주요 구현 사항

### 도메인 계층

- **Lotto**: 로또 티켓의 유효성 검증 및 당첨 등급 판정
- **Lottos**: 로또 컬렉션 관리 및 당첨 결과 집계
- **LottoOrder**: 로또 구매 프로세스 관리 (금액 검증, 티켓 발행)
- **WinningRank**: 당첨 등급별 기준과 상금을 열거형으로 정의
- **WinningResult**: 당첨 통계 및 수익률 계산 담당

각 도메인 객체는 자신의 데이터를 스스로 관리하며, 불변 객체로 설계했습니다.

### 예외 처리 계층 구조

모든 커스텀 예외는 `LottoException`을 상속받는 계층 구조로 설계하였습니다:

```
IllegalArgumentException
    └── LottoException (추상 클래스)
        ├── InvalidNumberFormatException      # 입력값이 숫자가 아닌 경우
        ├── InvalidLottoSizeException         # 로또 번호가 6개가 아닌 경우
        ├── DuplicateLottoNumberException     # 중복된 번호가 있는 경우
        └── InvalidPurchaseAmountException    # 구입 금액이 1000원 배수가 아닌 경우
```

`LottoException`은 모든 예외 메시지 앞에 `[ERROR]` 접두사를 자동으로 추가하도록 구현했습니다.

### 테스트 설계

`NumberPicker` 인터페이스를 도입하여 의존성 주입이 가능하도록 설계하였습니다:

- **프로덕션 코드**: `RandomNumberPicker`를 사용하여 실제 랜덤 번호 생성
- **테스트 코드**: `MockNumberPicker`를 사용하여 예측 가능한 번호 생성

```java
// 프로덕션 코드
Lottos lottos = new Lottos(count, new RandomNumberPicker());

// 테스트 코드
Lottos lottos = new Lottos(count, new MockNumberPicker());
```

## 프로젝트 구조

```
src/main/java/lotto/
├── Application.java                          # 애플리케이션 진입점
├── controller/
│   └── LottoController.java                  # 애플리케이션 흐름 제어
├── domain/
│   ├── lotto/
│   │   ├── Lotto.java                        # 개별 로또 티켓 (6개 번호)
│   │   ├── LottoOrder.java                   # 로또 구매 주문
│   │   └── Lottos.java                       # 로또 티켓 컬렉션
│   ├── numberpicker/
│   │   ├── NumberPicker.java                 # 번호 생성 전략 인터페이스
│   │   └── RandomNumberPicker.java           # 랜덤 번호 생성 구현체
│   └── winning/
│       ├── WinningRank.java                  # 당첨 등급 (1등~5등, 꽝)
│       └── WinningResult.java                # 당첨 결과 및 수익률 계산
├── io/
│   ├── InputView.java                        # 사용자 입력 처리
│   └── OutputView.java                       # 결과 출력 처리
└── exception/
    ├── LottoException.java                   # 커스텀 예외 기본 클래스
    ├── InvalidNumberFormatException.java     # 숫자 형식 오류
    ├── InvalidLottoSizeException.java        # 로또 번호 개수 오류
    ├── DuplicateLottoNumberException.java    # 중복 번호 오류
    └── InvalidPurchaseAmountException.java   # 구입 금액 오류
```
