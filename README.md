# java-lotto-precourse

## 구현할 기능 목록

### 로또 번호 생성기
- 중복되지 않는 1~45 사이의 숫자 6개 생성
  - [x] RandomNumberGenerator 통해 중복되지 않는 로또 번호 6자리 생성
  - [x] 최종적으로 오름차순으로 정렬된 List를 클라이언트에 반환
***
### 로또 당첨 여부 판별기
- [x] 6개의 로또 각각 번호 일치 여부 판별 및 일치하는 번호 개수 반환
- [x] 일치 횟수에 따른 당첨금 지급
- [x] 5개의 번호 일치하는 경우, 보너스 볼 일치 여부까지 추가로 판별
***
### 사용자로부터 받는 입력
- 입력받는 모든 숫자는 양수 판별 검사를 거쳐야 함. 양수가 아닌 숫자인 경우, **예외 발생**
- 구입 금액
  - [x] 1000 미만인 경우, **예외 발생**
  - [x] 1000의 배수가 아닌 경우, **예외 발생**
- 6개의 당첨 번호
  - [x] 번호 사이 쉼표 구분자 (5개) 포함되지 않은 경우, **예외 발생**
  - [x] 중복된 숫자가 있는 경우, **예외 발생**
  - [x] 각 숫자가 1~45 사이가 아닌 경우, **예외 발생**
- 보너스 번호
  - [x] 1~45 사이가 아닌 경우, **예외 발생**
  - [x] 보너스 번호가 당첨 번호에 포함된 경우, **예외 발생**
***
### 콘솔에 출력되는 항목
- [x] 구입 금액 입력 요청
- [x] 구입 금액에 따른 로또 구매 갯수 출력
- [x] 당첨 번호 입력 요청
- [x] 보너스 번호 입력 요청
- 당첨 통계 출력
  - [x] 로또 번호 일치 횟수에 따른 당첨 금액 출력(3개~6개+보너스)
  - [x] 수익률 (소수점 둘째 자리에서 반올림)
***
### 단위 테스트
- 입력 검증
  - 구매 금액 (paymentAmount)
     - [x] 1000의 배수가 아닌 경우 IllegalArgument exception
     - [x] 1000의 배수인 경우, 정상 처리
  - 로또 번호 (LottoNumbers)
    - [x] 쉼표 구분자로 1~45 사이의 중복되지 않는 6개의 숫자를 입력받은 경우, 정상 처리
    - [x] 6개의 숫자가 쉼표 구분자로 구분되지 않는 경우, IllegalArgumentException(SEPARATOR_ERROR) 발생
    - [x] 5개의 숫자를 입력받은 경우, IllegalArgumentException(SEPARATOR_ERROR) 발생
    - [x] 숫자가 아닌 입력을 받은 경우, IllegalArgumentException(NON_POSITIVE_ERROR) 발생
    - [x] 하나의 숫자라도 양수가 아닌 경우, IllegalArgumentException(NON_POSITIVE_ERROR) 발생
    - [x] 하나의 숫자라도 45를 초과하는 경우, IllegalArgumentException(RANGE_ERROR) 발생
    - [x] 중복된 숫자가 존재하는 경우, IllegalArgumentException(NUMBER_DUPLICATED_ERROR) 발생
  - 보너스 번호 (BonusNumber)
    - [x] 보너스 번호가 입력받은 로또 번호에 포함되지 않은 1~45 사이의 숫자인 경우, 정상 처리
    - [x] 보너스 번호가 입력받은 로또 번호에 포함된 경우, IllegalArgumentException(INVALID_BONUS_NUMBER) 발생
    - [x] 보너스 번호가 양수가 아닌 경우, IllegalArgumentException(NON_POSITIVE_ERROR) 발생
    - [x] 보너스 번호가 45를 초과하는 경우, IllegalArgumentException(RANGE_ERROR) 발생
- 구매한 로또 번호 (Lotto)
  - [x] 각 로또 번호가 1~45 사이의 값인지 검증
  - [x] 로또 번호에 중복이 없는지 검증
  - [x] 로또 번호가 오름차순으로 정렬되어 있는지 검증
- 하나의 로또에서 일치 개수별 보상 검증 (LottoReward)
  - [x] 0~2개 일치 -> 꽝
  - [x] 3개 일치 -> LottoReward.THREE
  - [x] 4개 일치 -> LottoReward.FOUR
  - [x] 5개 일치 -> LottoReward.FIVE
  - [x] 5개+보너스 일치 -> LottoReward.FIVE_WITH_BONUS
  - [x] 6개 일치 -> LottoReward.SIX
***
##### 프로그래밍 요구사항
#### 프로그래밍 요구 사항 1
- JDK 21 버전에서 실행 가능해야 한다.
- 프로그램 실행의 시작점은 Application의 main()이다.
- build.gradle 파일은 변경할 수 없으며, 제공된 라이브러리 이외의 외부 라이브러리는 사용하지 않는다.
- 프로그램 종료 시 System.exit()를 호출하지 않는다.
- 프로그래밍 요구 사항에서 달리 명시하지 않는 한 파일, 패키지 등의 이름을 바꾸거나 이동하지 않는다.
- 자바 코드 컨벤션을 지키면서 프로그래밍한다.
- 기본적으로 Java Style Guide를 원칙으로 한다.
#### 프로그래밍 요구 사항 2
- indent(인덴트, 들여쓰기) depth를 3이 넘지 않도록 구현한다. 2까지만 허용한다.
- 3항 연산자를 쓰지 않는다.
- 함수(또는 메서드)가 한 가지 일만 하도록 최대한 작게 만들어라.
- JUnit 5와 AssertJ를 이용하여 정리한 기능 목록이 정상적으로 작동하는지 테스트 코드로 확인한다.

#### 프로그래밍 요구 사항 3
- 함수(또는 메서드)의 길이가 15라인을 넘어가지 않도록 구현한다.
- 함수(또는 메서드)가 한 가지 일만 잘 하도록 구현한다.
- else 예약어를 쓰지 않는다.
  - else를 쓰지 말라고 하니 switch/case로 구현하는 경우가 있는데 switch/case도 허용하지 않는다.
    - 힌트: if 조건절에서 값을 return하는 방식으로 구현하면 else를 사용하지 않아도 된다.
- Java Enum을 적용하여 프로그램을 구현한다.
- 구현한 기능에 대한 단위 테스트를 작성한다. 단, UI(System.out, System.in, Scanner) 로직은 제외한다.
