# java-lotto-precourse

---


### 프로젝트 구조
- DDD 구조를 핵사고날 패턴의 계층으로 구조화시켰습니다.
  - 구조
      - domain: 로또와 관련된 핵심 모델과 규칙을 관리했습니다.
      - Application Layer: 도메인 객체들을 조합해 비즈니스 로직을 수행합니다.
      - Presentation: 사용자 입출력을 담당하며, 내부 로직과 위부 환경 간의 경계를 관리합니다.
  - 해당 구조를 사용한 이유
    - 각 계층이 자신의 관심사에만 집중하도록 함으로써 결합도를 낮췄습니다.
    - 객체 간 역할 구분이 뚜렷해져 테스트 단위가 명확해졌고, 필요한 부분만 독립적으로 검증할 수 있었습니다.
    - 참고: https://dev-coco.tistory.com/166

    
- 팩토리 메서드를 적용했습니다.
  - 사용 이유
    1. 싱글톤 관리: repository와 같이 시스템 전체가 하나만 존재하는 객체를 new로 매번 만들기보다 팩토리 메서드를 통해 하나의 인스턴스를 재사용하도록 관리했습니다.
    2. 객체 생성: 도메인 밖에서 생성 책임을 가지기 보다 팩토리 메서드로 내부에서 객체 생성을 담당했으며 그 과정을 캡슐화했습니다.
  - 참고 https://buly.kr/1RFJXLf


- 단일 책임 원칙(SRP) 기반으로 책임을 분리했습니다.
  - 데이터 저장은 LottoRepository, 계산 로직은 LottoService 등 각 클래스는 단 하나의 역할만 수행하도록 설계했습니다.


---

## Domain Layer

해당 도메인에 대한 정보를 가지고 있으며 관련 책임을 지는 계층

- [x] **model**
    - [x] `Lotto`
        - 로또 번호 6개를 보유하는 핵심 도메인 클래스
    - [x] `PurchasedLottos`
        - 구입한 로또 번호들의 숫자 목록과 개수를 저장하는 클래스
    - [x] `RankCount`
        - 등수:개수 를 저장하는 클래스
    - [x] `LottoResult`
        - 각 등수에 따른 개수 및 수익률을 저장하는 클래스
        - outputView로 결과 반환
    - [x] `RankRule`
        - 각 등수별 matchCount와 금액 계산을 저장한 enum 클래스 

- [x] **dto**
    - [x] `PurchaseAmountDTO`
        - 사용할 금액 DTO
    - [x] `LottoNumbersDTO`
        - 6개의 메인 번호 + 1개의 보너스 번호 DTO
        - 번호 범위 및 중복 검증
        - 당첨 결과 비교 메서드 정의

- [x] **repository**
    - [x] `LottoRepository`
        - 로또 번호 저장 및 조회 담당
        - 내부적으로 List<Lotto> 기반

---

##  Application Layer

비즈니스 로직 관리하는 계층

- [x] **message**
    - [x] `error`
        - `ErrorMessage` (enum): 에러 메시지 상수 정의
    - [x] `guide`
        - `GuideMessage` (enum): 안내 메시지 상수 정의
      
- [x] **service**
    - [x] `LottoService`
        - 로또 구매 요청 처리 (`buyLottoTickets()`)
        - 당첨 번호 입력 및 결과 계산 (`calculateResult()`)
        - 수익률 계산 (`calculateProfitRate()`)

---

## Presentation Layer

입출력 처리 및 내부와 외부의 경계를 관리하는 계층

- [x] **controller**
    - [x] `LottoController`
        - 사용자 입력 수집 및 LottoService 호출
        - 결과 데이터 전달 및 View 호출

- [x] **view**
    - [x] `LottoInputView`
        - 구입 금액, 당첨 번호 입력
        - 입력값 유효성 검증
    - [x] `LottoOutputView`
        - 당첨 결과 및 수익률 출력
        - 에러/안내 메시지 출력

- [x] **util**
  - [x] `LottoInputValidator`
      - 숫자 인지, 음수가 아닌지, int 범위인지 등 입력 관련된 검증 담당
      - 도메인 부분 세부 검증은 해당 도메인의 validator가 위임할 예정
  - [x] `LottoParser`
      - string을 int로 변환하는 parser
      - int를 천 단위로 끊어서 ,를 붙여 string으로 변환하는 parser

---

- [x] **test**
  - [x] `LottoRepositoryTest`
      - [x] 싱글톤 객체가 적용되는지 테스트
      - [x] 보너스 번호가 없을 때 `countMatchLottoWithBonus` 작동하는지 테스트
      - [x] 5개 일치 + 보너스 번호 포함 시 2등으로 처리되는지와 3등으로 처리되지 않는지 테스트
      - [x] 5개 일치 + 보너스 포함 일치하니 않을 시 3등으로 처리되는지와 2등으로 처리되지 않는지 테스트
      - [x] 보너스 번호도 적용해서 계산하는지 유닛 테스트(`countMatchLotto`)
    
  - [x] `LottoResultTest`
      - [x] 수익률이 소수점 없음, 한 자리, 두 자리 일 때 단위 테스트 진행 

  - [x] `LottoInputValidatorTest`
      - [x] 값이 비어있는지 테스트
      - [x] 값이 음수나 0인지 테스트
      - [x] 숫자가 아닌 값이 들어왔는지 테스트
      - [x] int 범위가 넘어온 값이 들어왔는지 테스트

  - [x] `LottoParserTest`
      - [x] 포맷팅 함수 테스트
      - [x] int 유효성 테스트
    
  - [x] `LottoNumbersDTOTest`
      - [x] 로또 값 중복 테스트
      - [x] 보너스 번호 1~45 사이인지 테스트
      - [x] 당첨번호가 1~45 사이인지 테스트
      - [x] 당첨번호가 6개인지 테스트
      - [x] 당첨번호와 중복번호가 중복인지 테스트