# 구현한 기능

---

## Domain

### Lotto 

-[x] Lotto가 특정 번호를 포함하는지 확인하는 기능을 구현한다.
-[x] Lotto가 다른 로또와 몇 개의 번호가 일치하는지 계산하는 기능을 구현한다.
-[x] 생성 시점에 번호가 6개가 아닌 경우 IllegalArgumentException을 발생시킨다.
-[x] 생성 시점에 번호가 1~45의 범위를 벗어어나는 경우 IllegalArgumentException을 발생시킨다.
-[x] 생성 시점에 번호가 중복되는 경우 IllegalArgumentException을 발생시킨다.

### WinningLotto

-[x] Lotto 객체(당첨 번호 6개)와 int bonusNumber(보너스 번호 1개)를 가진다.
-[x] 생성 시점에 보너스 번호가 1~45의 범위를 벗어나는 경우 IllegalArgumentException을 발생시킨다.
-[x] 생성 시점에 보너스 번호가 당첨 번호 6개와 중복되는 경우 IllegalArgumentException을 발생시킨다.
-[x] Lotto 객체가 보너스 번호를 포함하는지 확인하는 기능을 구현한다.

### Lottos

-[x] Lottos 클래스는 List<Lotto>를 통해 구매한 로또 전체를 관리한다.
-[x] 생성 시점에 구매한 로또가 1장 이상인지 검증한다.
-[x] 가격과 랜덤 번호 생성을 통해 여러 장의 로또를 구매하는 정적 팩토리 메서드를 구현한다.
-[x] 구매한 로또 전체에 대해 당첨 통계를 계산하는 기능을 구현한다.
-[x] 0원 보다 작거나 가격이 1,000원 단위가 아닌 경우 IllegalArgumentException을 발생시킨다.

### Rank

-[x] 1등부터 5등, 그리고 꽝(MISS)까지의 당첨 기준과 상금을 enum으로 정의한다.
-[x] 일치 개수와 보너스 일치 여부를 받아 Rank를 반환하는 정적 팩토리 메서드를 구현한다.

### LottoResult

-[x] Map<Rank, Integer>를 통해 각 등수별 당첨 횟수를 저장한다.

### LottoNumberGenerator

-[x] 1~45 범위의 중복되지 않는 6개 숫자를 생성하는 기능을 구현한다.

## View

### ConsoleInput

-[x] 로또 구입 금액을 입력받는 기능을 구현한다.
-[x] 당첨 번호 6개를 쉼표(,)로 구분하여 입력받는 기능을 구현한다.
-[x] 보너스 번호 1개를 입력받는 기능을 구현한다.

### ConsoleOutput

-[x] 각 기능별 안내 메시지(구입 금액 입력, 당첨 번호 입력, 보너스 번호 입력)를 출력한다.
-[x] 구매한 로또의 개수를 출력한다. (예: "8개를 구매했습니다.")
-[x] 구매한 로또 6개 번호를 오름차순으로 정렬하여 모두 출력한다. (예: [8, 21, 23, 41, 42, 43])
-[x] 최종 당첨 통계를 출력한다. (등수별 일치 개수 및 금액)
-[x] 총 수익률을 계산하여 소수점 둘째 자리에서 반올림하여 출력한다. (예: "총 수익률은 62.5%입니다.")

## Controller

### LottoGameController

-[x] run() 메서드를 통해 게임의 전체 흐름(입력 -> 구매 -> 발행 -> 당첨 번호 입력 -> 결과 계산 -> 출력)을 제어한다.
-[x] 구매 개수만큼 LottoNumberGenerator를 호출하여 Lottos 객체를 생성한다.
-[x] Lottos 객체와 WinningLotto 객체를 이용해 LottoResult를 생성한다.
-[x] LottoResult를 ConsoleOutput에 전달하여 최종 결과를 출력한다.