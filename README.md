# java-lotto-precourse

## 1. 프로젝트 설계 원칙

- **MVC 패턴** 적용으로 가독성과 구조적 안정성 확보하고자 노력하였습니다.
    - `controller`, `service`, `domain/dto`, `ui` 패키지로 분리하여 **단일 책임 원칙** 준수
- **템플릿 메서드 패턴**
    - `AbstractInputRetryTemplate.java`를 통해 입력 유효성 검사 로직의 중복 제거하였습니다
- **클린 코드 지향**
    - 매직 넘버를 상수로 추출하여 가독성을 확보하고자 하였습니다.
    - 객체의 역할을 명확히 정의할려고 노력하였습니다

## 2. 아키텍쳐 및 클래스 다이어그램

### 아키텍쳐

해당 프로젝트는 `MVC` 아키텍쳐를 사용하고 있습니다.

```
src/main:.
	└─java
	    └─lotto
	        │  Application.java
	        │  ClassGenerator.java
	        │
	        ├─controller
	        │      LottoController.java
	        │
	        ├─domain
	        │      Lotto.java
	        │
	        ├─dto
	        │      LottoResult.java
	        │
	        ├─exception
	        │      ErrorMessage.java
	        │
	        ├─service
	        │  ├─issuer
	        │  │      LottoAutomaticIssuer.java
	        │  │      LottoIssuer.java
	        │  │      LottoNumberGenerator.java
	        │  │
	        │  └─resultcalculator
	        │          LottoRank.java
	        │          LottoResultCalculator.java
	        │          LottoResultCalculatorImpl.java
	        │
	        ├─ui
	        │  ├─input
	        │  │      AbstractInputRetryTemplate.java
	        │  │      BonusNumberEnsurer.java
	        │  │      InputHandler.java
	        │  │      MoneyEnsurer.java
	        │  │      WinningNumberEnsurer.java
	        │  │
	        │  └─output
	        │          OutputHandler.java
	        │          ResultFormatter.java
	        │
	        └─util
	                Converter.java
	                Validator.java
```

```
src/test:.
	├─java
	│  └─lotto
	│      │  ApplicationTest.java
	│      │  LottoTest.java
	│      │
	│      ├─service
	│      │  ├─issuer
	│      │  │      LottoAutomaticIssuerTest.java
	│      │  │      LottoNumberGeneratorTest.java
	│      │  │
	│      │  └─resultcalculator
	│      │          LottoResultCalculatorImplTest.java
	│      │
	│      ├─ui
	│      │  └─input
	│      │          BonusNumberEnsurerTest.java
	│      │          MoneyEnsurerTest.java
	│      │          WinningNumberEnsurerTest.java
	│      │
	│      └─util
	│              ConverterTest.java
	│              ValidatorTest.java
	│
	└─resources
	    └─util
	        └─validatorTest
	                validateMoneyFail.csv

```

**설명**

**Controller**

- `LottoController`: 로또 게임 전체 흐름 제어

**Domain / DTO**

- `Lotto`: 로또 번호 6개 보유
- `LottoResult`: 로또 당첨 결과 및 수익률 보유

**Exception**

- `ErrorMessage`: 에러 메시지 관리

**Service**

- Issuer
    - `LottoIssuer`: 로또 발행 인터페이스
        - `LottoAutomaticIssuer`: 자동 로또 발행 구현체
    - `LottoNumberGenerator`: 로또 번호 생성
- Result Calculator
    - `LottoResultCalculator`: 로또 당첨 결과 계산 인터페이스
        - `LottoResultCalculatorImpl`: 로또 당첨 결과 계산 구현체
    - `LottoRank`: 로또 당첨 등수 열거형

**UI**

- Input
    - `InputHandler`: 사용자 입력 처리
        - `AbstractInputRetryTemplate`: 입력 재시도 로직 추상 템플릿
            - `MoneyEnsurer`: 구입 금액 정상 입력 보장
            - `WinningNumberEnsurer`: 당첨 번호 정상 입력 보장
            - `BonusNumberEnsurer`: 보너스 번호 정상 입력 보장
- Output
    - `OutputHandler`: 결과 출력
    - `ResultFormatter`: 결과 포맷팅

