# Spring MVC 수업 예제 (coffee)

SB 17기 "Spring MVC: 비즈니스 로직" 토픽에서 따라 만드는 `coffee` 프로젝트의 완성 코드입니다.
Spring Boot 4.1.2, Java 21, Gradle(Groovy)로 확인했습니다. 수업 중 막히면 같은 파일을 열어 비교하세요.

| 장 | 패키지와 파일 |
|---|---|
| 4장 Spring Boot MVC 시작하기 | `hello/HelloController`, `static/index.html` |
| 6장 기본적인 요청 처리하기 | `member/MemberController`, `member/dto/MemberDto`, `order/OrderController`, `templates/member*.html`, `templates/order*.html`, `templates/cookieSet.html`, `templates/memberForm.html` |
| 7장 파일 업로드 | `coffee/CoffeeController`, `templates/upload*.html`, `application.yaml`의 `spring.servlet.multipart` |
| 8장 응답 데이터 처리하기 | `coffee/CoffeeApiController`, `member/MemberApiController`, `member/dto/MemberResponse`, `header/HeaderController`, `CoffeeController.downloadImage()` |
| 9장 예외 처리하기 | `exception/*`, `templates/error/custom-error.html` |
| 참고 자료 RestClient | `client/MemberClientController` |

IntelliJ에서 폴더를 열고 `CoffeeApplication`의 `main`을 실행하면 8080 포트에서 시작합니다.
업로드한 파일은 프로젝트 폴더 아래 `uploads`에 저장됩니다(Git에는 올리지 않습니다).
