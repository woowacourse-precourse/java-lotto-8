# java-lotto-precourse


##  프로젝트 소개 (Project Overview)
- 프로젝트 이름: `우테코 로또 프리코스`
- 간단한 설명: 자바를 활용한 콘솔 기반 로또 게임 프로젝트입니다.  
  사용자로부터 입력을 받고, 랜덤 로또 번호를 생성하여 결과를 출력합니다.
- 구현 목적: 프리코스를 통해 **자바 기본 문법과 객체지향 프로그래밍(OOP) 개념**을 실습하고, **테스트 주도 개발(TDD)**을 경험하기 위해 제작.

##  기능 목록 (Features)
- 사용자가 로또 구매 금액 입력 가능
- 랜덤 로또 번호 생성
- 당첨 번호와 비교하여 결과 출력
- 수익률 계산 및 출력
- 입력 검증 및 예외 처리

##  기술 스택 (Tech Stack)
- 언어: Java
- 테스트: JUnit 5
- 빌드: Gradle
- IDE: IntelliJ IDEA 추천

##  설치 및 실행 방법 (Installation & Usage)
```bash
# 프로젝트 클론
git clone https://github.com/gogogo192/java-lotto-8
# 프로젝트 디렉토리 이동
cd java-lotto-8
# 빌드 및 실행
./gradlew run


##  클래스 구조 (Class Overview)
# 클래스명	역할
InputView	사용자 입력 처리 (구입 금액, 당첨 번호, 보너스 번호) 및 검증
InputValidator	입력 값 검증 담당 (숫자 여부, 범위, 개수, 중복 등)
Lotto	한 장의 로또 번호를 객체로 표현, 번호 유효성 검증 포함
LottoGenerator	랜덤 로또 번호 생성, 여러 장 생성 가능
LottoRankCalculator	로또 번호와 당첨 번호 비교, 등수 결정
LottoGame	게임 흐름 관리, 입력 → 로또 생성 → 결과 출력 → 수익률 계산