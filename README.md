# java-lotto-precourse

# 로또

사용자가 입력한 금액에 따라 여러 장의 로또를 발행하고,

당첨 번호 및 보너스 번호를 입력받아 당첨 내역과 수익률을 계산하는 콘솔 기반 프로그램입니다.

---

## 기능 목록

### 1. 금액 입력

- 정수가 아닌 값이 들어올 경우 잘못된 값으로 예외처리
- `InputView`, `Validator`

### 2. 로또 발행

- 로또 번호의 숫자 범위는 1~45까지
- 로또는 중복되지 않은 6개의 숫자를 뽑음
- 1000원당 1장을 뽑고, 주어진 금액만큼 로또를 발행
- 구입 금액은 1,000원 단위로 입력 받으며 1,000원으로 나누어 떨어지지 않는 경우 예외 처리
- 로또 1장의 가격은 1,000원
- 발행된 로또들을 콘솔에 출력
- 로또 번호는 오름차순으로 정렬하여 출력
- `OutputView`, `Lotto`, `Lottos`, `LottoGenerator`

### 3. 당첨 번호 입력

- 로또 당첨 번호인 중복되지 않은 숫자 6개와 보너스 번호 1개를 입력 받음
- 번호는 쉼표(`,`)를 기준으로 구분
- 로또 번호의 숫자 범위는 1~45까지
- `InputView`, `Validator`

### 4. 결과 비교

- 발행된 로또들과 당첨 번호를 비교하여 당첨 내역 계산
- 당첨은 1등부터 5등까지, 당첨 기준과 금액은
  - 1등: 6개 번호 일치 / 2,000,000,000원
  - 2등: 5개 번호 + 보너스 번호 일치 / 30,000,000원
  - 3등: 5개 번호 일치 / 1,500,000원
  - 4등: 4개 번호 일치 / 50,000원
  - 5등: 3개 번호 일치 / 5,000원
- 당첨 내역을 출력
- `OutputView` ,`LottoResultCalculator` , `LottoRank`

### 5. 수익률 계산

- 총 당첨 금액을 구입 금액으로 나누어 수익률을 계산
- 수익률은 소수점 둘째 자리에서 반올림
- 수익률 출력
- 수익률 출력은 소수점 둘째 자리에서 반올림해서 `%` 단위로 표시
- `OutputView` , `ProfitCalculator`

### 6. 전체 제어

- 프로그램의 전체 실행 흐름(입력 → 처리 → 출력)을 제어
- `LottoController`, `Application`

---

## 파일 구조

```jsx
main.lotto
 ┣ Application.java
 ┣ controller
 ┃ ┗ LottoController.java
 ┣ domain
 ┃ ┣ ErrorMessages.java
 ┃ ┣ Lotto.java
 ┃ ┣ Lottos.java
 ┃ ┣ LottoGenerator.java
 ┃ ┣ LottoRank.java
 ┃ ┣ LottoResultCalculator.java
 ┃ ┗ ProfitCalculator.java
 ┣ view
 ┃ ┣ InputView.java
 ┃ ┗ OutputView.java
 ┗ util
    ┗ Validator.java
```