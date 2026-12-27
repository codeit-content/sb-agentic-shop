# 챕터 2. 에이전틱 코딩 기본기

`chapter-2`에서는 IDE로 쇼핑몰 코드를 열고 Codex의 설명을 실제 코드와 대조해 봅니다. 기존 주문은 조회하거나 취소할 수 있습니다. 장바구니에 담긴 상품으로 새 주문을 만드는 API는 아직 구현되지 않았습니다.

## 코드에서 살펴볼 곳

| 질문 | 참고할 자료 |
| --- | --- |
| 장바구니에 담은 수량과 상품 재고는 어디에서 읽을까요? | `CartItem`, `Product` |
| 취소 요청은 어떤 코드를 거칠까요? | `OrderController`, `OrderService`, `Order` |
| 기존 테스트는 이슈의 증상까지 확인할까요? | `docs/issue.md`, `docs/api.md`, `OrderApiTest` |
| 현재 판매가와 주문 당시의 가격은 어디에 기록될까요? | `Product`, `OrderItem`, `ShopApiTest` |

## 실행 환경

JDK 21을 사용합니다. macOS에서는 `./gradlew test`, Windows PowerShell에서는 `.\gradlew.bat test`로 기존 테스트를 실행할 수 있습니다.

기존 주문은 초기 데이터로 제공됩니다. 서버를 새로 시작하면 사용자 2의 주문 1에 노트 한 권이 담겨 있습니다. `shop.http`에서 기존 주문을 취소하기 전후의 재고를 조회할 수 있습니다.
