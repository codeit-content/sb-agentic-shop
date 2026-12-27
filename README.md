# Spring 개발자를 위한 에이전틱 코딩 실습 쇼핑몰

코딩 에이전트와 함께 장바구니 주문 API를 구현하고 주문 취소 버그를 해결하는 Spring Boot 프로젝트입니다.

| 레슨 | 시작 브랜치 | 시작할 때의 상태 |
| --- | --- | --- |
| 챕터 2. 에이전틱 코딩 기본기 | `chapter-2` | 기존 주문을 조회하거나 취소할 수 있습니다. 코드와 테스트를 읽으며 에이전트의 설명을 확인합니다. |
| 3-1. 주문 API 구현 | `chapter-3-1` | 상품과 장바구니, 주문 조회 기능이 있습니다. 장바구니에 담긴 상품을 주문하는 API를 추가합니다. |
| 3-2. 주문 취소 버그 해결 | `chapter-3-2` | 주문 생성과 취소 기능이 있습니다. 주문을 취소해도 재고가 복구되지 않는 버그를 수정합니다. |

## 실습 준비

GitHub에서 이 저장소를 개인 계정으로 Fork하세요. 세 브랜치가 모두 필요하니 **기본 브랜치만 복사하는 옵션을 해제**해 주세요.

방금 만든 저장소의 Code 메뉴에서 복제 주소를 복사하세요. 아래 명령의 `저장소_주소`를 복사한 주소로 바꿔 한 번만 복제합니다.

```sh
git clone --branch chapter-2 "저장소_주소" sb-agentic-shop
cd sb-agentic-shop
git remote -v
git branch -r
git status -sb
```

`origin`이 개인 Fork를 가리키고 위 표의 세 브랜치가 모두 보이는지 확인하세요. 챕터 2에서는 `chapter-2`를 그대로 사용합니다.

## 테스트와 서버 실행

IDE에서 `sb-agentic-shop` 폴더를 열고 프로젝트와 Gradle이 모두 JDK 21을 사용하도록 설정하세요. 첫 빌드에는 인터넷 연결이 필요합니다. 프로젝트 루트에서 운영체제에 맞는 명령을 실행하세요.

| 작업 | macOS | Windows PowerShell |
| --- | --- | --- |
| 버전 확인 | `java -version` | `java -version` |
| 전체 테스트 | `./gradlew test` | `.\gradlew.bat test` |
| 서버 시작 | `./gradlew bootRun` | `.\gradlew.bat bootRun` |

서버가 시작되면 http://localhost:8080/products 에서 상품을 확인하세요. 실습 브랜치의 `docs/api.md`에는 API 명세와 초기 데이터가, `shop.http`에는 요청 예시가 있습니다. 로그인 없이 사용자 ID로 요청을 보내며, 서버를 다시 시작하면 H2 메모리 데이터베이스가 초기화됩니다.

## 챕터 3 실습 브랜치

두 실습은 어느 쪽부터 시작해도 됩니다. 브랜치를 전환하기 전에 Codex와 서버를 종료하고 `git status`로 확인한 변경 사항을 현재 브랜치에 보관하세요. 아래 명령은 각 실습을 처음 시작할 때만 사용합니다. 실습을 이어 갈 때는 `git switch my/orders` 또는 `git switch my/cancel-stock`으로 기존 작업 브랜치로 이동하세요.

### 3-1. 주문 API 구현

```sh
git switch -c my/orders origin/chapter-3-1
git status -sb
```

주문 생성 API와 테스트를 구현하고 검증한 변경 사항을 `my/orders`에 커밋하세요.

### 3-2. 주문 취소 버그 해결

```sh
git switch -c my/cancel-stock origin/chapter-3-2
git status -sb
```

개인 Fork에서 Issues를 활성화하고 [운영팀의 제보](docs/issue.md)로 이슈를 등록하세요. GitHub MCP로 이슈를 읽고 버그를 재현해 수정합니다.

수정 코드와 재현 테스트를 커밋한 뒤 작업 브랜치를 Push하세요. GitHub MCP로 PR을 만들 때 두 브랜치가 **같은 개인 Fork**에 있는지 확인하세요.

- 작업 브랜치(head)는 `my/cancel-stock`입니다.
- 대상 브랜치(base)는 `chapter-3-2`입니다.

PR 본문에 이슈 링크와 원인, 수정 내용, 수정 전후의 재고 변화와 테스트 결과를 담으세요.
