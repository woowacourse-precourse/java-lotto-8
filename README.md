# 로또

## 구현할 기능 목록

- [x] 로또 구입 금액을 입력받는다.
  - [x] 1,000원 단위가 아닐 경우 예외를 발생시킨다.
- [x] 구입 금액에 해당하는 만큼 로또를 발행하고 출력한다.
  - [x] 로또 번호는 오름차순으로 정렬하여 출력한다.
- [x] 당첨 번호를 입력받는다.
  - [x] 쉼표(,)를 기준으로 6개의 숫자를 분리한다.
  - [x] 각 번호가 1~45 범위에 속하지 않거나 중복된 경우 예외를 발생시킨다.
- [x] 보너스 번호를 입력받는다.
  - [x] 1~45 범위에 속하지 않거나 당첨 번호와 중복된 경우 예외를 발생시킨다.
- [x] 구매한 로또와 당첨 번호를 비교하여 당첨 통계를 계산한다.
- [x] 최종 당첨 내역과 총 수익률을 계산하여 출력한다.
  - [x] 수익률은 소수점 둘째 자리에서 반올림한다.
- [x] 사용자가 잘못된 값을 입력할 경우 `IllegalArgumentException`을 발생시키고, 에러 메시지를 출력한 후 해당 부분부터 입력을 다시 받는다.

---

## 순서도

```mermaid
graph TD
    A([시작]) --> B[/구입 금액 입력/];
    B --> C{1,000원 단위인가?};
    C -->|NO| D[IllegalArgumentException 발생];
    C -->|YES| E[로또 발행 및 출력];
    E --> F[/당첨 번호 입력/];
    F --> G{번호 형식 및 범위/중복 유효성 검사};
    G -->|NO| D;
    G -->|YES| H[/보너스 번호 입력/];
    H --> I{번호 범위/중복 유효성 검사};
    I -->|NO| D;
    I -->|YES| J[당첨 내역 계산];
    J --> K[/당첨 통계 및 수익률 출력/];
    D --> M{다시 입력};
    M --> B;
    M --> F;
    M --> H;
    K --> L([종료]);
```

---

## 클래스 다이어그램

```mermaid
classDiagram
    class Application {
        <<lotto>>
        +main(String[] args) void
    }
    class LottoController {
        <<lotto.controller>>
        +LottoController(InputView, OutputView, LottoMachine)
        +run() void
        +parseBonusNumber(String) int
        +parseAmount(String) int
    }
    class InputView {
        <<lotto.view>>
        +readPurchaseAmount() String
        +readWinningNumbers() String
        +readBonusNumber() String
    }
    class OutputView {
        <<lotto.view>>
        +printMessage(String) void
        +printLottoList(List~Lotto~) void
        +printStatistics(LottoResult, int) void
    }
    class Lotto {
        <<lotto.domain>>
        -List~Integer~ numbers
        +Lotto(List~Integer~)
        +getNumbers() List~Integer~
        +contains(int) boolean
        +toString() String
    }
    class LottoMachine {
        <<lotto.domain>>
        +issueLottoList(int) List~Lotto~
    }
    class AnswerLotto {
        <<lotto.domain>>
        -Lotto numbers
        -int bonusNumber
        +AnswerLotto(Lotto, int)
        +calculateRank(Lotto) Rank
    }
    class LottoResult {
        <<lotto.domain>>
        -Map~Rank, Integer~ statistics
        +LottoResult(List~Lotto~, AnswerLotto)
        +getStatistics() Map~Rank, Integer~
        +calculateProfitRate(int) double
    }
    class Rank {
        <<lotto.domain>>
        <<enumeration>>
        FIRST, SECOND, THIRD, FOURTH, FIFTH, MISS
        +valueOf(int, boolean) Rank
        +getDescription() String
        +getPrizeMoney() int
    }

    Application --> LottoController
    LottoController ..> InputView
    LottoController ..> OutputView
    LottoController ..> LottoMachine
    
    LottoController ..> LottoResult
    LottoController ..> AnswerLotto

    LottoMachine --> Lotto
    AnswerLotto --> Lotto
    LottoResult o-- Rank
    AnswerLotto ..> Rank
```
