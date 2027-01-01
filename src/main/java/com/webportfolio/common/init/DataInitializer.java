package com.webportfolio.common.init;

import com.webportfolio.career.domain.Career;
import com.webportfolio.career.domain.CareerRepository;
import com.webportfolio.project.domain.Project;
import com.webportfolio.project.domain.ProjectRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final CareerRepository careerRepository;
    private final ProjectRepository projectRepository;

    public DataInitializer(CareerRepository careerRepository,
                           ProjectRepository projectRepository) {
        this.careerRepository = careerRepository;
        this.projectRepository = projectRepository;
    }

    @Override
    public void run(String... args) {

        if (careerRepository.count() == 0) {

            careerRepository.save(new Career(
                    "kt ds",
                    "백엔드 개발자 (프리랜서)",
                    "2026.08 ~ ing",
                    "AICE 국내·글로벌 자격인증 및 교육 플랫폼 개발·운영, 인증 및 권한 관리 개선"
            ));

            careerRepository.save(new Career(
                    "포스코DX",
                    "백엔드 개발자(프리랜서)",
                    "이전 경력",
                    "ECM 문서 권한 관리 기능과 웹·API 개발 및 운영, Java 11에서 17로 마이그레이션"
            ));

            careerRepository.save(new Career(
                    "키즈노트 2022.08 ~ 2024.02",
                    "백엔드 개발자",
                    "경력",
                    "플랫폼개발팀 : 자동화 개발 및 자동화 스크립트 개발, API 자동화 개발"
            ));

            careerRepository.save(new Career(
                    "더블다운인터액티브 2020.08 ~ 2021.12",
                    "백엔드 개발자",
                    "경력",
                    "서버개발팀 : API개발, AB 테스트 개발, ADMIN 유지보수 및 배포"
            ));

            careerRepository.save(new Career(
                    "차이의발견 2019.09 ~ 2020.02",
                    "백엔드 개발자",
                    "경력",
                    "서비스개발팀 : 하이브리드 웹앱 서비스 개발 및 유지보수 배포"
            ));

            careerRepository.save(new Career(
                    "한국정보인증 2017.09 ~ 2018.06",
                    "백엔드 개발자",
                    "경력",
                    "서비스개발팀 : API개발, ADMIN 유지보수 및 배포"
            ));
        }

        if (projectRepository.count() == 0) {

            // =========================================================
            // 1. kt ds - AICE AI 자격인증 플랫폼 개발 및 운영
            // =========================================================

            projectRepository.save(new Project(
                    "AICE AI 자격인증 플랫폼 개발 및 운영",
                    "kt ds",
                    """
                    AI 자격시험 접수와 온라인 교육 상품 구매를 위한 Java·Spring Boot API 개발 및 운영
                    Vue.js 기반 사용자·관리자 화면 개발
                    API 중복 호출 방지 및 서비스 장애 원인 분석·개선
                    Azure AKS와 AWS EKS에서 서비스 운영
                    GitHub Actions와 Argo CD를 활용한 배포 및 운영
                    AICE Basic 오프라인 시험의 일정 등록, 시험장·시간 선택, 접수확인서 출력 기능 확장
                    제휴학교 문의 및 신청서 첨부 기능 개발, 학교별 할인 기간과 회원별 사용 한도 관리 기능 구현
                    시험과 강의를 함께 구매해도 주문당 한 번만 할인을 차감하고, 전체 취소 시 사용 횟수를 복원하도록 구현
                    1:1 문의 유형을 6개에서 12개로 세분화하고 기존 문의 코드와 새 분류를 연결해 목록·엑셀·일일 리포트에 적용
                    문의 유형과 시험 등급 120개 조합으로 관리자 목록과 엑셀의 검색 조건을 로컬에서 검증
                    """,
                    """
                    Java 17
                    Spring Boot 3.3
                    Azure AKS
                    AWS EKS
                    GitHub Actions
                    Argo CD
                    JPA
                    QueryDSL
                    PostgreSQL
                    Spring JDBC
                    Vue.js 3
                    JavaScript
                    Gradle
                    Git
                    """,
                    """
                    동시 주문에 대비해 회원별로 잠금을 적용하고 할인 한도 확인과 사용 이력 저장을 하나의 트랜잭션으로 처리하는 방법을 익혔습니다.
                    기존 문의 데이터를 유지하면서 분류를 바꾸는 과정에서 화면과 API의 버전 차이가 조회 결과에 미치는 영향을 확인했습니다.
                    """
            ));

            // =========================================================
            // 2. kt ds - AICE Global
            // =========================================================

            projectRepository.save(new Project(
                    "AICE Global 교육 및 자격인증 서비스 개발·API 연동",
                    "kt ds",
                    """
                    해외 학습자를 위한 회원정보 관리 API와 프로필·온라인 학습·시험 결과 화면 개발
                    국내 회원과 글로벌 회원의 프로필 수정 요청을 분리하고 국가·국적·시간대·언어 정보를 별도로 관리
                    강의별 시청 기록을 연동해 나의 학습 화면에 VOD 진도율과 수강 상태 표시
                    이어보기 시 수강 중인 강의를 우선 열고, 시청을 마친 경우 강의 순서에 따라 다음 강의로 이동하도록 개선
                    응시 회차별 점수와 합격 여부를 조회하는 화면을 개발하고 성적표 인쇄 시 이미지가 깨지는 문제 수정
                    """,
                    """
                    Java 17
                    Spring Boot
                    JPA
                    Vue.js 3
                    Pinia
                    PostgreSQL
                    Vite
                    JavaScript
                    Axios
                    """,
                    """
                    국내·글로벌 서비스가 회원 시스템을 공유하는 환경에서 요청 DTO와 저장 로직을 분리해 변경 범위를 관리하는 방법을 익혔습니다.
                    여러 과목에 걸친 이어보기 오류를 수정하며 강의 순서와 시청 상태를 함께 고려해야 다음 강의를 정확히 선택할 수 있음을 배웠습니다.
                    """
            ));

            // =========================================================
            // 3. kt ds - AICE 보안 및 인증 시스템 개선
            // =========================================================

            projectRepository.save(new Project(
                    "AICE 플랫폼 보안 강화 및 인증 시스템 개선",
                    "kt ds",
                    """
                    사용자 포털과 관리자 시스템의 API 호출 경로 및 보안 취약점 분석, Spring Security 접근 권한 설정 개선
                    OAuth 2.0·JWT 기반 로그인·토큰 갱신 처리와 Redis 기반 세션 검증 로직 개선
                    로그인 상태 유지, 중복 로그인, 로그아웃에 따른 API 동작을 로컬에서 회귀 테스트
                    사용자·관리자 화면의 빌드 산출물과 컨테이너 시작 로그에 민감한 설정값이 남지 않도록 구성 개선
                    개인정보 마스킹이 시험 접수·결제 등 외부 연동에 미치는 영향 분석 및 관리자 비밀번호 초기화 절차 개선안 수립
                    """,
                    """
                    Java 17
                    Spring Security
                    OAuth 2.0
                    JWT
                    Redis
                    Spring Boot
                    PostgreSQL
                    Docker
                    Postman
                    Vue.js 3
                    """,
                    """
                    인증 방식을 변경할 때 로그인부터 세션 갱신과 종료까지 사용자 흐름을 따라 검증하는 방법을 익혔습니다.
                    개인정보 마스킹이 시험 접수와 결제에 미치는 영향을 추적하며 화면 표시용 데이터와 외부 연동용 데이터를 분리해야 하는 이유를 확인했습니다.
                    """
            ));

            // =========================================================
            // 4. 포스코DX - ECM
            // =========================================================

            projectRepository.save(new Project(
                    "포스코 ECM 문서 권한 관리 및 웹 개발",
                    "포스코DX",
                    """
                    포스코 고객사 ECM 문서 관리 시스템의 웹 및 API 개발·운영 담당
                    Spring 기반 ECM 웹 애플리케이션에서 문서 권한 관리 기능 개발 수행
                    Java 11 기반 시스템을 Java 17 환경으로 마이그레이션하여 런타임 업그레이드 진행
                    JDK 변경에 따른 비호환 API 수정 및 코드 호환성 개선 작업 수행
                    라이브러리 버전 정합성 검토 및 전체 코드 수정 후 기능·통합 테스트 진행
                    Linux 서버 환경에서 JAR 파일 생성 및 배포, Job 및 Batch 프로그램 실행·테스트
                    Shell 스크립트와 리눅스 커맨드를 활용해 배치 실행 상태 확인 및 로그 분석
                    Oracle DB 연동을 통한 데이터 처리 및 서비스 정상 동작 검증
                    Batch 실행 중 발생한 오류 원인 분석 및 수정
                    """,
                    """
                    Java 11
                    Java 17
                    Spring Framework
                    MySQL
                    Oracle
                    Ubuntu
                    GitHub
                    JSP
                    JavaScript
                    Shell Script
                    """,
                    """
                    ECM 문서 관리 시스템의 개발 및 운영 경험
                    Java 버전 마이그레이션에 따른 호환성 문제 해결 경험
                    Linux 환경에서 배치 프로그램 실행 및 로그 분석 경험
                    테스트 적용 및 배포 안정성 강화 경험
                    """
            ));

            // =========================================================
            // 5. 키즈노트
            // =========================================================

            projectRepository.save(new Project(
                    "키즈노트 서비스 및 고객사용 관리자 시스템 자동화 개발",
                    "키즈노트",
                    """
                    키즈노트 서비스 자동화 개발 및 고객사 Admin 개발 및 유지보수
                    유아 교육기관과 학부모 간의 소통을 지원하는 Admin 플랫폼 백엔드 개발
                    알림장, 사진 및 영상 공유, 고객사 전용 관리자 시스템 개발
                    자동화 개발 및 API 자동화 구축
                    Katalon 기반 테스트 스크립트 개발
                    고객사 관리자 시스템 요구사항 반영, 유지보수, 배포 진행
                    """,
                    """
                    Java 11
                    Spring Framework
                    Spring Boot
                    MySQL
                    Ubuntu
                    GitHub
                    Jenkins
                    Katalon
                    Groovy
                    JSP
                    JavaScript
                    """,
                    """
                    API 자동화 테스트 환경 구축을 통한 서비스 품질 개선 경험
                    CI/CD 환경에서 자동화 테스트 적용 및 배포 안정성 강화 경험
                    """
            ));

            // =========================================================
            // 6. 더블다운인터액티브
            // =========================================================

            projectRepository.save(new Project(
                    "더블다운카지노 서비스 개발 및 관리자 시스템 개발",
                    "더블다운인터액티브",
                    """
                    글로벌 사용자 대상 카지노 게임 서비스 API 개발
                    게임 데이터 처리 향상을 위한 API 성능 최적화
                    A/B 테스트 기능 개발을 통해 게임 유저 유입 증가 및 이벤트 실험 진행
                    운영팀 및 고객 지원을 위한 관리자 시스템 유지보수 및 기능 개선
                    """,
                    """
                    Java 8
                    Spring Framework
                    Spring Boot
                    MySQL
                    Oracle
                    AWS EC2
                    Jenkins
                    JSP
                    JavaScript
                    MA
                    MSA
                    """,
                    """
                    대규모 트래픽을 처리하는 API 개발 및 성능 최적화 경험
                    A/B 테스트를 활용한 데이터 기반의 서비스 개선 경험
                    AWS EC2 기반의 서버 운영 및 배포 자동화 경험
                    관리자 시스템 유지보수를 통해 운영 효율성을 높이는 경험
                    """
            ));

            // =========================================================
            // 7. 차이의발견
            // =========================================================

            projectRepository.save(new Project(
                    "엔터독 서비스 개발 및 유지보수",
                    "차이의발견",
                    """
                    하이브리드 웹앱 서비스 개발 및 유지보수
                    Spring 기반 API 개발
                    사용자 데이터 관리 및 서비스 기능 개선
                    관리자 시스템 개발
                    요구사항 개발 진행 및 유지보수, 배포 진행
                    로그인, 게시판 등 서비스 기능 개발
                    """,
                    """
                    Java 8
                    Spring Framework
                    MySQL
                    Cafe24
                    GitHub
                    Spring MVC
                    JSP
                    JavaScript
                    MyBatis
                    """,
                    """
                    1인 개발자로 설계, 개발, QA, 배포 및 유지보수까지 전 과정을 수행한 경험
                    """
            ));

            // =========================================================
            // 8. 한국정보인증 - 관리자 시스템
            // =========================================================

            projectRepository.save(new Project(
                    "관리자 시스템 개발 및 유지보수",
                    "한국정보인증",
                    """
                    서비스 운영을 위한 Admin API 개발 및 기능 개선
                    CentOS 기반 서버 환경에서의 운영 및 배포 진행
                    """,
                    """
                    Java 7
                    Spring Framework
                    Spring Boot
                    MySQL
                    Oracle
                    CentOS
                    JBoss
                    Jenkins
                    JSP
                    JavaScript
                    MA
                    """,
                    """
                    Spring 기반의 API 개발 및 유지보수 경험
                    """
            ));

            // =========================================================
            // 9. 한국정보인증 - 장애 알람 시스템
            // =========================================================

            projectRepository.save(new Project(
                    "장애 알람 시스템 구축",
                    "한국정보인증",
                    """
                    장애 상황, 긴급 상황 및 특정 서비스의 에러 메시지를 자동 감지하여 알림 전송
                    텔레그램 봇을 이용한 알람 시스템 구축
                    서비스 장애 및 오류 발생 시 지정된 채팅방으로 실시간 알림 전송
                    log4j 기반 로그 시스템과 연동하여 즉각적인 대응이 가능하도록 구현
                    메시지 표준화 및 발생 시각, 오류 코드, 서비스명, 조치 필요 여부 포함
                    비동기 처리, 재시도 로직, 중복 알람 방지 로직 설계 및 구현
                    """,
                    """
                    Java 7
                    Spring Boot
                    Spring Framework
                    log4j
                    Telegram Bot API
                    JBoss
                    JavaScript
                    CentOS
                    """,
                    """
                    log4j를 활용한 로그 수집 및 실시간 오류 감지 시스템 개발 경험
                    알람 시스템의 비동기 처리와 재시도 로직 설계 경험
                    중복 알람 방지 로직을 통한 운영 효율 개선 경험
                    """
            ));

            // =========================================================
            // 10. 개인 포트폴리오
            // =========================================================

            projectRepository.save(new Project(
                    "AWS · Docker · Jenkins 기반 포트폴리오 서버 배포",
                    "개인 포트폴리오",
                    """
                    Spring Boot + Thymeleaf 기반 서버 사이드 애플리케이션으로 재구성
                    DDD 스타일 구조를 적용하여 경력기술서와 프로젝트 경험을 도메인 중심으로 정리
                    AWS EC2 환경에 Docker 컨테이너 기반으로 배포
                    Jenkins를 활용한 CI/CD 자동 배포 환경 구성
                    """,
                    """
                    Java 17
                    Spring Boot
                    Spring MVC
                    Thymeleaf
                    AWS EC2
                    Docker
                    Jenkins
                    GitHub
                    """,
                    """
                    AWS, Docker, Jenkins 기반 배포 자동화 경험
                    백엔드 개발자 포트폴리오를 서비스 설계와 운영 관점으로 확장한 경험
                    """
            ));
        }
    }
}
