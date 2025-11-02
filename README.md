# java-lotto-precourse

---

## A. 입력 (각 항목별 커밋)

* [ ] `feat(input): 구입 금액 입력 파싱/트림/숫자만 검증`
* [ ] `feat(input): 구입 금액 1,000원 단위 및 최소 1,000원 검증`
* [ ] `feat(input): 당첨 번호 입력 쉼표 분리 및 공백 트림`
* [ ] `feat(input): 당첨 번호 6개 개수/정수 변환/범위/중복 검증`
* [ ] `feat(input): 보너스 번호 정수/범위 검증 및 당첨번호와 중복 금지`
* [ ] `feat(input): 입력 예외 발생 시 [ERROR] 포맷 출력 및 재입력 루프`


---

## C. 도메인 모델

* [ ] `feat(domain): Lotto 생성 시 6개/범위/중복 검증 + 오름차순 불변화`
* [ ] `feat(domain): WinningNumbers(6개+보너스) 생성 및 검증 로직`
* [ ] `feat(domain): Rank enum 정의(매칭 규칙/상금/Rank.of)`
* [ ] `feat(domain): Result 집계(등수별 카운트/총상금/수익률)`

---

## D. 발행/판정 비즈니스

* [ ] `feat(service): LottoMachine 로또 N장 발행(Randoms.pickUniqueNumbersInRange)`
* [ ] `feat(service): LottoJudge 구매 로또 vs 당첨번호 판정 및 Rank 반환`

---

## B. 출력

* [ ] `feat(view): 구매 수량 "N개를 구매했습니다." 출력`
* [ ] `feat(view): 발행 로또 번호 오름차순 [a, b, c, d, e, f] 형식 출력`
* [ ] `feat(view): 당첨 통계 헤더/구분선 출력`
* [ ] `feat(view): 등수별 결과 포맷 5줄 정확 출력`
* [ ] `feat(view): 총 수익률 소수점 둘째 자리 반올림(%.1f%%) 출력`