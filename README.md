# java-lotto-precourse

## 3주차 로또 미션

1,000원 단위의 구입 금액을 입력받아 로또를 자동 발급하고, 당첨 번호/보너스 번호와 비교해 등수별 통계와 수익률을 출력합니다.

---

## 실행 및 테스트

```bash
# 빌드 & 테스트
./gradlew clean test

# 실행
./gradlew clean run
```

> **IntelliJ 콘솔 한글 깨짐 시**: Run/Debug 설정의 VM 옵션에 아래를 추가하세요.
> ```
> -Dfile.encoding=UTF-8 -Dconsole.encoding=UTF-8 -Dsun.stderr.encoding=UTF-8 -Dsun.stdout.encoding=UTF-8
> ```

---

## 기능 요구사항 체크리스트

### 입력
- [x] 구입 금액 입력(정수)
    - [x] 1,000원 이상
    - [x] 1,000원 단위
    - [x] 숫자 아님 → 예외
- [x] 당첨 번호 6개 입력(쉼표 구분)
    - [x] 정확히 6개
    - [x] 1~45 범위
    - [x] 중복 불가
- [x] 보너스 번호 1개 입력
    - [x] 1~45 범위
    - [x] 당첨 번호와 중복 불가

### 로또 발급
- [x] 1,000원당 1장 발급
- [x] 1~45 중복 없는 6개 번호 자동 생성
- [x] 번호는 오름차순 정렬하여 저장/출력

### 당첨 및 통계
- [x] 각 로또의 등수 판정(3~6개 일치, 2등은 보너스 포함)
- [x] 등수별 개수 집계
- [x] 총 상금/수익률 계산(소수점 1자리까지 반올림)

### 출력
- [x] 구매 수량과 각 로또 번호 출력
- [x] 5등 → 1등 순서로 통계 출력
- [x] 총 수익률(퍼센트) 출력

### 예외/재입력 정책
- [x] 잘못된 입력 시 `IllegalArgumentException` 던짐
- [x] 메시지는 `[ERROR]`로 시작
- [x] 해당 입력 단계부터 재입력(프로그램 종료하지 않음)

---

## 핵심 설계

### 도메인 중심 설계
- **일급 컬렉션 `Lottos`**: 여러 로또의 당첨 평가 책임을 캡슐화, 컬렉션 관련 로직을 응집
- **Enum `Rank`**: 등수 판정 로직(`from`)과 상금 정보를 한 곳에 모아 if/switch 제거
- **불변 객체**: 모든 도메인 객체는 생성 후 변경 불가, 방어적 복사로 안전성 보장

### 계층 분리
```
Controller → Service → Domain
     ↓
   View (Input/Output)
```
- **Controller**: 전체 흐름 제어, 재입력 루프 담당
- **Service**: 도메인 객체 조합, 비즈니스 로직 위임
- **Domain**: 핵심 규칙과 계산 로직 (Lotto, Money, Rank 등)
- **View**: 입출력과 파싱만 담당 (비즈니스 로직 없음)

---

## 설계 의도 (Why)

### 1) 컨트롤러의 재입력 루프로 우테코 예외 정책 준수
```java
private Money readValidMoney() {
    while (true) {
        try {
            String input = inputView.readMoney();
            int amount = InputParser.parseMoney(input);
            return new Money(amount);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}
```
- 입력 단계마다 `while (true) { try { ... } catch (e) { [ERROR] ... } }`
- 도메인/파서는 예외만 던지고, **흐름 제어는 컨트롤러가 담당**

### 2) 일급 컬렉션 `Lottos`에 핵심 로직 위임
```java
// 서비스가 직접 반복하지 않고 Lottos에게 책임 위임
public Result evaluate(Lottos lottos, WinningNumbers winning) {
    return lottos.evaluate(winning);
}
```
- 컬렉션 관련 규칙(집계/순회)은 컬렉션이 가진다
- 서비스는 단순히 조합만 담당 → **응집도와 테스트 용이성 향상**

### 3) `Rank` enum으로 로직 응집
```java
public static Rank from(int matchCount, boolean hasBonus) {
    if (matchCount == 6) return FIRST;
    if (matchCount == 5 && hasBonus) return SECOND;
    if (matchCount == 5) return THIRD;
    // ...
}
```
- `Rank.from(match, bonus)`로 등수 판정
- `getPrize()`/`getDescription()` 제공
- **if/switch 분기를 enum으로 캡슐화**

### 4) 불변성과 방어적 설계
```java
public Lotto(List<Integer> numbers) {
    validate(numbers);
    this.numbers = numbers.stream()
        .sorted()
        .toList(); // 새 불변 리스트 생성
}
```
- 외부에서 전달받은 컬렉션을 정렬 후 **새 리스트로 저장**
- `Result`는 내부 `EnumMap`을 노출하지 않고 `getCount(rank)`, `getTotalPrize()`만 제공

### 5) 의존성 주입(DI)로 테스트 가능성 확보
```java
public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();
        LottoService service = new LottoService(new RandomLottoGenerator());
        
        LottoController controller = new LottoController(inputView, outputView, service);
        controller.run();
        
        Console.close();
    }
}
```
- `Application`이 모든 의존성을 생성해 컨트롤러에 **생성자 주입**
- 콘솔 없이도 Mock 객체로 컨트롤러 테스트 가능

