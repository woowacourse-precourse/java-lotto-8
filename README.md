# java-lotto-precourse

---

# ✅ 기능 구현 목록

| 구현 기능                                                              | 상태 |
|--------------------------------------------------------------------|----|
| **1. 사용자 입력 처리 (`view.InputView`)**                                |    |
| - 구입 금액 입력 화면 출력                                                   | ☐  |
| - 당첨 번호 입력 화면 출력                                                   | ☐  |
| - 보너스 번호 입력 화면 출력                                                  | ☐  |
| **2. 로또 번호 (`model.LottoNumber`)**                                 |    |
| - 1~45 범위 검증                                                       | ☐  |
| - 내부 값 불변(`record`) 유지                                             | ☐  |
| **3. 로또 한 장 (`model.Lotto`)**                                      |    |
| - 번호 6개 검증 (Set 기반 중복 제거)                                          | ☐  |
| - 정렬된 리스트 형태로 출력(`asSortedIntList()`)                              | ☐  |
| **4. 구매 로또 목록 (`model.PurchasedLottos`)**                          |    |
| - `List<Lotto>`를 불변 일급 컬렉션으로 보유                                    | ☐  |
| - 전체 로또 수 반환(`size()`)                                             | ☐  |
| **5. 당첨 정보 (`model.WinLotto`)**                                    |    |
| - `Lotto` + `LottoNumber`로 구성                                      | ☐  |
| - 교집합 개수 계산 지원 (`winSet()`)                                        | ☐  |
| **6. 금액 (`model.Money`)**                                          |    |
| - 1,000원 단위 검증                                                     | ☐  |
| - 구입 장 수 계산(`tickets()`)                                           | ☐  |
| **7. 당첨 등수 (`model.Rank`)**                                        |    |
| - 1~5등 + 낙첨(`MISS`) Enum 정의                                        | ☐  |
| - `(matchCount, bonus)` 조합으로 등수 판정(`Rank.of()`)                    | ☐  |
| - 상금(prize) 상수화                                                    | ☐  |
| **8. 통계 (`snapshot.LottoStatistics`)**                             |    |
| - `Map<Rank, Long>`으로 등수별 당첨 개수 보관                                 | ☐  |
| - `BigDecimal yield`(수익률) 계산 결과 저장                                 | ☐  |
| - `formattedSummary()`로 포맷 문자열 생성                                  | ☐  |
| **9. 로또 발행 정책 (`common.policy`)**                                  |    |
| - `LottoPickupPolicy` 인터페이스 정의                                     | ☐  |
| - `RandomPickupPolicy`: 난수 기반 6개 번호 추출                             | ☐  |
| - `NonRandomPickupPolicy`: 테스트용 고정 시퀀스 추출                          | ☐  |
| **10. 로또 서비스 (`service.LottoService`)**                            |    |
| - `createLottos(Money, Policy)`로 로또 생성                             | ☐  |
| - `matchCount(Lotto, WinLotto)`로 교집합 개수 계산                         | ☐  |
| - `evaluateRank(Lotto, WinLotto)`로 등수 판정                           | ☐  |
| - `aggregateRanks(PurchasedLottos, WinLotto)`로 등수별 집계              | ☐  |
| - `calculateYield(Map, Money)`로 수익률 계산                             | ☐  |
| - `summarize()`로 `LottoStatistics` 반환                              | ☐  |
| **11. 출력 처리 (`view.OutputView`)**                                  |    |
| - 구매 로또 번호 출력                                                      | ☐  |
| - 등수별 당첨 결과 출력                                                     | ☐  |
| - 총 수익률 출력                                                         | ☐  |
| - 출력 포맷: <br>`%d개 일치 (5,000원) - %d개` <br>`...` <br>`총 수익률은 %.2f%%` | ☐  |
| **12. 테스트 (TDD)**                                                  |    |
| - `LottoNumber` 범위 및 문자열 입력 예외 테스트                                 | ☐  |
| - `Lotto`, `WinLotto`, `Money` 검증 테스트                              | ☐  |
| - `Rank.of()` 파라미터 조합 테스트                                          | ☐  |
| - `LottoService` 통합 테스트 (집계/수익률)                                   | ☐  |
| - `NonRandomPickupPolicy` 고정 시퀀스 테스트                               | ☐  |

---

# ⚠️ 예외 처리 목록

| 예외 구분                                                | 예외 조건                                                   | 상태 |
|------------------------------------------------------|---------------------------------------------------------|----|
| **입력 예외 (`view.InputView`)**                         | 구입 금액 입력값이 숫자가 아님                                       | ☐  |
|                                                      | 구입 금액이 0 이하                                             | ☐  |
|                                                      | 구입 금액이 1,000원 단위가 아님                                    | ☐  |
|                                                      | 당첨 번호 입력값이 6개가 아님                                       | ☐  |
|                                                      | 당첨 번호 입력값에 숫자 외 문자가 포함됨                                 | ☐  |
|                                                      | 보너스 번호 입력값이 숫자가 아님                                      | ☐  |
| **로또 번호 예외 (`model.LottoNumber`)**                   | 1 미만 또는 45 초과                                           | ☐  |
| **로또 예외 (`model.Lotto`)**                            | 번호 개수가 6개 미만 또는 초과                                      | ☐  |
| **구매 목록 예외 (`model.PurchasedLottos`)**               | 비어 있는 리스트 전달                                            | ☐  |
| **당첨 정보 예외 (`model.WinLotto`)**                      | 보너스 번호가 당첨 번호와 중복                                       | ☐  |
| **금액 예외 (`model.Money`)**                            | 음수 또는 0원 입력                                             | ☐  |
|                                                      | 1,000원 단위가 아님                                           | ☐  |
| **발행 정책 예외 (`common.policy.NonRandomPickupPolicy`)** | 로또 생성 소스가 고갈됨                                           | ☐  |
| **서비스 예외 (`service.LottoService`)**                  | 수익률 계산 중 0으로 나눔 발생                                      | ☐  |
| **공통 예외 처리 (`common.exception`)**                    | 모든 예외 메시지 `[ERROR]` 접두사로 출력                             | ☐  |
|                                                      | `IllegalArgumentException`, `IllegalStateException`만 허용 | ☐  |
|                                                      | 잘못된 입력 시 재입력 루프 수행                                      | ☐  |
