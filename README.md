# java-lotto-precourse

## 구현 기능 목록

- [ ] 구입 금액 입력 받기 (1000원 단위가 아니면 `[ERROR]` 로 시작하는 메시지와 함께 예외)
- [ ] 구입 금액으로 로또 **장 수** 계산하기 (금액/1000)
- [ ] 로또 번호 자동 발행 (1~45 사이 **중복 없는 정수 6개**, 오름차순 출력)
- [ ] 발행한 로또 목록 출력 (예: `[3, 8, 12, 24, 33, 41]`)
- [ ] 당첨 번호 입력 받기 (쉼표로 구분된 6개, 범위/중복 검증)
- [ ] 보너스 번호 입력 받기 (범위 1~45, 당첨 번호와 **중복 금지**)
- [ ] 당첨 결과 집계 (3개, 4개, 5개, 5개+보너스, 6개 일치 개수)
- [ ] 수익률 계산 (총 당첨금 / 총 구입금액 * 100, 소수점 둘째 자리 반올림)
- [ ] 결과 출력 형식 맞추기
- [ ] 예외 상황 처리: 모든 에러 문구는 **`[ERROR]` 로 시작**해야 함

## 설계 초안
- `Application` : 시작점
- `Lotto` : 로또 한 장(번호 6개), 생성 시 유효성 검사
- `LottoStore` : 구입 금액 → 장수 계산, 자동 발행
- `LottoResult` : 등수 집계 및 수익률 계산
- `LottoController` : 전체 흐름 제어 (입력 → 처리 → 출력)
- `InputView`, `OutputView` : 입출력 담당

## 라이브러리
- 랜덤: `camp.nextstep.edu.missionutils.Randoms.pickUniqueNumbersInRange(1, 45, 6)`
- 입력: `camp.nextstep.edu.missionutils.Console.readLine()`

## 규칙
- JDK 21, `Application.main()` 시작
- `System.exit()` 사용 금지
- 들여쓰기(depth) 최대 2, 3항 연산자 금지, `else/switch` 금지
- 메서드는 한 가지 역할, 15줄 이내 지향
- 예외 메시지는 반드시 `[ERROR]` 로 시작
