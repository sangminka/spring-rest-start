# IntelliJ에서 JPQL Language Injection 켜는 방법

## 1. JPA/Spring 플러그인 활성화 확인

1. `File > Settings` (macOS: `IntelliJ IDEA > Preferences`)
2. `Plugins` 이동
3. 아래 플러그인이 **Enabled**인지 확인
   - `Java Persistence API (JPA)`
   - `Spring` / `Spring Data` (사용 중이면)
4. 꺼져 있으면 활성화 후 IDE 재시작

## 2. `@Query` 문자열에 JPQL 주입하기 (수동)

1. `@Query("select ...")` 문자열 안에 커서 두기
2. `Alt + Enter` (macOS: `Option + Enter`)
3. `Inject language or reference` 선택
4. `JPA QL` 또는 `JPQL` 선택

## 3. 주입 규칙을 전역으로 등록하기

1. `Settings > Editor > Language Injections`
2. `+` 버튼 클릭
3. `Java` 기준으로 새 Injection 추가
4. 대상 패턴을 `@Query` 어노테이션 문자열로 지정
5. Language를 `JPA QL/JPQL`로 선택 후 저장

## 4. 잘 적용됐는지 확인

- 쿼리 키워드(`select`, `from`, `where`) 색상이 일반 문자열 색과 다르게 표시됨
- 엔티티/필드 오타에 대한 경고/하이라이트가 개선됨

## 5. 안 될 때 체크

- Community 에디션에서는 일부 JPA 지원이 제한될 수 있음
- Spring/JPA 플러그인 비활성화 여부 재확인
- 문자열이 너무 동적으로 조합되면 injection이 깨질 수 있음 (`"select " + ...`)
