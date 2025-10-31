# java-lotto-precourse

## 기능 요구 사항

### Domain

| 기능            | 세부설명                                                                                                                                                                    |
|---------------|-------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Lotto         | - 로또 번호 저장                                                                                                                                                              |
| WinningLotto  | -당첨 번호를 입력 받는다, 그 후에는 BonusNumber도 입력받는다<br>-자동구매 번호가 일치 하는 만큼 정수를 반환한다<br>-자동구매 번호가 보너스 번호랑 일치하는 만큼 반환한다 0이나 1을 반환(전략패턴사용)<br>-보너스 번호 + 당첨 번호 매칭 한값을 반환한다(2등 조건 때문에 이렇게 설정함) |
| LottoTicket   | - 자동 번호 로또                                                                                                                                                              |
| LottoTickets  | - 자동 번호 로또 일급 컬렉션(래퍼클래스)                                                                                                                                                |
| Lottos        | -LottoTickets 과 WinningLotto 를 받아 비즈니스 로직을 실행함                                                                                                                          |
| BonusNumber   | - 보너스 번호를 입력받는다                                                                                                                                                         |
| Money         | - 금액에 관한 로직을 수행한다                                                                                                                                                       |
| PurcahseMoney | - 로또 구입 금액<br>-수익률을 계산후 반환한다                                                                                                                                            |
| Quantity      | -수량                                                                                                                                                                     |
| WinningPlace  | - 전략 패턴을 사용하여 해당 값에 맞는 순위를 반환한다<br>-만약 꼴등이라면 꼴등값은 무효로 처리한다<br>-당첨금액 로직 추가                                                                                               |
|MatchCount| -튜플 기능<br>-보너스 번호제외 매칭 카운트, 보너스번호포함 매칭카운트                                                                                                                               |

### DTO
| 기능            | 세부설명                                                |
|-|-
|LottoRow|-로또의 번호를 전달하는 모델
|WinningStatistic| -당첨 통계를 전달하는 모델
|Result|- 당첨 통계 목록과 총 수익률을 전달하는 모델


### InfraStructure
| 기능                         | 세부설명                                                   |
|----------------------------|--------------------------------------------------------
| RandomLottoNumberGenerator | -1~ 45 번호에서 6개의 중복되지 않는 정수형 리스트를 반환한다                  |
| PurchaseMoneyProvider      | - 구입금액을 저장 및 조회한다  (단일 저장 이다), 없을 경우 ProviderException |
| LottoTicketsProvider       | - 로또 티켓을 저장 및 조회한다 (단일 저장 이다), 없을 경우 ProviderException                          |
| WinningLottoProvider       | - 우승 로또를 저장 및 조회한다 (단일 저장 이다), 없을 경우 ProviderException                          |



### 입력 예외 상황

- 사용자가 잘못된 값을 입력할 경우 IllegalArgumentException을 발생시키고, "[ERROR]"로 시작하는 에러 메시지를 출력 후 그 부분부터 입력을 다시 받는다. 

* IllegalArgumentException
  * LottoException
    * LottoException extends 을 상속해서 사용함  
    * Lotto
      * NumberCountException
      * DuplicateNumberException
      * OutOfRangeException
  
    * Common
      * RemainMoneyException
      * MinimumMoneyException

* IllegalStateException
  * application
    * ProviderException
  * lotto
    * BonusNumberException




| 기능             | 세부설명                                                                                                                                               |
|----------------|----------------------------------------------------------------------------------------------------------------------------------------------------|
| input          | -정수가 아닌 값이 들어올 경우 예외 발생(IllegalArgumentException)                                                                                                  
| Lotto          | -6개 번호가 들어오지 않을 경우 예외 발생(NumberCountException)<br> -중복된 번호가 들어 올 경우 예외 발생(DuplicateNumberException)<br>-숫자가1~45범위가 아닐경우 예외 발생(OutOfRangeException) 
| BonusNumber    | -숫자가1~45범위가 아닐경우 예외 발생(OutOfRageException)                                                                                                         |
| PurchaseMoney  | -구입금액이 1,000원 단위로 나누어 떨어지지 않을경우 예외 발생(RemainMoneyException)<br>-최소 금액 1000원 미만으로 입력 할 경우 예외 발생(MinimumMoneyException)                              |
| WinningLotto   | -보너스 번호가 WinningLotto에 있는 번호랑 중복일 경우 예외 발생(DuplicateNumberException)                                                                               |

## 실행 결과

```java
구입금액을 입력해 주세요.
8000

8개를 구매했습니다.
[8, 21, 23, 41, 42, 43] 
[3, 5, 11, 16, 32, 38] 
[7, 11, 16, 35, 36, 44] 
[1, 8, 11, 31, 41, 42] 
[13, 14, 16, 38, 42, 45] 
[7, 11, 30, 40, 42, 43] 
[2, 13, 22, 32, 38, 45] 
[1, 3, 5, 14, 22, 45]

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