---

## 패키지 구조

```
src/main/java/lotto
├── Application.java
├── controller
│   └── LottoController.java
├── service
│   └── LottoService.java
├── domain
│   ├── Lotto.java
│   ├── Lottos.java
│   ├── Money.java
│   ├── Rank.java
│   ├── Result.java
│   ├── WinningNumbers.java
│   └── generator
│       └── RandomLottoGenerator.java
└── view
    ├── InputParser.java
    ├── InputView.java
    └── OutputView.java

src/test/java/lotto
├── domain
│   ├── LottoTest.java
│   ├── LottosTest.java
│   ├── MoneyTest.java
│   ├── RankTest.java
│   ├── ResultTest.java
│   ├── WinningNumbersTest.java
│   └── generator
│       └── RandomLottoGeneratorTest.java
├── service
│   └── LottoServiceTest.java
└── view
    └── InputParserTest.java
```

---

## 등수 정의

| 등수 | 조건         | 상금           |
|-----|--------------|----------------|
| 1등 | 6개 일치     | 2,000,000,000원 |
| 2등 | 5개 + 보너스 | 30,000,000원   |
| 3등 | 5개          | 1,500,000원    |
| 4등 | 4개          | 50,000원       |
| 5등 | 3개          | 5,000원        |
| 꽝  | 0~2개        | 0원            |

---

## 테스트 전략

### 우테코 규칙 준수
- ✅ UI(System.in/out) 로직은 테스트 제외
- ✅ 단위 테스트 대상: 모든 도메인, 서비스, 파서
- ✅ 예외 메시지도 검증하여 "기능은 맞는데 메시지가 틀린" 오류 방지
- ✅ 서비스 테스트는 서비스의 책임만 검증 — 도메인 검증 중복 금지

### 테스트 커버리지
```
domain/
├── Lotto: 생성 검증(개수/범위/중복), 일치 개수 계산, 정렬
├── Lottos: 여러 로또 당첨 평가
├── Money: 금액 검증(단위/최소), 티켓 개수/수익률 계산
├── Rank: 등수 판정(6가지 케이스), 상금/설명 문자열
├── Result: 등수 집계, 총 상금 계산
├── WinningNumbers: 보너스 검증(범위/중복), 일치 개수/보너스 판정
└── RandomLottoGenerator: 6개 생성, 범위, 중복 없음

service/
└── LottoService: 구매 개수 정확성, evaluate 위임 확인

view/
└── InputParser: 금액/당첨번호/보너스 파싱, 예외 메시지
```

---

## 실행 예시

### 정상 동작
```
구입 금액을 입력해 주세요.
8000

8개를 구매했습니다.
[1, 3, 5, 14, 22, 45]
[2, 13, 22, 32, 38, 45]
[7, 11, 16, 35, 36, 44]
[1, 8, 11, 31, 41, 42]
[13, 14, 16, 38, 42, 45]
[7, 11, 30, 40, 42, 43]
[2, 13, 22, 32, 42, 45]
[8, 21, 23, 41, 42, 43]

당첨 번호를 입력해 주세요.
1,2,3,4,5,6

보너스 번호를 입력해 주세요.
7

당첨 통계
---
3개 일치 (5,000원) - 1개
4개 일치 (50,000원) - 0개
5개 일치 (1,500,000원) - 0개
5개 일치, 보너스 볼 일치 (30,000,000원) - 0개
6개 일치 (2,000,000,000원) - 0개
총 수익률은 62.5%입니다.
```

### 예외 처리 (재입력 루프)
```
구입 금액을 입력해 주세요.
1500
[ERROR] 구입 금액은 1000원 단위여야 합니다.
8000

당첨 번호를 입력해 주세요.
1,2,3,4,5,5
[ERROR] 로또 번호에 중복이 없어야 합니다.
1,2,3,4,5,6

보너스 번호를 입력해 주세요.
6
[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.
7
```

---

## 브랜치/커밋 전략

### 브랜치 운영
- 기능 단위 브랜치: `feat/입력-검증`, `feat/로또-발급`, `test/도메인-검증`
- 작은 PR로 머지, 모든 PR은 녹색 테스트 보장
- main 브랜치 직접 커밋 금지

### 커밋 컨벤션
Angular 컨벤션 사용:
```
feat: 로또 자동 발급 기능 추가
test: Money 유효성 검증 예외 메시지 보강
refactor: Rank 출력 순서를 displayOrder로 이전
docs: README 설계 의도 섹션 추가
```

---

## 제출 전 체크리스트

- [ ] `./gradlew clean test` 전부 통과
- [ ] 콘솔 출력/포맷 요구사항과 완전히 동일
- [ ] 예외 메시지 `[ERROR]` 접두 및 재입력 루프 동작 확인
- [ ] UI 테스트 없음(우테코 규칙 준수)
- [ ] 불필요한 주석/디버그 출력 제거
- [ ] 모든 도메인 객체 불변성 보장