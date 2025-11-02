# java-lotto-precourse

## 로또 발매기

간단한 로또 발매기를 구현한다.

1. 사용자는 구입 금액을 입력한다.
    - 금액은 1,000원 단위로 입력해야 하며, 1,000원당 로또 1장을 발행한다.
2. 1장의 로또는 **1~45 범위의 중복되지 않는 6개의 숫자**로 구성된다.
3. 당첨 번호 6개와 보너스 번호 1개를 입력받아 당첨 결과를 계산한다.
4. 당첨 내역과 수익률을 출력한다.
5. 잘못된 입력 시 `[ERROR]`로 시작하는 메시지를 출력하고 해당 입력부터 다시 받는다.

---

# 기능 구현 목록

## View

### 1. 입력 (InputView)
- [x] 구입 금액을 입력받는다
    - [x] 안내 문구를 출력한다 (`구입금액을 입력해 주세요.`)
    - [x] Console.readLine()으로 입력받는다
    - [x] 입력 문자열을 그대로 반환한다
- [x] 당첨 번호를 입력받는다
    - [x] 안내 문구 출력 (`당첨 번호를 입력해 주세요.`)
    - [x] 입력 문자열을 반환한다
- [x] 보너스 번호를 입력받는다
    - [x] 안내 문구 출력 (`보너스 번호를 입력해 주세요.`)
    - [x] 입력 문자열을 반환한다

### 2. 출력 (OutputView)
- [x] 발행된 로또 수량을 출력한다 (`N개를 구매했습니다.`)
- [x] 각 로또의 번호를 오름차순으로 출력한다 (`[1, 3, 5, 14, 22, 45]`)
- [x] 당첨 통계를 출력한다
    - [x] “3개 일치 (5,000원) - X개” 형식으로 5등~1등 순서대로 출력
    - [x] “총 수익률은 X%입니다.” 출력 (소수 둘째 자리 반올림)
- [x] 예외 발생 시 `[ERROR]`로 시작하는 메시지를 출력한다

---

## Model

### 1. 검증 기능 (Validator)
- 입력 형식 및 비즈니스 규칙에 따른 유효성 검증을 담당한다
- [x] 구입 금액 검증
    - [x] null, 빈 문자열, 공백 입력 시 예외 발생
    - [x] 숫자 형식 아닐 경우 예외 발생
    - [x] 0 이하 금액일 겨웅 예외 발생
    - [x] 1,000원 단위가 아닐 경우 예외 발생
- [x] 당첨 번호 검증
    - [x] 숫자 6개가 아닐 경우 예외 발생
    - [x] 숫자 형식이 아닐 경우 예외 발생
    - [x] 범위(1~45) 위반 시 예외 발생
    - [x] 중복 번호 존재 시 예외 발생
- [x] 보너스 번호 검증
    - [x] 숫자 형식이 아닐 경우 예외 발생
    - [x] 범위(1~45) 위반 시 예외 발생
    - [x] 당첨 번호와 중복 시 예외 발생

---

### 2. 도메인 핵심 로직 (Model)

#### (1) Lotto
- [x] 로또 한 장(6개 숫자)을 나타냄
- [x] 생성자에서 숫자 개수 검증 (6개 미만/초과 시 예외)
- [x] 내부 번호 중복 검증
- [x] 번호는 1~45 범위의 정수만 허용

#### (2) Lottos
- [x] 여러 장의 Lotto를 보관
- [x] 구매 수량과 금액을 계산
- [x] 각 로또를 순회하며 당첨 결과 계산
- [x] 결과를 LottoResult로 반환

#### (3) WinningLotto
- [x] 당첨 번호 6개와 보너스 번호 1개를 보유
- [x] 생성 시 중복 검증 수행
- [x] 특정 Lotto와의 일치 개수 및 보너스 여부를 계산

#### (4) Rank (Enum)
- [x] 등수(1~5등)와 상금 정보를 정의
- [x] matchCount, bonus 여부로 Rank 결정
- [x] 상금 금액을 반환

#### (5) LottoResult
- [x] 등수별 당첨 개수를 저장
- [x] 전체 당첨금 합계를 계산
- [x] 수익률을 계산 (소수 둘째 자리 반올림)
- [x] 등수별 결과를 통계용 문자열 형태로 변환

#### (6) LottoMachine
- [x] 입력 금액을 받아 구매 수량을 계산
- [x] NumberGenerator 전략을 사용해 로또 발행
- [x] Lottos 반환

#### (7) NumberGenerator
- [x] 1~45 범위에서 중복되지 않은 6개의 숫자를 반환하는 메서드 제공
- 구현체:
  - [x] RandomNumberGenerator: `Randoms.pickUniqueNumbersInRange(1, 45, 6)` 사용
  - [x] FixedNumberGenerator: 테스트용 고정값 반환

---

## Controller

### LottoController
- 전체 게임의 흐름을 제어
    - [x] 구입 금액 입력 → 검증
    - [x] LottoMachine으로 로또 발행
    - [x] 발행 결과를 OutputView로 출력
    - [x] 당첨 번호 및 보너스 번호 입력 → 검증
    - [x] WinningLotto 생성
    - [x] Lottos와 WinningLotto 비교하여 LottoResult 생성
    - [x] 결과 출력 (등수별 통계 + 수익률)
- [x] 예외 발생 시 `[ERROR]` 메시지 출력 후 재입력

---
# 프로젝트 구조

```
lotto
├─ application
│  └─ Application.java          // main() 시작점
├─ controller
│  └─ LottoController.java      // 전체 게임 흐름 제어
├─ view
│  ├─ InputView.java            // 입력 담당
│  └─ OutputView.java           // 출력 담당
├─ domain
│  ├─ ticket
│  │  ├─ Lotto.java             // 로또 한 장
│  │  ├─ LottoNumber.java       // 숫자 VO (1~45 검증)
│  │  └─ Lottos.java            // 로또 구매 목록
│  ├─ draw
│  │  ├─ WinningLotto.java      // 당첨 번호 + 보너스 번호
│  │  └─ Rank.java              // Enum (등수, 상금)
│  ├─ service
│  │  ├─ LottoMachine.java      // 로또 발행기
│  │  └─ LottoResult.java       // 당첨 통계, 수익률 계산
│  └─ generator
│     ├─ NumberGenerator.java       // 인터페이스
│     ├─ RandomNumberGenerator.java // 랜덤 구현체
│     └─ FixedNumberGenerator.java  // 테스트용 고정 숫자 생성기
├─ util
│  └─ ExceptionMessages.java    // 에러 메시지 상수
└─ validation
   └─ Validator.java            // 입력값 검증
```
