# java-lotto-precourse

---

# ✅ 기능 구현 목록

| 구현 기능                                                                                              | 상태 |
|----------------------------------------------------------------------------------------------------|----|
| **1. 컨트롤러 (`controller.LottoController`)**                                                         |    |
| - 프로그램 시작점(`main`)에서 로또 구매 및 결과 출력 전체 흐름 관리                                                        | ☐  |
| - 사용자 입력 → 서비스 호출 → 통계 출력 일련의 과정 실행                                                                | ☐  |
| - 잘못된 입력 시 예외 메시지 출력 후 재입력 요청                                                                      | ☐  |
| **2. 통계 (`snapshot.Statistics`)**                                                                  |    |
| - `Map<Rank, Long>`으로 등수별 당첨 개수 저장                                                                 | ✅  |
| - `BigDecimal yield`로 수익률 저장                                                                       | ✅  |
| - `formattedSummary()`로 출력용 문자열 생성                                                                 | ✅  |
| **3. 로또 (`model.Lotto`)**                                                                          |    |
| - `List<Integer> numbers` 보유                                                                       | ✅  |
| - 번호 6개 검증 (`size == 6`)                                                                           | ✅  |
| - 중복 번호 검증 (`Set`으로 중복 제거)                                                                         | ✅  |
| - 범위 검증 (1~45 이내 확인)                                                                               | ✅  |
| **4. 구매 로또 목록 (`model.PurchasedLottos`)**                                                          |    |
| - `List<Lotto>`를 불변 일급 컬렉션으로 보유                                                                    | ✅  |
| - 전체 로또 수 반환(`size()`)                                                                             | ✅  |
| - 비어 있는 경우 예외 발생                                                                                   | ✅  |
| **5. 당첨 로또 (`model.WinLotto`)**                                                                    |    |
| - `Lotto winLotto`와 `int bonusNumber`로 구성                                                          | ✅  |
| - 보너스 번호 범위(1~45) 검증                                                                               | ✅  |
| - 보너스 번호 중복 여부 검증 (`winLotto` 내부 번호와 겹침 금지)                                                        | ✅  |
| **6. 금액 (`model.Money`)**                                                                          |    |
| - `long value` 보유                                                                                  | ✅  |
| - 금액이 1,000원 단위인지 검증                                                                               | ✅  |
| - 0 이하 금액 예외 처리                                                                                    | ✅  |
| - 구입 장 수 계산 (`tickets()`)                                                                          | ✅  |
| **7. 당첨 등수 (`model.Rank`)**                                                                        |    |
| - 1~5등 + 낙첨(`MISS`) Enum 정의                                                                        | ✅  |
| - `(matchCount, bonus)` 조합으로 등수 판정(`of()`)                                                         | ✅  |
| - 상금(`prize`) 상수화                                                                                  | ✅  |
| **8. 예외 관리 (`common.exception.ErrorMessage`)**                                                     |    |
| - `[ERROR]` 접두사 일괄 적용                                                                              | ✅  |
| - 예외 메시지 상수화 및 공통 포맷 제공                                                                            | ✅  |
| **9. 입력/출력 (`view`)**                                                                              |    |
| - **InputView**: 금액, 당첨번호, 보너스번호 입력                                                                | ☐  |
| - **OutputView**: 구매 로또, 통계, 수익률 출력                                                                | ☐  |
| - **ExceptionView**: 에러메시지 출력                                                                      | ☐  |
| - 출력 포맷 예시:<br>`3개 일치 (5,000원) - 1개`<br>`5개 일치, 보너스 볼 일치 (30,000,000원) - 2개`<br>`총 수익률은 62.5%입니다.` | ✅  |
| **10. 서비스 (`service.LottoService`)**                                                               |    |
| - `createLottos(Money)` : 구입 금액 기반으로 `Randoms.pickUniqueNumbersInRange()` 호출                       | ✅  |
| - `matchCount(Lotto, WinLotto)` : 당첨번호와 교집합 개수 계산                                                  | ✅  |
| - `evaluateRank(Lotto, WinLotto)` : 일치 개수 + 보너스 여부로 `Rank` 판정                                      | ✅  |
| - `aggregateRanks(PurchasedLottos, WinLotto)` : 등수별 개수 집계                                          | ✅  |
| - `calculateYield(Map, Money)` : 수익률 계산                                                            | ✅  |
| - `summarize()` : 최종 `Statistics` 생성 및 반환                                                          | ✅  |
| **11. util (`util.LottoGenerator`)**                                                               |    |
| - `generate()` : 랜덤 숫자 리스트 반환                                                                      | ✅  |
| **12. util (`util.MoneyParser`)**                                                                  |    |
| - `parse()` : 투입 금액                                                                                | ✅  |
| **11. util (`util.LottoParsor`)**                                                                  |    |
| - `parse()` : 숫자 리스트 반환                                                                            | ✅  |
| **13. 테스트 (TDD)**                                                                                  |    |
| - `Lotto` 6개 검증, 중복, 범위 예외 테스트                                                                     | ✅  |
| - `WinLotto` 보너스 중복 및 범위 검증 테스트                                                                    | ✅  |
| - `Money` 1,000원 단위 및 음수 입력 예외 테스트                                                                 | ✅  |
| - `Rank.of()` 조합 테스트                                                                               | ✅  |
| - `MoneyParser` 돈 입력 단위 검증 및 입력 예외 테스트                                                             | ✅  |
| - `LottoParser` 로또 번호 검증 및 입력 예외 테스트                                                               | ✅  |
| - `LottoGenerator` 랜덤 정수 배열 n개 만큼 생성 테스트                                                           | ✅  |
| - `LottoService` 통합 테스트 (집계/수익률)                                                                   | ✅  |

---

# ⚠️ 예외 처리 목록

| 예외 구분                                       | 예외 조건                | 상태 |
|---------------------------------------------|----------------------|----|
| **입력 예외 (`view.InputView`)**                | 구입 금액 입력값이 숫자가 아님    | ✅  |
|                                             | 구입 금액이 0 이하          | ✅  |
|                                             | 구입 금액이 1,000원 단위가 아님 | ✅  |
|                                             | 당첨 번호가 6개가 아님        | ✅  |
|                                             | 당첨 번호에 숫자 외 문자가 포함됨  | ✅  |
|                                             | 보너스 번호 입력값이 숫자가 아님   | ✅  |
|                                             | 보너스 번호가 1~45 범위를 벗어남 | ✅  |
| **로또 예외 (`model.Lotto`)**                   | 번호 개수가 6개 미만 또는 초과   | ✅  |
|                                             | 인자로 오는 리스트가 NULL     | ✅  |
|                                             | 중복된 번호 존재            | ✅  |
|                                             | 1~45 범위 밖의 번호 포함     | ✅  |
| **구매 목록 예외 (`model.PurchasedLottos`)**      | 비어 있는 리스트 전달         | ✅  |
| **당첨 로또 예외 (`model.WinLotto`)**             | 보너스 번호가 당첨 번호와 중복    | ✅  |
| **금액 예외 (`model.Money`)**                   | 음수 또는 0원 입력          | ✅  |
|                                             | 1,000원 단위가 아님        | ✅  |
| **서비스 예외 (`service.LottoService`)**         | 수익률 계산 중 0으로 나눔 발생   | ✅  |
| **공통 예외 (`common.exception.ErrorMessage`)** | 잘못된 입력 시 재입력 루프 미구현  | ☐  |