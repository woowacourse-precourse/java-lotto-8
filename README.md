# java-lotto-precourse

## 개인 목표
지난주 미션을 진행하면서는 주로 하나의 클래스 안에서 모든 로직을 처리하는 방식으로 구현했습니다.  
하지만 다른 분들의 코드를 보며 **MVC 패턴** 구조의 장점을 처음으로 체감했고,  
이번 미션에서는 이를 직접 적용해 보는 것을 목표로 삼았습니다.

특히 **입출력(View)과 비즈니스 로직(Domain)을 분리**하여  
테스트 가능한 구조를 만드는 데 집중했습니다.  
그리고 각 객체가 명확한 역할을 가지도록 리팩터링했습니다.
---

## 구현 방향
- **MVC 패턴 + Domain Layered Architecture** 기반으로 설계
  - `controller` : 흐름 제어 및 입력 재시도 로직
  - `domain` : 핵심 비즈니스 로직 (도메인 규칙, 계산, 검증)
  - `view` : 사용자 입출력 (Console)
- **객체의 책임 분리**
  - `Lotto`, `WinningLotto`, `Rank` 등 도메인 중심 설계
  - `LottoController`가 전체 흐름만 제어하고 세부 로직은 각 객체에 위임
- **예외 처리 통일**
  - 모든 잘못된 입력은 `IllegalArgumentException` 발생
  - 출력 시 `[ERROR]` 접두사 추가 후 해당 단계부터 입력 재시도
- **하드코딩 금지 & 상수화**
  - 모든 숫자/문자 상수는 의미 있는 이름으로 정의 (`static final`)
- **테스트 코드 강화**
  - UI 로직을 제외한 모든 도메인 클래스에 단위 테스트 작성

---
### 각 계층 역할 요약

| 계층 | 클래스 | 역할 |
|------|---------|------|
| **Controller** | LottoController | 전체 실행 흐름 제어, 예외 발생 시 입력 재시도 |
| **Domain - Model** | Lotto, WinningLotto, Rank | 핵심 도메인 개체|
| **Domain - Service** | ResultCalculator | 당첨 결과 및 수익률 계산 |
| **Domain - Validator** | LottoValidator, ErrorMessage | 유효성 검증 및 에러 메시지 상수 관리 |
| **Domain - Generator** | LottoGenerator | 로또 번호 자동 생성 |
| **View** | InputView, OutputView | 사용자 입력/출력, 에러 메시지 표시 |
| **Main** | Application | 프로그램 시작점 (컨트롤러 실행) |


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
- [x] **OutputView** – 구매한 로또 목록, 당첨 통계, 수익률 출력

###  컨트롤러 로직 연결
- [x] **LottoController** –
    - 구입 금액 입력
    - 로또 티켓 생성 및 출력
    - 당첨 번호 / 보너스 번호 입력
    - 당첨 결과 계산 및 수익률 출력

###  테스트 및 리팩토링
- [x] 단위 테스트 작성 (`Lotto`, `Validator`, `WinningLotto`, `Rank`)
- [x] 통합 테스트 (`ApplicationTest`)
- [x] 함수 길이 15줄 이하 / 들여쓰기 depth ≤ 2
- [x] switch, else, 3항 연산자 사용 금지
---
## 예외 상황

| 구분 | 예외 조건 | 예외 메시지 |
|------|-------------|--------------|
| 금액 입력 | 1000원 단위 아님 | `[ERROR] 구입 금액은 1000원 단위의 양수여야 합니다.` |
| 로또 번호 개수 | 6개 아님 | `[ERROR] 로또 번호는 6개여야 합니다.` |
| 번호 범위 | 1~45 벗어남 | `[ERROR] 로또 번호는 1부터 45 사이여야 합니다.` |
| 중복 번호 | 중복 발생 | `[ERROR] 로또 번호에 중복이 있습니다.` |
| 보너스 번호 | 당첨 번호와 중복 | `[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.` |

---