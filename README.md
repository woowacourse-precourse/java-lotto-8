# java-lotto-precourse

## 프로젝트 개요
사용자가 구입 금액을 입력하면 금액에 맞춰 로또를 자동 발행하고,  
당첨 번호와 보너스 번호를 입력받아 **등수별 당첨 통계**와 **총 수익률**을 계산해 출력하는 콘솔 프로그램입니다.  
TDD 방식과 객체지향 원칙에 따라 각 기능을 독립 클래스로 분리하여 설계하였습니다.

---

## 실행 흐름

1. 사용자에게 구입 금액 입력받기  
2. 금액 단위 검증 (1,000원 단위)  
3. 입력 금액만큼 로또 발행  
4. 발행된 로또 번호 출력  
5. 당첨 번호와 보너스 번호 입력  
6. 당첨 등수 계산  
7. 등수별 당첨 개수 및 총 수익률 계산  
8. 결과 출력

---

## 기능 체크리스트

| 단계 | 기능 | 설명 |
|------|------|------|
| 입력 | 구입 금액 입력 | 숫자만 입력 가능, 1,000원 단위 검증 |
| 발행 | 로또 묶음 발행 | 입력 금액 / 1,000 장 자동 생성 |
| 출력 | 구매 개수 및 로또 번호 출력 | ex) `[8, 21, 23, 41, 42, 43]` |
| 입력 | 당첨 번호 입력 | 쉼표(,)로 구분된 6개의 숫자 입력 |
| 입력 | 보너스 번호 입력 | 1개의 숫자 입력 |
| 판별 | 등수 판단 | 1~5등, 꽝 구분 |
| 통계 | 등수별 당첨 개수 집계 | Map 형태로 반환 |
| 계산 | 총 당첨금 및 수익률 계산 | `(총 상금 / 구입금액) * 100` |
| 출력 | 당첨 통계 및 수익률 출력 | 지정된 형식으로 콘솔 출력 |
| 예외 | 입력 검증 | 잘못된 입력 시 [ERROR] 메시지 출력 |

---

## 학습 및 설계 포인트

### 1. TDD 기반 개발 프로세스
- **RED → GREEN → REFACTOR** 사이클을 반복하며 개발 진행
- 테스트 코드 작성 후 기능 구현, 이후 리팩토링 단계를 체계적으로 수행
- 각 기능을 테스트 가능한 최소 단위로 분리하여 안정성 확보

### 2. 단일 책임 원칙(SRP) 준수
- 모든 클래스는 하나의 역할만 수행하도록 설계
- 예시:
  - `LottoMachine` → 로또 발행만 담당
  - `WinningChecker` → 당첨 결과 계산만 담당
  - `ProfitAnalyzer` → 수익률 계산만 담당
- 책임 분리를 통해 유지보수성과 테스트 용이성을 극대화

### 3. 입력 파싱과 로직의 완전한 분리
- 입력값을 처리하는 `LottoParser`를 도입하여, 비즈니스 로직과 입출력 로직을 분리
- 문자열 → 정수 / 리스트 변환을 별도 클래스에 위임하여 단일 책임 원칙 강화
- 예외 처리를 한 곳에서 일관되게 관리할 수 있도록 구조화

### 4. 컨트롤러 중심의 흐름 제어
- `LottoController`는 전체 프로그램의 **흐름만 제어**
- 각 단계별 세부 동작은 전담 객체에 위임  
  (InputView → Parser → LottoMachine → WinningChecker → ProfitAnalyzer → OutputView)
- MVC 패턴 기반의 구조로 코드 가독성과 구조적 일관성을 유지

## 클래스 설계