**Util**

- `Converter`: 데이터 변환
- `Validator`: 입력값 검증

### 클래스 다이어그램

![img.png](img.png)

## 3. 기능

### A. 입력

1. 로또 구입 금액을 입력 받는다.
    - 발생 가능한 예외
        - 양의 정수를 입력하지 않음.(문자, 음수, 소수 형태)
        - 입력한 금액이 1,000의 배수가 아님.
        - 공백 혹은 빈 문자열이 입력됨.
        - `복권 및 복권기금법` 에 따라 동일인이 한 번에 10만원을 초과하여 구매할 수 없으므로, 10만원 초과 구매 시 오류가 발생함.
2. 당첨 번호를 입력 받는다.
    - 발생 가능한 예외
        - 구분자가 쉼표가 아니다.
        - 양의 정수를 입력하지 않음.(문자, 음수, 소수 형태)
        - 숫자 범위가 1 ~ 45 를 벗어남.
        - 공백 혹은 빈 문자열을 입력함.
        - 입력된 숫자가 6개가 아님
        - 각 숫자가 유일성을 지니지 않음(중복된 숫자가 존재)
3. 보너스 번호를 입력 받는다.
    - 발생 가능한 예외
        - 양의 정수를 입력하지 않음.(문자, 음수, 소수 형태)
        - 공백 혹은 빈 문자열이 입력됨.
        - `A-2` 에서 입력한 숫자를 다시 입력함.

### B. 로또 발행

1. 로또 구매 개수
    - `구입금액` / `1000` 으로 로또의 개수 파악.
2. 로또 숫자 6개 선택
    - 발생 가능한 예외
        - `camp.nextstep.edu.missionutils` 에서 제공하는 `Randoms` API 에서의 오류
            - 숫자 6개를 반환하지 않음.
            - 1 ~ 45 사이의 숫자가 아닌 숫자를 반환함.
            - 중복된 숫자를 반환함.
3. `Lotto` 클래스 생성 및 저장.
    - `B-1` 에서 도출된 개수만큼 `B-2` 수행 후 생성 및 저장.
        - 숫자는 오름차순으로 정렬하여 저장.

### C. 결과 확인

1. 당첨 번호 저장
    - `A-2` 에서의 입력값과 `A-3` 에서의 입력값을 별도로 저장.
2. 당첨 순위 판별 및 집계
    - `B-3` 를 통해 생성 및 관리되는 `Lotto` 를 `C-1` 를 통해 관리되는 값과 비교하여 당첨 순위 판별 및 집계를 수행.
        - 판별 기준
            - 1등: 6개 번호 일치 / 2,000,000,000원
            - 2등: 5개 번호 + 보너스 번호 일치 / 30,000,000원
            - 3등: 5개 번호 일치 / 1,500,000원
            - 4등: 4개 번호 일치 / 50,000원
            - 5등: 3개 번호 일치 / 5,000원
3. 수익률 계산
    - `C-2` 결과와 구매 금액을 이용하여 총 수익률 계산.
        - 수익률은 소수점 둘째 자리에서 반올림 처리

### D. 출력

1. 발행된 로또의 총 수량과 각 로또의 번호를 출력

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

2. 당첨 내역 출력

    ```
    3개 일치 (5,000원) - 1개
    4개 일치 (50,000원) - 0개
    5개 일치 (1,500,000원) - 0개
    5개 일치, 보너스 볼 일치 (30,000,000원) - 0개
    6개 일치 (2,000,000,000원) - 0개
    ```

3. 수익률 출력

    ```
    총 수익률은 62.5%입니다.
    // 그 외 -> (ex. 100.0%, 51.5%, 1,000,000.0%)
    ```

### E. 예외 처리

1. 사용자가 잘못된 값을 입력할 경우`IllegalArgumentException`을 발생시킨다.
    - `Exception`이 아닌`IllegalArgumentException`,`IllegalStateException`등과 같은 명확한 유형을 처리한다.
2. "[ERROR]"로 시작하는 에러 메시지를 출력 후 그 부분부터 입력을 다시 받는다.

    ```
    [ERROR] 로또 번호는 1부터 45 사이의 숫자여야 합니다.
    
    ```
