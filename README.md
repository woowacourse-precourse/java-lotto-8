# java-lotto-precourse

## 기능 체크리스트
- [ ] 사용자에게 입력 받기
- [ ] 입력값 데이터 구조에 맞게 변환
- [ ] 로또 발행
- [ ] 당첨 여부 체크
- [ ] 수익률 분석
- [ ] 데이터를 출력 형식에 맞게 변환 후 출력

## 클래스 설계
1. Lotto : Lotto 번호 저장 객체
2. LottoMachine : Lotto번호 발행 객체
3. WinningChecker : 당첨번호 비교 및 등수를 파악하는 클래스
4. ProfitAnalyzer : 수익률 분석 클래스
5. InputView, OutputView : 입출력 담당 클래스
6. Parser : 입출력 변환 클래스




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
우선 Lotto번호를 저장해둘 Lotto클래스 필요할것 같다. 근데 이 클래스는 문제에서 주어졌기 때문에 우선 고려 X<br>
그리고 Lotto 발행하는 클래스, 로또번호와 당첨번호를 비교해서 등수를 파악하는 클래스, 수익률 계산하는 클래스, 입,출력클래스, 입출력과 데이터구조를 변환해주는 클래스 일단 6개클래스로 구분해둔다.

1. Lotto : Lotto 번호 저장 객체
2. LottoMachine : Lotto번호 발행 객체
3. WinningChecker : 당첨번호 비교 및 등수를 파악하는 클래스
4. ProfitAnalyzer : 수익률 분석 클래스
5. InputView, OutputView : 입출력 담당 클래스
6. Parser : 입출력 변환 클래스







</details>