| 클래스명 | 역할 | 주요 메서드 |
|-----------|-------|-------------|
| **Lotto** | 로또 한 장의 번호 저장 및 검증 | `getNumbers()` |
| **LottoMachine** | 구입 금액에 따라 로또 자동 발행 | `generateLottos(int money)` |
| **WinningChecker** | 로또와 당첨번호 비교 후 등수 계산 | `judgeRank()`, `getRankCount()` |
| **ProfitAnalyzer** | 당첨금 합산 및 수익률 계산 | `calculateProfit()`, `getProfitRate()` |
| **LottoParser** | 입력 문자열을 정수/리스트로 변환 | `moneyParser()`, `winningNumberParser()`, `bonusNumberParser()` |
| **InputView** | 사용자 입력 처리 | `inputMoney()`, `inputWinningNumber()`, `inputBonusNumber()` |
| **OutputView** | 프로그램 결과 출력 | `lottoListView()`, `lottoResultView()`, `profitRateView()` |
| **LottoController** | 전체 프로그램 흐름 제어 | `run()` |
| **Application** | 진입점 (main) | `main()` |

## 고민 했던 점

### 1. LottoParser 같은 단순한 클래스도 분리해야 할까?

처음엔 `LottoParser`를 따로 만들 필요가 없다고 생각했다.  
입력값을 단순히 `split()`하고 `Integer.parseInt()`만 쓰면 충분했기 때문이다.  
하지만 코드가 늘어나면서 검증과 변환이 복잡해지자,  
결국 Parser를 분리하는 게 낫겠다는 생각이 들었다.  
그렇다면 단순한 로직을 분리할지 말지를 판단하는 기준은 무엇일까?  
즉, **클래스를 분리할 ‘복잡도의 기준’은 어디에 두는 게 좋을까?**

### 2. 입력값 검증의 책임은 어디에 두어야 할까?

금액이 1000원 단위가 아닐 때 예외를 어디에서 처리해야 할지가 고민이 되었다.  
`InputView`에서 입력받자마자 예외를 던질지,  
아니면 로또 발행을 담당하는 `LottoMachine` 내부에서 검증해야 할지 헷갈렸다.  
이 문제를 찾아보니 “입력 검증(Input Validation)”과 “비즈니스 검증(Domain Validation)”의 차이를 구분해야 한다고 한다.  
그렇다면 **이 두 검증의 경계를 어떤 기준으로 나누는 것이 좋을까?**

### 3. 컨트롤러는 프로그램의 흐름을 어디까지 알아야 할까?

`LottoController`를 작성하면서 모든 객체를 직접 호출하는 구조가  
너무 많은 것을 알고 있는 건 아닌가 하는 의문이 생겼다.  
컨트롤러는 흐름만 제어해야 한다는 말을 많이 듣지만,  
실제 코드를 짜보면 “흐름만 제어한다”의 범위가 모호했다.  
입출력을 조합하고 결과를 전달하는 것도 흐름일까, 아니면 로직일까?  
그렇다면 **컨트롤러의 ‘알고 있어도 되는 범위’는 어떤 기준으로 정해야 할까?**





# 문제해결 과정

<details>
<summary>문제해결 과정 (클릭)</summary>

**이 부분은 코드 설계, 구현하는 과정을 정리없이 그냥 막 적은 부분입니다.**

### 요구사항 분석
- 간단한 로또 발매기 구현
- 사용자로부터 로또 구입금액을 입력받아서 구입금액만큼 로또번호를 발행한 뒤 당첨번호와 보너스 번호를 입력받아서 당첨내역및 수익을 출력하는 프로그램

**기능 단위 구분**
- 크게 입출력을 제외하고 3가지의 기능으로 나누면 될 것 같다.
1. 로또 발행(사용자가 입력한 구입금액만큼)
2. 당첨 개수 체크
3. 수익률 분석

- 여기에 입력파싱과 출력형식에 맞춰서 데이터를 출력해주는 기능 2가지 추가
- README.md 에 기능 구분 체크리스트 만들고 commit


우선 pickUniueNumbersInRange() 메소드를 확인해보자 
```java
public static List<Integer> pickUniqueNumbersInRange(
        final int startInclusive,
        final int endInclusive,
        final int count
    ) {
        validateRange(startInclusive, endInclusive);
        validateCount(startInclusive, endInclusive, count);
        final List<Integer> numbers = new ArrayList<>();
        for (int i = startInclusive; i <= endInclusive; i++) {
            numbers.add(i);
        }
        return shuffle(numbers).subList(0, count);
    }
```
숫자범위와 계수를 입력해서 List형태로 반환하는데 정렬은 안되서 반환하는 메소드다.


