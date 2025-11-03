java-lotto-precourse
# 프로젝트 소개 (Project Overview)

## 프로젝트 이름: 우테코 로또 프리코스

설명: 자바 기반 콘솔 로또 게임 프로젝트로, 사용자 입력을 받고 랜덤 로또 번호를 생성하여 결과를 출력합니다.

# 목표:

자바 기본 문법과 객체지향 프로그래밍(OOP) 학습

테스트 주도 개발(TDD) 경험

입력 검증과 예외 처리 이해

기능 목록 (Features)

사용자 로또 구매 금액 입력

랜덤 로또 번호 생성 및 여러 장 구매 가능

당첨 번호와 비교 후 결과 출력

수익률 계산 및 출력

입력 검증 및 예외 처리 (숫자, 범위, 중복, 개수 등)

테스트 케이스로 각 기능 검증

# 기술 스택 (Tech Stack)

언어: Java 21

테스트: JUnit 5, AssertJ

빌드: Gradle

IDE: IntelliJ IDEA

설치 및 실행 방법 (Installation & Usage)
# 프로젝트 클론
git clone https://github.com/gogogo192/java-lotto-8

# 프로젝트 디렉토리 이동
cd java-lotto-8

# 빌드 및 실행 (Windows / Linux / macOS)
./gradlew run

# 테스트 실행
 모든 테스트 실행
./gradlew test

# 클래스 구조 (Class Overview)
클래스명	역할
InputView	사용자 입력 처리 (구입 금액, 당첨 번호, 보너스 번호) 및 검증
InputValidator	입력 값 검증 (숫자 여부, 범위, 개수, 중복)
Lotto	한 장의 로또 번호를 객체로 표현, 번호 유효성 검증 포함
LottoGenerator	랜덤 로또 번호 생성 및 여러 장 생성 가능
LottoRankCalculator	로또 번호와 당첨 번호 비교, 등수 결정
OutputView	로또 결과 출력 및 수익률 계산 결과 출력
Game	전체 게임 흐름 관리 (입력 → 로또 생성 → 결과 출력 → 수익률 계산)
테스트 구조 (Test Overview)

ApplicationTest : 전체 게임 기능 및 예외 케이스 테스트

LottoTest : Lotto 객체 검증 (개수, 중복)

PersonalTest : Rank 계산, 보너스 번호 중복 등 핵심 로직 검증

예외 처리

로또 번호 개수 오류: [ERROR] 숫자는 6개여야 합니다

번호 중복: [ERROR] 중복된 숫자가 있습니다

보너스 번호 중복: [ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다

구매 금액 숫자 외 입력: [ERROR] 숫자만 입력해야 합니다

범위 벗어난 번호: [ERROR] 1~45 사이 숫자만 가능합니다