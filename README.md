# java-lotto-precourse

# 🎰 로또 미션
로또 발매기 구현

---

## 구현 목표

- 로또 번호 자동 발행 (1~45 범위, 중복 X)
- 구입 금액 입력 → 금액만큼 로또 발행
- 당첨 번호 + 보너스 번호 입력
- 당첨 내역 및 수익률 계산 및 출력
- 예외 상황 시 `[ERROR]`로 시작하는 메시지 출력

---

## 기능 목록

### 1) 구입 금액 입력
- 사용자로부터 로또 구입 금액을 입력받는다.
- 구입 금액이 1,000원 단위가 아니면 `[ERROR]`로 시작하는 예외 메시지를 출력하고 재입력받는다.

### 2) 로또 발행
- 구입 금액에 따라 발행할 로또 수량을 계산한다. (1장 = 1,000원)
- `Randoms.pickUniqueNumbersInRange(1, 45, 6)`을 사용해 중복 없는 6개의 숫자를 생성한다.
- 생성된 로또 번호를 오름차순으로 정렬해 출력한다.
- 로또 번호 개수가 6개가 아니면 `IllegalArgumentException`을 발생시킨다.

### 3) 당첨 번호 입력
- 당첨 번호 6개를 쉼표(,) 기준으로 입력받는다.
- 숫자가 1~45 범위를 벗어나거나 중복된 경우 예외 처리한다.

### 4) 보너스 번호 입력
- 보너스 번호 1개를 입력받는다.
- 보너스 번호가 당첨 번호와 중복되면 예외 처리한다.

### 5) 당첨 결과 계산
- 사용자가 구매한 로또 번호와 당첨 번호를 비교해 등수를 판정한다.
- 당첨 조건은 `Enum (Rank)`으로 관리한다.
- 일치 개수 및 보너스 번호 여부에 따라 1~5등을 결정한다.

### 6) 수익률 계산
- 당첨 금액의 총합을 계산한다.
- 수익률 = (당첨금 총합 / 구입 금액) × 100
- 소수점 둘째 자리에서 반올림하여 출력한다.

### 7) 출력
- 발행한 로또 수량 및 각 번호를 출력한다.
- 당첨 통계를 형식에 맞게 출력한다.
- 총 수익률을 출력한다.

### 8) 예외 처리
- `[ERROR]`로 시작하는 에러 메시지를 출력한다.
- `IllegalArgumentException`, `IllegalStateException` 등 명확한 예외를 사용한다.
- 잘못된 입력 시 해당 단계부터 다시 입력받는다.

---

## 커밋 메시지 컨벤션
| 기능 | 예시 커밋 메시지 |
|------|-------------------|
| 구입 금액 입력 기능 | `feat(input): add purchase amount input with validation` |
| 로또 발행 기능 | `feat(lotto): generate lotto tickets and sort numbers` |
| 당첨 번호 입력 | `feat(input): implement winning numbers input and validation` |
| 보너스 번호 입력 | `feat(input): add bonus number input with duplication check` |
| 당첨 결과 계산 | `feat(result): calculate winning ranks based on matches` |
| 수익률 계산 | `feat(result): add profit rate calculation logic` |
| 출력 기능 | `feat(view): display lotto tickets, results, and profit rate` |
| 예외 처리 | `fix(error): handle invalid input with proper error messages` |
| 리팩토링 | `refactor(lotto): separate validation and result calculation logic` |
| 테스트 추가 | `test(lotto): add unit tests for lotto and rank calculation` |