**클래스 설계를 시작해보자**<br>
우선 문제를 풀어서 다시 써보자<br><br>
사용자가 돈을 입력하면 금액에 맞춰 로또를 발행하고 당첨번호와 보너스 번호를 입력받아서 당첨여부를 확인한 후 당첨금액을 계산해서 수익률은 분석 한뒤 결과를 출력한다
<br><br>
위 문장을 세분화 해보면
1. 사용자가 구입금액을 입력한다.
2. 금액만큼 로또를 발행한다.
3. 사용자가 담첨번호와 보너스 번호를 입력한다.
4. 발행된 로또 각각을 당첨번호와 비교해서 등수를 판단한다.
5. 각 등수별 당첨개수에 따라 총 당첨금액을 계산해 수익률을 계산한다.
6. 결과를 출력한다.

### 클래스 만들기
세분화된 문장을 바탕으로 클래스를 만들어보자<br>
<details>
<summary>Lotto클래스 </summary>
우선 Lotto번호를 저장해둘 Lotto클래스 필요할것 같다. 근데 이 클래스는 문제에서 주어졌기 때문에 우선 고려 X<br>
그리고 Lotto 발행하는 클래스, 로또번호와 당첨번호를 비교해서 등수를 파악하는 클래스, 수익률 계산하는 클래스, 입,출력클래스, 입출력과 데이터구조를 변환해주는 클래스 일단 6개클래스로 구분해둔다.

1. Lotto : Lotto 번호 저장 객체
2. LottoMachine : Lotto번호 발행 객체
3. WinningChecker : 당첨번호 비교 및 등수를 파악하는 클래스
4. ProfitAnalyzer : 수익률 분석 클래스
5. InputView, OutputView : 입출력 담당 클래스
6. Parser : 입출력 변환 클래스

