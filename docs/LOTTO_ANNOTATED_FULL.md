# LOTTO_ANNOTATED_FULL

- **입력/출력 분리**: `controller.ConsoleController`(흐름), `io.InputParser`(검증·파싱), `io.OutputFormatter`(포맷).
- **도메인 불변**: `domain.Lotto`(정렬·중복/범위·6개 검증), `domain.WinningNumbers`(보너스 중복 금지).
- **Enum 캡슐화**: `type.Rank`가 상금·라벨·판정 `of()` 보유.
- **집계/수익률**: `service.ResultCalculator`(EnumMap 집계, HALF_UP 1자리).
- **발행**: `service.LotteryMachine`에서 `Randoms.pickUniqueNumbersInRange(1,45,6)` 사용.
- **출력 포맷 민감 요소**: 티켓 **줄 끝 공백 1칸**, 통계 헤더/구분선, 등수 **3→4→5→5+보너스→6** 순서, 라벨 문자열 정확.
