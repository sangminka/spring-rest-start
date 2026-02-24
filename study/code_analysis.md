# `UserService`와 관련 파일 분석

이 문서는 `UserService.java`와 그 주변 파일들의 역할과 관계를 분석하고, `userPS`라는 변수명의 의미를 설명합니다.

## 파일 요약

| 파일 경로                                                                              | 역할                  | 설명                                                                                                                              |
| -------------------------------------------------------------------------------------- | --------------------- | --------------------------------------------------------------------------------------------------------------------------------- |
| `src/main/java/com/metacoding/springv2/user/User.java`                                   | **JPA Entity**        | 데이터베이스의 `user_tb` 테이블과 매핑되는 객체입니다. 사용자의 속성(id, username 등)을 정의합니다.                               |
| `src/main/java/com/metacoding/springv2/user/UserRepository.java`                         | **Repository**        | `User` 엔티티에 대한 데이터베이스 작업을 처리하는 인터페이스입니다. Spring Data JPA의 `JpaRepository`를 상속받아 구현됩니다.       |
| `src/main/java/com/metacoding/springv2/user/UserService.java`                            | **Service**           | 비즈니스 로직을 처리하는 핵심 클래스입니다. `UserRepository`를 주입받아 데이터베이스 작업을 수행합니다.                             |
| `src/main/java/com/metacoding/springv2/user/UserController.java`                         | **Controller**        | HTTP 요청을 받아 `UserService`에 처리를 위임하고, 그 결과를 HTTP 응답으로 반환하는 클래스입니다.                                  |
| `src/main/java/com/metacoding/springv2/user/UserRequest.java`                            | **Request DTO**       | 클라이언트의 요청 데이터를 담는 객체(Data Transfer Object)입니다. 현재는 비어있지만, 회원가입/수정 등에 사용될 수 있습니다.     |
| `src/main/java/com/metacoding/springv2/user/UserResponse.java`                           | **Response DTO**      | 클라이언트에게 반환할 응답 데이터를 담는 객체입니다. `FindByIdDTO`가 여기에 포함되어 있습니다.                                    |

## `userPS` 변수명의 의미 분석

`UserService.java`의 `findById` 메소드 내에서 다음과 같은 코드를 볼 수 있습니다.

```java
public UserResponse.FindByIdDTO findById(Integer id) {
    User userPS = userRepository.findById(id)
            .orElseThrow(() -> new Exception404("해당 id의 유저를 찾을 수 없습니다 : " + id));
    return new UserResponse.FindByIdDTO(userPS);
}
```

여기서 `userPS`는 변수 이름이며, 타입은 `User`입니다.

-   **`PS`의 의미**: 'Persistence' (영속성)의 약자로 보입니다.
-   **사용 의도**: 이 변수(`userPS`)가 담고 있는 `User` 객체는 `userRepository`를 통해 데이터베이스에서 직접 조회한, **영속성 컨텍스트에 의해 관리되는 엔티티**임을 명시하기 위한 저자만의 명명 규칙입니다.

즉, `userPS`는 '영속화된(Persisted) User 객체'라는 의미를 나타내는 변수명입니다. 이는 일반적인 DTO 객체나 임시로 생성된 객체와 구분하기 위한 스타일로, 이 프로젝트의 원작자가 따른 특정 개발 철학이나 교육 과정에서 비롯되었을 가능성이 높습니다.

## 파일 간의 상호작용 흐름

1.  **Client**가 `GET /api/users/{id}` API를 호출합니다.
2.  **`UserController`**가 요청을 받아 `{id}` 값을 `UserService.findById(id)` 메소드로 전달합니다.
3.  **`UserService`**는 주입받은 `UserRepository`를 사용하여 데이터베이스에서 `User` 객체를 조회합니다. 이 객체를 `userPS` 변수에 저장합니다.
4.  **`UserService`**는 `userPS` 객체의 정보를 `UserResponse.FindByIdDTO` 객체에 복사하여 생성합니다.
5.  **`UserController`**는 `UserService`로부터 받은 DTO를 성공 응답(`ResponseEntity`)으로 감싸 **Client**에게 반환합니다.

이러한 구조는 각 클래스의 역할을 명확히 분리(Controller, Service, Repository)하고, 데이터베이스 엔티티(`User`)가 API 경계를 넘어 직접 노출되지 않도록 DTO를 사용하는 좋은 설계 패턴을 따르고 있습니다.
