🎲 로또
3주 차 미션 - 로또 게임 구현

미션 목표
관련 함수를 묶어 클래스를 만들고, 객체들이 협력하여 하나의 큰 기능을 수행하도록 한다.

클래스와 함수에 대한 단위 테스트를 통해 의도한 대로 정확하게 작동하는 영역을 확보한다.

공통 피드백을 최대한 반영한다.

기능 목록
도메인 (Model)
[ ] Lotto (로또)

[ ] Lotto 클래스 구현

[ ] 로또 번호 6개 검증

[ ] 로또 번호 1~45 범위 검증

[ ] 로또 번호 중복 검증

[ ] Rank (당첨 등수)

[ ] Rank Enum 구현 (당첨금, 일치 개수, 메시지 관리)

[ ] 일치 개수와 보너스 여부로 Rank를 반환하는 기능 (else 없이 구현)

[ ] 통계 출력을 위한 정렬된 Rank 목록 반환 기능

[ ] LottoStore (로또 발행소)

[ ] LottoStore 클래스 구현

[ ] 구입 금액(1,000원)만큼 로또를 생성하는 기능

[ ] 1~45 범위의 중복 없는 6개 숫자 생성 (Randoms API 활용)

[ ] WinningLotto (당첨 로또)

[ ] WinningLotto 클래스 구현 (당첨 번호 Lotto + 보너스 번호)

[ ] 보너스 번호가 당첨 번호와 중복되는지 검증

[ ] 보너스 번호 1~45 범위 검증

[ ] LottoResult (게임 결과)

[ ] LottoResult 클래스 구현

[ ] 구매한 로또들과 당첨 로또를 비교하여 등수별 당첨 통계 계산

[ ] 총 구입 금액 대비 총 수익률 계산 (소수점 둘째 자리에서 반올림)

입출력 (View)
[ ] InputView (입력)

[ ] InputView 클래스 구현

[ ] 로또 구입 금액 입력 기능

[ ] 1,000원 단위 검증 및 예외 처리

[ ] 숫자 형식 검증 및 예외 처리

[ ] 당첨 번호 입력 기능 (쉼표 , 구분)

[ ] 숫자 형식 검증 및 예외 처리

[ ] 보너스 번호 입력 기능

[ ] 숫자 형식 검증 및 예외 처리

[ ] 예외 발생 시 [ERROR] 문구 출력 후 해당 부분부터 다시 입력

[ ] OutputView (출력)

[ ] OutputView 클래스 구현

[ ] 구매한 로또 개수 출력

[ ] 구매한 로또 번호 (오름차순 정렬) 목록 출력

[ ] 당첨 통계 출력 (5등부터 1등 순)

[ ] 총 수익률 출력

제어 (Controller)
[ ] LottoGameController (게임 제어)

[ ] LottoGameController 클래스 구현

[ ] View와 Domain을 연결하여 전체 게임 흐름(입력 → 발행 → 결과 → 출력) 제어

[ ] 도메인에서 발생한 비즈니스 예외(IllegalArgumentException) 처리 및 재입력 흐름 제어

[ ] Application (애플리케이션 실행)

[ ] Application.main() 메서드 구현

[ ] LottoGameController를 생성하고 run() 메서드 호출

프로그래밍 요구 사항
JDK 21 버전에서 실행 가능해야 한다.

Application.main()에서 프로그램을 실행한다.

camp.nextstep.edu.missionutils의 Randoms 및 Console API를 사용한다.

제공된 Lotto 클래스를 활용하여 구현한다.

indent(들여쓰기) depth를 2까지만 허용한다.

함수(메서드)의 길이를 15라인을 넘지 않도록 구현한다.

else 예약어 및 switch/case 문을 사용하지 않는다.

Java Enum을 적용하여 프로그램을 구현한다.

JUnit 5와 AssertJ를 사용하여 단위 테스트를 작성한다. (UI 로직 제외)

자바 코드 컨벤션을 준수한다.

실행 방법
JDK 21을 설치합니다.

Application.main() 메서드를 실행합니다.
