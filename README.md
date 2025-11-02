# 🎫로또 미션
## 💚소개
간단한 로또 발매기 프로그램입니다.
사용자는 로또 금액을 입력하여, 로또를 구매하고 당첨 통계 및 수익률을 볼 수 있습니다.
## 📁프로젝트 구조
```text
src/
├── main/
│   ├── java/
│       ├── lotto/
│           ├── controller/
│           │   └── LottoController.java
│           ├── domain/
│           │   ├── Lotto.java
│           │   ├── LottoNumber.java
│           │   ├── LottoResult.java
│           │   ├── LottoTickets.java
│           │   ├── Money.java
│           │   ├── Rank.java
│           │   └── WinningLotto.java
│           ├── service/
│           │   └── LottoGenerator.java
│           ├── view/
│           │   ├── InputView.java
│           │   └── OutputView.java
│           └── Application.java
├── test/
│   ├── java/
│       ├── lotto/
│           ├── controller/
│           ├── domain/
│               ├── LottoFixture.java
│               ├── LottoNumberTest.java
│               ├── LottoResultTest.java
│               ├── LottoTest.java
│               ├── LottoTicketsTest.java
│               ├── MoneyTest.java
│               └── WinningLottoTest.java
│           ├── service/
│               └── LottoGeneratorTest.java
│           ├── view/
│       └── ApplicationTest.java
```

## ☑️기능 목록
### 입출력
- [ ] 로또 구입 금앱 입력 받기
- [ ] 당첨 번호 입력 받기
    - [ ] 번호는 쉼표(,) 기준으로 구분
- [ ] 보너스 번호 입력 받기
- [ ] 발행한 로또 수량 및 번호 출력
    - [ ] 로또 번호는 오름차순으로 정렬
- [ ] 당첨 내역 출력
- [ ] 수익률 출력
    - [ ] 수익률은 소수점 둘째 자리에서 반올림
- [ ] 예외 상황 시, "[ERROR]"로 시작하는 에러 메시지 출력
    - [ ] 해당 부분부터 입력을 다시 받음

### 핵심 로직
- [ ] 구입 금액에 따른 발행 수 계산
- [ ] 로또 번호 생성(1~45 사이, 중복 없이)
    - [ ] 구입 금액만큼 로또 목록 생성
- [ ] 당첨 번호 목록 생성(보너스 번호 포함)
- [ ] 로또 당첨 결과 판정
    - [ ] 일치 개수 계산
    - [ ] 보너스 번호 일치 여부 확인
- [ ] 당첨 통계 계산
- [ ] 수익률 계산

### 엣지 케이스
- [ ] 로또 구입 금액이 최소 금액(1,000원)인 경우
- [ ] 당첨된 로또가 하나도 없는 경우
- [ ] 모든 로또가 당첨되는 경우

### 예외 처리
- [ ] 로또 구입 금액이 숫자가 아닌 경우
- [ ] 로또 구입 금액이 0 이하인 경우
- [ ] 구입 금액이 1,000원 단위로 나누어 떨어지지 않는 경우
- [ ] 당첨 번호 입력 형식이 잘못된 경우(개수, 구분자, 숫자 아님 등)
- [ ] 당첨 번호(+ 보너스 번호)가 1 ~ 45 사이가 아닌 경우
- [ ] 당첨 번호(+ 보너스 번호)에 중복된 숫자가 있는 경우
- [ ] 로또 번호 개수가 6개가 아닌 경우
- [ ] 로또 번호에 중복된 숫자가 있는 경우
