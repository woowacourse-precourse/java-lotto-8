# java-lotto-precourse

## 구현할 기능 목록

### Model - `Lotto`, `LottoGenerator`, `WinningLotto`, `Rank`, `WinnerResult`

- `Lotto`
    - [ ] 로또 번호 유효성 검증 기능
    - [ ] 랜덤 생성된 로또 번호를 저장하는 기능
- `LottoGenerator`
    - [ ] 구입 금액에 맞는 로또를 발급하는 기능
- `WinningLotto`
    - [ ] 6개의 당첨 번호와 1개의 보너스 번호를 저장할 필드 구성
    - [ ] 당첨 번호와 보너스 번호에 대한 유효성 검증 기능
        - 보너스 번호가 당첨 번호와 중복되지 않았는지도 검증
    - [ ] 사용자의 로또 등수를 반환하는 기능
- `Rank`
    - [ ] 당첨 등수를 나타나는 열거형 클래스 작성
        - FIRST, SECOND, THIRD, FOURTH, FIFTH, MISS
    - [ ] 당첨 등수를 판단하는 기능
- `WinnerResult`
    - [ ] 당첨 통계를 저장하는 기능
    - [ ] 총 당첨금을 계산하는 기능
    - [ ] 수익률을 계산하는 기능
        - 수익률은 소수 둘째자리에서 반올림

### View - `InputView`, `OutputView`

- [ ] 입력
    - 로또 구입 금액을 입력 받기
    - 당첨 번호를 입력 받기
    - 보너스 번호를 입력 받기
- [ ] 출력
    - 발행한 로또 수량 및 랜덤으로 만들어진 로또 번호 출력
        - 오름차순 정렬하여 출력
    - 당첨 내역 출력
    - 수익률 출력
        - 수익률은 소수점 둘 째 자리에서 반올림한다.
    - 예외 처리
        - 에러문구는 "[ERROR]" 로 시작해야한다.

### Util - `InputParser`

- `InputParser`
    - [ ] `InputView`에서 받아온 입력값을 파싱하여 유효성을 검증하는 기능
        - 로또 구입 금액을 입력 받기
            - [예외] 구입 금액이 1,000원 단위가 아닐 경우 IllegalArgumentException을 발생시킨다.
            - [예외] 구입 금액이 1,000원 미만일 경우 IllegalArgumentException을 발생시킨다.
        - 당첨 번호를 입력 받기
            - [예외] 당첨 번호 입력이 쉼표로 구분되지 않거나, 숫자가 아니거나, 개수가 6개가 아닐 경우 IllegalArgumentException을 발생시킨다.
            - [예외] 당첨 번호가 1~45 범위를 벗어날 경우 IllegalArgumentException을 발생시킨다.
            - [예외] 당첨 번호에 중복이 있을 경우 IllegalArgumentException을 발생시킨다.
        - 보너스 번호를 입력 받기
            - [예외] 보너스 번호가 1~45 범위를 벗어나거나 숫자가 아닐 경우 IllegalArgumentException을 발생시킨다.

### Controller

- [ ] 프로그램이 정상 작동하도록 Model과 View를 조작하는 컨트롤러 코드 작성

### 테스트 코드

- [ ] 단위 테스트 코드 작성
    - UI 로직 제외

## 프로그래밍 요구 사항 체크리스트

### 개발 환경

- [ ] JDK 21 사용

### 코드 컨벤션

- [ ] indent depth 가 3이 넘지 않도록 구현
- [ ] 3항 연산자를 사용하지 않기
- [ ] 함수(또는 메서드)가 한 가지 일만 하도록 최대한 작게 만들기
- [ ] 함수(또는 메서드)의 길이가 15라인을 넘어가지 않도록 구현
- [ ] else 예약어를 쓰지 않기
    - switch/case 도 허용되지 않음.
- [ ] Java Enum을 적용하여 프로그램을 구현

### 테스트 코드

- [ ] 정리한 기능 목록이 정상 작동하는지 테스트 코드로 확인
- [ ] 단위 테스트를 작성한다. 단, UI(System.out, System.in, Scanner) 로직은 제외한다.