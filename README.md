# java-lotto-precourse

## CheckList
> **기능 요구사항**
- [x] **PurchaseAmount**: 구입 금액을 관리한다.
  - [x] `int amount`: 구입 금액
    - [x] 1000 으로 나누어 떨어지는지 검증한다.
    - [x] Division by Zero 를 검증한다.
- [x] **Lotto**: 로또 숫자 리스트를 관리한다.
  - [x] `List<int> numbers`: 오름차순 정렬된 정수 리스트
    - [x] 각 숫자는 1부터 45 사이의 숫자 인지 검증한다.
    - [x] 길이는 6 인지 검증한다.
  - [x] `isInNumbers(int num)`: `num` 이 `numbers` 안에 있는지 검사한다.
  - [x] `countMatches(Lotto other)`: `other` 과 `this.numbers` 의 교집합 갯수를 반환한다.
- [x] **PurchasedLottoes**: 로또 숫자 묶음을 관리한다.
  - [x] `List<Lotto> lottoes`: `Lotto` 의 묶음
  - [x] `checkResults`: 로또 리스트를 순회해서 LottoResult를 반환한다.
- [x] **LottoResult**: Lotto 결과를 관리한다. (결과, 총수익률)
  - [x] `Map<LottoRank, int> results`: 당첨결과를 짝지어 정리한다.
  - [x] 총 수익을 계산한다.
  - [x] 총 수익률을 계산한다.
- [x] **BonusNumber**: 보너스 넘버를 관리한다.
  - [x] 범위 제한
- [x] **WinningLottoNumbers**: 당첨번호와 보너스번호를 관리한다.
  - [x] `LottoNumbers winningNumbers`: 당첨 넘버 리스트 (1줄)
  - [x] `BonusNumber bonusNumber`: 보너스 넘버
    - [x] 보너스 넘버는 기존 당첨 넘버 리스트와 중복되면 안됨
  - [x] `calculateRank(LottoNumbers)` LottoNumbers 를 받아 당첨 결과를 반환한다.
- [x] **LottoRank**
  - [x] 당첨 랭크별 데이터를 이넘으로 관리한다.
  - [x] `valueOf(int matchCount, boolean bonusMatch)`: LottoRank를 결정한다.
- [ ] I/O
  - [x] `구입금액을 입력해 주세요.`
  - [x] `%d개를 구매했습니다.`
  - [x] `[8, 21, 23, 41, 42, 43]`
  - [x] `당첨 번호를 입력해 주세요.`
  - [x] `보너스 번호를 입력해 주세요.`
  - [x] `당첨 통계\n---`
  - [x] `%d개 일치 (%,d원) - %d개`
  - [x] `%d개 일치, 보너스 볼 일치 (%,d원) - %d개`
  - [x] `총 수익률은 %f%%입니다.`
- [ ] Parser
- [ ] Validator

> **코드 체크리스트**

- **클린코드**
    - 한 메서드에 오직 한 단계의 들여쓰기만을 허용했는가?
    - else 예약어를 쓰지 않았는가?
    - 모든 원시값과 문자열을 포장했는가?
    - 콜렉션에 대해 일급 콜렉션을 적용했는가?
    - 3개 이상의 인스턴스 변수를 가진 클래스를 구현하지 않았는가?
    - getter/setter 없이 구현했는가? (`DTO`는 허용)
    - 메소드 인자 수를 제한 했는가? (3개 이하)
    - 코드 한 줄에 점(.)을 하나만 허용했는가?
    - 메소드가 한가지 일만 담당하도록 구현했는가?
    - 클래스를 작게 유지하기 위해 노력했는가?
    - 오류를 찾을 때 출력 함수 대신 디버거를 사용한다.
    - 이름을 통해 의도를 드러낸다.
    - 클래스, 메서드 또는 변수의 이름을 축약하지 않는다
    - Java에서 제공하는 API를 적극 활용한다.
    - 배열 대신 컬렉션을 사용한다.
- **공통 피드백**
    - `README.md` 를 상세히 작성한다.
    - 기능 목록을 재검토하고, 업데이트 한다.
    - 값을 하드코딩하지 않는다.
    - 클래스는 상수, 맴버변수, 생성자, 메서드 순으로 작성한다.
    - 변수 이름에 자료형은 사용하지 않는다.
    - 한 메서드가 한 가지 기능만 담당하게 하고, 확인하는 기준을 세운다.
    - 테스트를 작성하는 이유에 대해 본인의 경험을 토대로 정리해본다.
    - 처음부터 큰 단위의 테스트를 만들지 않는다.
    - 소감문에 도전 과정을 작성하자
        - 이번 미션에서 가장 오래 고민했던 부분과 시도들
        - 실패했지만 의미 있었던 도전
        - 다음에는 다르게 접근해보고 싶은 부분
- **피어 리뷰**
  - 정적 팩터리 메서드 방법으로 네이밍을 활용해 의도를 명확히한다. 
  - `validation` 의 경우 `istype->bool`, `validationSomething->throw` 로 사용한다.
  - `validation` 의 시점을 다시 한번 생각해본다.
  - 출력 메세지를 `Enum` 으로 정리한다.
  - `Stream API` 로 코드를 간결화 한다.
  - 비슷한 유형의 테스트는 `@ParameterizedTest` 어노테이션을 사용해 간결히 표시한다.
  - 컨벤션에서 `static final` 을 권장하는 점을 기억한다. (순서)

feat: onUrlChange event

Added new event to $browser:
- forward popstate event if available
- forward hashchange event if popstate not available
- do polling when neither popstate nor hashchange available