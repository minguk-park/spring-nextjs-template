#!/bin/bash

# 프로젝트 초기화 스크립트
# 템플릿에서 새 프로젝트를 생성할 때 프로젝트명을 자동으로 변경합니다.

set -e

echo "=== 프로젝트 초기화 ==="
echo ""

# 프로젝트명 입력
read -p "프로젝트명 (kebab-case, 예: my-blog): " PROJECT_NAME

if [ -z "$PROJECT_NAME" ]; then
  echo "프로젝트명을 입력해주세요."
  exit 1
fi

# 표시명 입력
read -p "표시명 (예: My Blog) [기본: $PROJECT_NAME]: " DISPLAY_NAME
DISPLAY_NAME=${DISPLAY_NAME:-$PROJECT_NAME}

# 변환 함수
to_snake_case() {
  echo "$1" | sed 's/-/_/g'
}

to_pascal_case() {
  echo "$1" | sed 's/-/ /g' | awk '{for(i=1;i<=NF;i++) $i=toupper(substr($i,1,1)) substr($i,2)}1' | sed 's/ //g'
}

SNAKE_NAME=$(to_snake_case "$PROJECT_NAME")
PASCAL_NAME=$(to_pascal_case "$PROJECT_NAME")

echo ""
echo "변환 결과:"
echo "  kebab-case:  $PROJECT_NAME"
echo "  snake_case:  $SNAKE_NAME"
echo "  PascalCase:  $PASCAL_NAME"
echo "  표시명:      $DISPLAY_NAME"
echo ""
read -p "진행할까요? (y/n): " CONFIRM

if [ "$CONFIRM" != "y" ]; then
  echo "취소되었습니다."
  exit 0
fi

echo ""
echo "1/4 파일 내용 치환 중..."

# macOS와 Linux 호환 sed
if [[ "$OSTYPE" == "darwin"* ]]; then
  SED_CMD="sed -i ''"
else
  SED_CMD="sed -i"
fi

# 파일 내용 치환 (순서 중요: 긴 패턴부터)
find . -type f \( -name "*.java" -o -name "*.gradle" -o -name "*.yml" -o -name "*.yaml" \
  -o -name "*.tsx" -o -name "*.ts" -o -name "*.json" -o -name "*.md" -o -name "*.properties" \
  -o -name "*.properties.example" -o -name "Dockerfile" -o -name ".env*" \) \
  ! -path "./.git/*" ! -path "*/node_modules/*" ! -name "init.sh" | while read file; do
  $SED_CMD "s/SpringPractice/${PASCAL_NAME}/g" "$file"
  $SED_CMD "s/spring-practice/${PROJECT_NAME}/g" "$file"
  $SED_CMD "s/spring_practice/${SNAKE_NAME}/g" "$file"
  $SED_CMD "s/Spring Blog/${DISPLAY_NAME}/g" "$file"
  $SED_CMD "s/spring-backend/${PROJECT_NAME}-backend/g" "$file"
  $SED_CMD "s/spring-frontend/${PROJECT_NAME}-frontend/g" "$file"
  $SED_CMD "s/your_database/${SNAKE_NAME}/g" "$file"
  $SED_CMD "s/your-domain\.com/${PROJECT_NAME}.example.com/g" "$file"
done

echo "2/4 Java 디렉토리 이동 중..."

# Java 패키지 디렉토리 이름 변경
OLD_PKG_DIR="backend/src/main/java/com/example/spring_practice"
NEW_PKG_DIR="backend/src/main/java/com/example/${SNAKE_NAME}"

if [ -d "$OLD_PKG_DIR" ]; then
  mv "$OLD_PKG_DIR" "$NEW_PKG_DIR"
fi

OLD_TEST_DIR="backend/src/test/java/com/example/spring_practice"
NEW_TEST_DIR="backend/src/test/java/com/example/${SNAKE_NAME}"

if [ -d "$OLD_TEST_DIR" ]; then
  mv "$OLD_TEST_DIR" "$NEW_TEST_DIR"
fi

echo "3/4 Java 파일 이름 변경 중..."

# Application 클래스 파일명 변경
OLD_APP="${NEW_PKG_DIR}/SpringPracticeApplication.java"
NEW_APP="${NEW_PKG_DIR}/${PASCAL_NAME}Application.java"

if [ -f "$OLD_APP" ]; then
  mv "$OLD_APP" "$NEW_APP"
fi

OLD_TEST="${NEW_TEST_DIR}/SpringPracticeApplicationTests.java"
NEW_TEST="${NEW_TEST_DIR}/${PASCAL_NAME}ApplicationTests.java"

if [ -f "$OLD_TEST" ]; then
  mv "$OLD_TEST" "$NEW_TEST"
fi

echo "4/5 정리 중..."

# sed 백업 파일 삭제 (macOS)
find . -name "*''" -delete 2>/dev/null || true

# 시드 데이터 삭제 (새 프로젝트에서는 불필요)
rm -f "${NEW_PKG_DIR}/seeder/DataSeeder.java"
rmdir "${NEW_PKG_DIR}/seeder" 2>/dev/null || true

# Flyway 시드 마이그레이션 삭제
rm -f backend/src/main/resources/db/migration/V3__seed_data.sql 2>/dev/null || true

echo "5/5 환경 설정 파일 생성 중..."

# example 파일을 실제 설정 파일로 복사
cp backend/src/main/resources/application-local.properties.example \
   backend/src/main/resources/application-local.properties
cp frontend/.env.example frontend/.env

# 이 스크립트 자체 삭제
rm -f init.sh

echo ""
echo "=== 초기화 완료 ==="
echo ""
echo "📌 설정 필요한 파일:"
echo "  1. backend/src/main/resources/application-local.properties"
echo "     → DB명, 비밀번호 수정"
echo "  2. frontend/.env"
echo "     → BACKEND_URL 확인"
echo "  3. .env.example → .env (배포 시)"
echo "     → 도메인, DB 접속 정보 설정"
echo ""
echo "다음 단계:"
echo "  1. 위 파일들 수정"
echo "  2. git init && git add . && git commit -m 'init: ${PROJECT_NAME} 프로젝트 생성'"
echo "  3. backend: ./gradlew bootRun"
echo "  4. frontend: npm install && npm run dev"
echo ""
