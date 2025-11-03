# 로또 발매기

로또 번호를 발행하고 당첨 결과를 계산하는 프로그램입니다.


## 주요 기능

1. 로또 구매 금액 입력 및 검증
2. 구매 금액에 따른 로또 자동 발행
3. 당첨 번호 및 보너스 번호 입력
4. 당첨 등급 판정 (1등~5등)
5. 당첨 통계 및 수익률 계산

## 프로젝트 구조

```
src/main/java/lotto/
├── Application.java          # 프로그램 진입점
├── Lotto.java               # 로또 번호 검증 및 관리
├── LottoRank.java           # 당첨 등급 Enum
├── PurchaseAmount.java       # 구매 금액 검증 및 관리
├── InputValidator.java       # 입력값 검증 유틸리티
├── InputHandler.java         # 사용자 입력 처리
├── LottoGenerator.java      # 로또 발행
├── LottoPrinter.java         # 로또 출력
├── WinningCalculator.java   # 당첨 등급 판정
├── WinningResult.java        # 당첨 결과 관리
├── ProfitCalculator.java    # 수익률 계산
└── ResultPrinter.java       # 결과 출력
```

## 기능 상세 설명

### 1. 로또 번호 검증 및 관리

**클래스**: `Lotto`

**주요 기능**:
- 로또 번호 검증 (개수, 범위, 중복 체크)
- 번호 오름차순 정렬
- 당첨 번호와의 일치 개수 계산
- 번호 포함 여부 확인

**검증 규칙**:
- 번호 개수: 정확히 6개
- 번호 범위: 1 ~ 45
- 중복 불가

**주요 메서드**:
- `getNumbers()`: 로또 번호 리스트 반환
- `countMatchingNumbers(Lotto)`: 일치하는 번호 개수 계산
- `contains(int)`: 특정 번호 포함 여부 확인

---

### 2. 당첨 등급 정의

**클래스**: `LottoRank` (Enum)

**등급별 기준**:
- **1등 (FIRST)**: 6개 번호 일치 - 2,000,000,000원
- **2등 (SECOND)**: 5개 번호 + 보너스 번호 일치 - 30,000,000원
- **3등 (THIRD)**: 5개 번호 일치 - 1,500,000원
- **4등 (FOURTH)**: 4개 번호 일치 - 50,000원
- **5등 (FIFTH)**: 3개 번호 일치 - 5,000원
- **낙첨 (NONE)**: 3개 미만 일치 - 0원

**주요 메서드**:
- `findRank(int matchCount, boolean hasBonus)`: 일치 개수와 보너스 여부로 등급 찾기
- `getPrize()`: 상금 반환
- `getDescription()`: 등급 설명 문자열 반환

---

### 3. 구매 금액 관리

**클래스**: `PurchaseAmount`

**주요 기능**:
- 구매 금액 검증
- 로또 구매 개수 계산

**검증 규칙**:
- 최소 금액: 1,000원 이상
- 로또 가격: 1,000원 단위로만 구매 가능

**주요 메서드**:
- `getLottoCount()`: 구매 가능한 로또 개수 반환
- `getAmount()`: 구매 금액 반환

---

### 4. 입력값 검증

**클래스**: `InputValidator`

**주요 기능**:
- 구매 금액 파싱 및 검증
- 보너스 번호 파싱 및 검증
- 보너스 번호 범위 및 중복 검증

**검증 규칙**:
- 구매 금액: 숫자여야 함
- 보너스 번호: 1 ~ 45 범위, 당첨 번호와 중복 불가

**주요 메서드**:
- `parsePurchaseAmount(String)`: 구매 금액 파싱
- `parseBonusNumber(String)`: 보너스 번호 파싱
- `validateBonusNumber(int, Lotto)`: 보너스 번호 검증

---

### 5. 사용자 입력 처리

**클래스**: `InputHandler`

**주요 기능**:
- 사용자 입력 받기 (`Console.readLine()` 사용)
- 입력 오류 시 재입력 처리
- 입력값 파싱 및 검증

**처리 흐름**:
1. 구매 금액 입력
2. 당첨 번호 입력 (쉼표로 구분)
3. 보너스 번호 입력

**에러 처리**:
- `IllegalArgumentException` 발생 시 에러 메시지 출력 후 재입력

**주요 메서드**:
- `readPurchaseAmount()`: 구매 금액 입력 및 검증
- `readWinningNumbers()`: 당첨 번호 입력 및 검증
- `readBonusNumber(Lotto)`: 보너스 번호 입력 및 검증

---

### 6. 로또 발행

**클래스**: `LottoGenerator`

**주요 기능**:
- 랜덤 번호를 이용한 로또 발행
- `Randoms.pickUniqueNumbersInRange()` 사용

**발행 규칙**:
- 1 ~ 45 범위에서 중복 없는 6개 번호 선택
- 번호는 오름차순으로 정렬되어 저장됨

**주요 메서드**:
- `generateLottos(int)`: 지정된 개수만큼 로또 발행

---

### 7. 로또 출력

**클래스**: `LottoPrinter`

**주요 기능**:
- 발행된 로또 목록 출력
- 구매 개수 안내

**출력 형식**:
```
8개를 구매했습니다.
[8, 21, 23, 41, 42, 43]
[3, 5, 11, 16, 32, 38]
...
```

**주요 메서드**:
- `printLottos(List<Lotto>)`: 로또 목록 출력

---

### 8. 당첨 등급 판정

**클래스**: `WinningCalculator`

**주요 기능**:
- 각 로또의 당첨 등급 판정
- 당첨 번호와 보너스 번호를 비교하여 등급 결정

**판정 로직**:
1. 일치하는 번호 개수 계산
2. 보너스 번호 포함 여부 확인
3. `LottoRank.findRank()`로 등급 찾기

**주요 메서드**:
- `calculate(List<Lotto>, Lotto, int)`: 전체 로또의 당첨 등급 계산

---

### 9. 당첨 결과 관리

**클래스**: `WinningResult`

**주요 기능**:
- 각 로또의 당첨 등급 저장
- 등급별 당첨 개수 집계
- 총 상금 계산

**주요 메서드**:
- `addRank(LottoRank)`: 당첨 등급 추가
- `getCount(LottoRank)`: 특정 등급의 당첨 개수 반환
- `getTotalPrize()`: 총 상금 반환

---

### 10. 수익률 계산

**클래스**: `ProfitCalculator`

**주요 기능**:
- 총 상금과 구매 금액을 기반으로 수익률 계산
- 소수점 둘째 자리에서 반올림

**계산 공식**:
```
수익률 = (총 상금 / 구매 금액) × 100
```

**반올림 규칙**:
- 소수점 둘째 자리에서 반올림하여 첫째 자리까지 표시

**주요 메서드**:
- `calculateProfitRate(long, int)`: 수익률 계산

---

### 11. 결과 출력

**클래스**: `ResultPrinter`

**주요 기능**:
- 당첨 통계 출력
- 수익률 출력

**출력 형식**:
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

**주요 메서드**:
- `printStatistics(WinningResult)`: 당첨 통계 출력
- `printProfitRate(double)`: 수익률 출력

---

### 12. 메인 프로그램

**클래스**: `Application`

**프로그램 흐름**:
1. 구매 금액 입력 받기
2. 로또 발행 및 출력
3. 당첨 번호 입력 받기
4. 보너스 번호 입력 받기
5. 당첨 결과 계산
6. 통계 및 수익률 출력



