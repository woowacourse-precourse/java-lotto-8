# java-lotto-precourse

## 기능 요구 사항

- 처음엔 로또 구매 금액을 입력받음
    - 로또 가격은 1,000원
- 1~45 사이의 서로 다른 6개의 숫자를 랜덤으로 생성하는 로또 번호 생성
- 당첨 번호를 사용자에게 입력받음
    - 보너스 번호를 포함하여 7개의 숫자를 입력받음
- 잘못된 입력에 대해 예외 처리
    - `IllegalArgumentException`을 발생
    - `[ERROR]`로 시작하는 에러 메시지를 출력 후 그 부분부터 입력을 다시 받는다.
    - `Exception`이 아닌 `IllegalArgumentException`, `IllegalStateException` 등과 같은 명확한 유형을 처리

## 입출력 요구 사항

### 입력

- 1000원 단위의 초기 금액
- 쉼표 기준의 당첨 숫자
- 보너스 숫자

### 출력

- 오름차순 정렬된 숫자
- 당첨 통계 및 수익률
    - , 로 단위 구분 및 소수점 2자리수에서 반올림

### **실행 결과 예시**

```prolog
구입금액을 입력해 주세요.
8000

8개를 구매했습니다.
[8, 21, 23, 41, 42, 43]
[3, 5, 11, 16, 32, 38]
[7, 11, 16, 35, 36, 44]
[1, 8, 11, 31, 41, 42]
[13, 14, 16, 38, 42, 45]
[7, 11, 30, 40, 42, 43]
[2, 13, 22, 32, 38, 45]
[1, 3, 5, 14, 22, 45]

당첨 번호를 입력해 주세요.
1,2,3,4,5,6

보너스 번호를 입력해 주세요.
7

당첨 통계
---
3개 일치 (5,000원) - 1개
4개 일치 (50,000원) - 0개
5개 일치 (1,500,000원) - 0개
5개 일치, 보너스 볼 일치 (30,000,000원) - 0개
6개 일치 (2,000,000,000원) - 0개
총 수익률은 62.5%입니다.
```

## 프로그래밍 요구 사항

- 한 함수가 하나의 일만을 하게 한다.
- 테스트를 작성한다.
- Enum 기능을 사용한다.
- `Randoms.pickUniqueNumbersInRange(1, 45, 6);`를 사용한다.
- 제공된 Lotto 클래스를 사용한다.

## 기능 구현 목록

- [X]  View
    - [X]  printAndGetInput
    - [X]  printText
    - [X]  printError
    - [X]  InputView
        - [X]  readText
    - [X]  OutputView
        - [X]  printText
        - [X]  printError
- [X]  Controller
    - [X]  run
    - [X]  getMoney
    - [X]  getWinningNumbers
    - [X]  getBonusNumber
    - [X]  printLottoResult
- [X]  Model
    - [X]  Lotto
        - [X]  getRank
        - [X]  getNumbers
    - [X]  Lottos
        - [X]  getRanks
        - [X]  getLottos
    - [X]  Rank
    - [X]  WinningLotto
        - [X]  getWinningNumbers
        - [X]  getBonusNumber
    - [X]  LottoResult
        - [X]  getPrizeMoney
        - [X]  getRankCount
- [X]  Constant
    - [X]  LottoConstants
- [X]  Utils
    - [X]  ErrorMessages
    - [X]  InputParser
        - [X]  parseInt
        - [X]  parseMultipleInt
    - [X]  InputValidator
        - [X]  validateInt
        - [X]  validatePositiveInt
        - [X]  validateMultipleInt
        - [X]  validateMultiplePositiveInt
    - [X]  RandomsUtil
        - [X]  pickUniqueNumbersInRange

## 예외 처리 및 고려 사항

- [X]  금액 입력 시 1000원 단위로 입력받아야 한다.
- [X]  구매 후 생성된 로또 번호는 정렬되어야 한다.
- [X]  당첨 번호를 중복 없이 6개 입력받아야 한다.
- [X]  보너스 번호도 중복 없이 입력받아야 한다.
- [X]  당첨 통계 출력 시 금액은`,` 를, 수익률은 소수점 둘째자리에서 반올림한다.

## 기타 고려 항목

- DTO 대신 record 를 사용해보자
- MVP를 먼저 구현해보자
