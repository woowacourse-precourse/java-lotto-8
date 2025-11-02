# java-lotto-precourse

---
# 3주차 프리코스 미션 : 로또


## 📝 구현 기능 목록

### 1. 로또 입력 검증
- [x] **로또 구입 금액 검증**
    - 1000원 단위가 아닐 경우: `IllegalArgumentException`
    - 숫자 입력이 아닌 경우: `IllegalArgumentException`
- [x] **당첨 번호 검증**
    - 정규식(`^\\d+(,\\d+){5}$`)에 맞지 않을 경우: `IllegalArgumentException`
    - 당첨 번호가 1~45 범위를 벗어날 경우: `IllegalArgumentException`
    - 당첨 번호에 중복된 숫자가 존재할 경우: `IllegalArgumentException`
- [x] **보너스 번호 검증**
    - 숫자가 아닐 경우(정규식으로 검증): `IllegalArgumentException`
    - 1~45 범위를 벗어날 경우: `IllegalArgumentException`

---

### 2. 로또 발행
- [x] 입력한 금액에 따라 로또를 발행한다. (1000원 → 1장)
- [x] 각 로또 번호는 1~45 범위의 중복되지 않는 6개의 숫자이다.
- [x] 발행된 로또 번호는 오름차순으로 정렬하여 출력한다.

---

### 3. 당첨 번호 비교
- [x] 사용자가 입력한 당첨 번호와 보너스 번호를 기준으로 발행된 로또와 비교한다.
- [x] 일치하는 번호의 개수를 계산하고 Map에 저장한다.
- [x] 5개 일치 + 보너스 번호 일치 시 (`FIVE_BONUS_MATCH`) 처리한다.

---

### 4. 당첨 결과 및 수익률 계산
- [x] 일치 개수에 따른 등수(`WinningRank`)별 당첨 개수를 계산한다.
- [x] 전체 구매 금액 대비 수익률을 계산한다.
- [x] 결과를 형식에 맞게 출력한다.

---

### 5. 예외 처리 및 재시도
- [x] 잘못된 입력 시 `[ERROR]` 메시지를 출력 후 재입력 요청
- [x] 모든 입력 로직은 `RetryProxyInput`을 통해 재시도 로직을 일괄 적용


