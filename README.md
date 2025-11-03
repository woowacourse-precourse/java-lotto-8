# java-lotto-precourse

## 구현 방향
- 이번에는 **패키지 구조를 명확히 나누어서** 진행할 예정 (controller, domain, view, dto, util 등).
- `Lotto`, `Rank`, `WinningLotto` 등 도메인 중심으로 설계하고  
  `LottoController`에서 전체 흐름을 관리하도록 구성.
- 예외는 전부 `IllegalArgumentException`으로 통일하고, `[ERROR]`로 시작하는 메시지 출력.
- 하드코딩 없이 모든 상수는 `Constants`에 관리할 예정.

---

## 기능 구현 목록

### 기본 세팅
- [x] `package` 구조 생성 (controller, domain, view 등)
- [x] `Application` 및 기본 클래스 뼈대 생성

### 핵심 도메인 구현
- [x] **LottoGenerator** – 1~45 사이의 중복 없는 랜덤 번호 6개 생성  
  -> `Randoms.pickUniqueNumbersInRange()` 활용
- [x] **LottoValidator** – 번호 개수, 범위, 중복 검증  
  -> 잘못된 입력 시 `IllegalArgumentException` 발생
- [x] **Lotto** – 유효성 검증 후 불변 리스트로 번호 저장

###  입출력 로직
- [x] **InputView** – 구입 금액, 당첨 번호, 보너스 번호 입력 처리  
  -> 숫자 형식 및 범위 검증
- [ ] **OutputView** – 구매한 로또 목록, 당첨 통계, 수익률 출력

###  컨트롤러 로직 연결
- [ ] **LottoController** –
    - 구입 금액 입력
    - 로또 티켓 생성 및 출력
    - 당첨 번호 / 보너스 번호 입력
    - 당첨 결과 계산 및 수익률 출력

###  테스트 및 리팩토링
- [ ] 단위 테스트 작성 (Lotto, Validator, Generator 등)
- [ ] Controller 통합 테스트

---

##  예외 상황 (추가 예정)
- 금액이 1,000원 단위가 아닌 경우
- 로또 번호 중복 또는 범위 벗어남
- 당첨 번호와 보너스 번호 중복
- 입력값이 비어있거나 숫자가 아님

---

## 개인 목표
이번 미션에서는 단순 구현보다 **구조와 책임 분리**에 집중합니다.  
2주 차 피드백에서 나온 “한 메서드 = 한 역할” 원칙을 지키고,  
입출력 로직을 완전히 분리하여 **테스트 가능한 구조**로 만드는 것이 목표입니다.