클래스 설계 1차로 완성 됬고 문제에서 주어진 Lotto클래스 먼저 확인 해보면
Lotto 클래스
```java
public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers;
    }

    private void validate(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }
    }

    // TODO: 추가 기능 구현
}
```
LottoTest 테스트 코드
```java
package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

class LottoTest {
    @Test
    void 로또_번호의_개수가_6개가_넘어가면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 6, 7)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("로또 번호에 중복된 숫자가 있으면 예외가 발생한다.")
    @Test
    void 로또_번호에_중복된_숫자가_있으면_예외가_발생한다() {
        assertThatThrownBy(() -> new Lotto(List.of(1, 2, 3, 4, 5, 5)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    // TODO: 추가 기능 구현에 따른 테스트 코드 작성
}
```
테스트 코드를 실행해보면
![](https://velog.velcdn.com/images/rla405/post/ea1e5106-07f3-4d41-8e47-fe7158a22e16/image.png)
중복된 숫자가 있으면 예외가 발생한다 테스트는 아직 구현이 안되있다.

중복된 숫자 예외발생은 현재 데이터 형태가 List이므로 중복데이터 안들어가는 Set구조와 크기를 비교해서 다르면 예외발생시키면 된다.
```java
Set<Integer> uniqueNumbers = new HashSet<>(numbers);
if(uniqueNumbers.size() != numbers.size()){
    throw new IllegalArgumentException("[ERROR] 로또 번호는 중복되면 안됩니다.");
}
```
테스트 코드실행해보면 통과함을 알수있다.
![](https://velog.velcdn.com/images/rla405/post/0b17f5ab-70c3-45e7-96e4-d052f8945011/image.png)

그다음 Lotto에서 필드인 List<integer> numbers는 private로 선언되있기 떄문에 외부에서 사용하지 못한다.
그래서 numbers를 사용할수 있는 메소드를 만들어야 한다.<br>
TDD방식을 연습하기 위해 테스트 코드먼저 작성후에 코드를 구현하는 방식으로 구현할예정, 테스트 결과는 이제 따로 첨부 안하려고 한다.

테스트코드 작성
```java
@Test
void 로또_객체_생성_시_전달된_인자를_출력한다(){
    List<Integer> numbers = List.of(1,2,3,4,5,6);

    Lotto lotto = new Lotto(numbers);

    assertThat(lotto.getNumbers()).isEqualTo(numbers);
}
```
구현 코드
```java
public List<Integer> getNumbers(){
        return numbers;
    }
```
</details>
<br><br>

그다음은 로또발행기를 만들어 보자
<details>
<summary>LottoMachine클래스</summary>
 
LottoMachine클래스는 사용자에게 입력받은 금액에 맞춰 로또를 발행하는 클래스다.

즉 금액을 입력하고 로또 묶음을 반환해야되는 기능을 해야되기때문에 입력금액에 맞게 로또묶음이 발행되는지 테스트코드를 먼저 만들어보자
```java
@Test
    void 입력금액에_따라_로또_묶음이_발행된다(){
        LottoMachine machine = new LottoMachine();

        assertThat(machine.generateLottos(1000)).hasSize(1);
        assertThat(machine.generateLottos(5000)).hasSize(5);
    }
```
아직 코드를 구현하지 않았기때문에 테스트는 당연히실패 
이제 코드를 구현해보면 금액을 입력받고 Lotto객체가 저장되는 List를 만들어 반환해야되므로
```java
public List<Lotto> genereateLottos(int money){
    return lottos
}
``` 
메소드 선언하고 내부 로직을만들면
```java
int count = money / 1000;
List<Lotto> lottos = new ArrayList<>();
for(int i=0; i<count; i++){
    lottos.add(new Lotto(Randoms.pickUniqueNumbersInRange(1, 45, 6)));
}
```
이제 코드 작성하고 테스트 해보자.
![](https://velog.velcdn.com/images/rla405/post/455d9e55-327b-4dfd-988f-4901c5d8ed8c/image.png)

테스트 성공완료

</details>

</details>

<details>
<smmary> 2차 구현과정</summary>

뭔가 정리가 안된다 무작정 구현에 들어가서 그런건지 TEST에 익숙하지 않아서 그런건지 자꾸 막혀서 처음부터 다시 설계 -> 테스트 코드 -> 구현으로 들어가기로 했다 설계부터 다시해보자<br><br>
무엇을 할지는 정했는데 어떻게 할지가 없는것 같다 다시 정리해보면
사용자로부터 금액과 당첨번호를 입력받고 금액만큼 로또발행한후 등수별로 몇개가 당첨됬는지 그리고 당첨금이 얼마인지 계산후에 수익률과 당첨결과, ERROR를 출력하는 프로그램이다<br><br>

기능을 다시 나눠보면 입력, 로또발행, 당첨결과 확인, 당첨금 계산, 수익률 계산, 결과출력 6개의 기능으로 크게 나눌수 있다. 입력, 출력, 데이터구조로 변환하는건 딱 정해져있으니까 로또발행, 당첨결과 확인, 당첨금 계산, 수익률 계산을 먼저 설계해보면 <br><br>

설계가 안된다. 너무 많은걸 한번에 설계하려고해서 그런가? 진짜 세세하게 기능을 다시 나눠보자

1. 사용자에게 금액 입력받기
2. 금액만큼 로또 발행하기
3. 당첨 번호 입력받기
4. 발행된 로또 한장한장을 당첨번호와 비교해서 당첨 등수 확인하기
5. 당첨등수를 바탕으로 총 당첨금 계산하기
6. 당첨금과 산 금액 비교해서 수익률 계산하기
7. 결과 출력하기

- InputView, OutputView, Parser : 1,7번 기능
- Lotto : Lotto한장을 담당하는 클래스
- LottoMachine : 2번 기능
- WinningChecker : 4번 기능
- ProfitAnalyzer : 5,6번 기능
- Controller : 전체 흐름 조작

컨트롤러에서 어떻게 할지를 먼저 생각해보자
1. InputView를 이용해 사용자에게 금액입력을 먼저 받고
2. InputView내부에서 Parser를 이용해 알맞은 데이터형식으로 바꿔서 금액을 LottoMachine에게 반환
3. 전달받은 금액에 맞춰서 Lotto를 생성해서 반환(LottoList)
4. InputView를 이용해 당첨번호를 입력받고 전달
5. WinningChecker이 LottoList와 당첨번호를 전달받아서 각 로또와 등수를 반환
6. ProfitAnalyzer이 로또,등수를 계산해서 수익률 계산해서 반환
7. OutputView이용해서 결과 출력 

아 컨트롤러를 먼저 만들어 놓고 그거에따라서 각 객체를 만들면 정리가 쉬울것같다. 컨트롤러 먼저 설계시작
```java
public class LottoController {
    int money = InputView.금액 입력 받기

    List<Lotto> = LottoMachine.발행

    outputview(로또묶음 출력)

    당첨번호 = InputView.당첨번호 받기

    로또, 등수 = winningchecker(로또묶음, 당첨번호)

    수익률 = 프로핏에널라이저(로또, 등수)

    outputview 출력(통계, 수익률)
}
```

이것을 기반으로 다시 시작해보자
Lotto클래스는 완료했고 LottoMachine은 로직만 완성한 상태니까 이제 LottoMachine 클래스 예외처리를 설계하고 구현해보자

금액이 1000원단위로 입력 안되었을때 가능한 수량만큼만 구매해도되고 ERROR처리해도 될것같은데 ERROR처리로 가자 먼저 TESTCODE작성 

```java
@Test
    void 입력이_1000원_단위가_아니면_예외를_발생한다(){
        LottoMachine machine = new LottoMachine();

        assertThatThrownBy(() -> machine.generateLottos(1500))
                .isInstanceOf(IllegalArgumentException.class);
    }
```
코드 구현
```java
    private void validate(int money) {
        if(money % 1000 != 0){
            throw new IllegalArgumentException("[ERROR] 금액은 1000원 단위로 입력해야 합니다..");
        }
    }
```
여기까지 LottoMachine 완성 이제 WinningChecker로 넘어가자
WinnigChecker클래스는 LottoList와 당첨번호를 입력받아서 로또의 등수를 넘겨주는 클래스다
출력형식보면 당첨통계만 필요하니까 그냥 등수만 담은 배열만 넘기면 되지 않나? 각 로또가 몇등인지 판단은 할필요없고 그냥 등수가 몇개인지를 반환하면 될듯하다.

입력받은 로또번호와 당첨번호에따라 등수를 판단하고 등수가 몇개인지 반환한다.
우선 등수판단부터 테스트코드 작성하자

```java
package lotto;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.Assertions.assertThat;

public class WinningCheckerTest {

    @Test
    void 번호가_6개_일치하면_1등을_반환한다() {
        WinningChecker checker = new WinningChecker();
        Lotto lotto = new Lotto(List.of(1,2,3,4,5,6));
        List<Integer> winningNumbers = List.of(1,2,3,4,5,6);
        int bonusNumber = 7;

        assertThat(checker.judgeRank(lotto, bonusNumber, winningNumbers)).isEqualTo("1");

    }

    @Test
    void 번호가_5개_일치하고_보너스_번호가_있으면_2등을_반환한다() {
        WinningChecker checker = new WinningChecker();
        Lotto lotto = new Lotto(List.of(1,2,3,4,5,7));
        List<Integer> winningNumbers = List.of(1,2,3,4,5,6);
        int bonusNumber = 7;

        assertThat(checker.judgeRank(lotto, bonusNumber, winningNumbers)).isEqualTo("2");
    }

    @Test
    void 번호가_5개_일치하면_3등을_반환한다() {
        WinningChecker checker = new WinningChecker();
        Lotto lotto = new Lotto(List.of(1,2,3,4,5,8));
        List<Integer> winningNumbers = List.of(1,2,3,4,5,6);
        int bonusNumber = 7;

        assertThat(checker.judgeRank(lotto, bonusNumber, winningNumbers)).isEqualTo("3");
    }

    @Test
    void 번호가_4개_일치하면_4등을_반환한다() {
        WinningChecker checker = new WinningChecker();
        List<Integer> winningNumbers = List.of(1,2,3,4,8,9);
        int bonusNumber = 7;

        assertThat(checker.judgeRank(lotto, bonusNumber, winningNumbers)).isEqualTo("4");
    }

    @Test
    void 번호가_3개_일치하면_5등을_반환한다() {
        WinningChecker checker = new WinningChecker();
        List<Integer> winningNumbers = List.of(1,2,3,8,9,10);
        int bonusNumber = 7;

        assertThat(checker.judgeRank(lotto, bonusNumber, winningNumbers)).isEqualTo("5");
    }

    @Test
    void 번호가_2개_이하면_꽝을_반환한다() {
        WinningChecker checker = new WinningChecker();
        List<Integer> winningNumbers = List.of(1,2,8,9,10,11);
        int bonusNumber = 7;

        assertThat(checker.judgeRank(lotto, bonusNumber, winningNumbers)).isEqualTo("꽝");
    }
}

```
코드 만들어보면
```java
public String judgeRank(Lotto lotto, int bonusNumber, List<Integer> winningNumber){

        List<Integer> temp = new ArrayList<>(lotto.getNumbers());

        temp.retainAll(winningNumber);

        int matchCount = temp.size();

        if(matchCount == 6){
            return "1";
        }
        if(matchCount == 5){
            if(lotto.getNumbers().contains(bonusNumber)){
                return "2";
            }
            return "3";
        }
        if(matchCount == 4){
            return "4";
        }
        if(matchCount == 3){
            return "5";
        }
        return "꽝";
    }
}
```
![](https://velog.velcdn.com/images/rla405/post/166b47fa-12f6-4db4-b19b-986d7331d495/image.png)

테스트 성공

이제 return값에 맞춰서 등수의 개수를 올려주면 된다.
```java
public Map<String, Integer> getRankCount(List<Lotto> lottos, int bonusNumber, List<Integer> winningNumber){
        Map<String, Integer> result = new HashMap<>();

        for(Lotto lotto : lottos){
            String rank = judgeRank(lotto,  bonusNumber, winningNumber);
            result.put(rank, result.getOrDefault(rank, 0) + 1);
        }

        return result;
    }
```

이제 당첨 금액 계산 및 수익률 분석 클래스를 작성하면 된다.
테스트 코드
```java
package lotto;

import org.junit.jupiter.api.Test;
import java.util.Map;
import static org.assertj.core.api.Assertions.assertThat;

public class ProfitAnalyzerTest {

    @Test
    void 당첨개수에따라_총당첨금을_반환한다(){

        ProfitAnalyzer analyzer = new ProfitAnalyzer();
        Map<String, Integer> rankCount = Map.of("1", 1, "2", 1, "3", 1, "4", 1, "5", 1, "꽝", 1);

        assertThat(analyzer.calculateProfit(rankCount)).isEqualTo(2031555000);
    }

    @Test
    void 총당첨금과_구입금액을_이용해_수익률을_반환한다(){
        ProfitAnalyzer analyzer = new ProfitAnalyzer();
        Map<String, Integer> rankCount = Map.of("1", 1, "2", 1, "3", 1, "4", 1, "5", 1, "꽝", 1);

        assertThat(analyzer.getProfitRate(rankCount, 10000)).isEqualTo(20315550);
    }
}

```

코드구현
```java
package lotto;

import java.util.Map;

public class ProfitAnalyzer {

    private static final int FIRST_PRIZE = 2000000000;
    private static final int SECOND_PRIZE = 30000000;
    private static final int THIRD_PRIZE = 1500000;
    private static final int FOURTH_PRIZE = 50000;
    private static final int FIFTH_PRIZE = 5000;


    public double getProfitRate(Map<String, Integer> rankCount, int money){
        double profitRate = 0;

        profitRate = (double) calculateProfit(rankCount) / money * 100;

        return Math.round(profitRate * 100) / 100;
    }

    public long calculateProfit(Map<String, Integer> rankCount){
        long totalPrize = 0;

        totalPrize += rankCount.get("1") * FIRST_PRIZE;
        totalPrize += rankCount.get("2") * SECOND_PRIZE;
        totalPrize += rankCount.get("3") * THIRD_PRIZE;
        totalPrize += rankCount.get("4") * FOURTH_PRIZE;
        totalPrize += rankCount.get("5") * FIFTH_PRIZE;

        return totalPrize;
    }
}
```

이제 입출력 및 Parser와 컨트롤러 마무리하면된다.




</details>


