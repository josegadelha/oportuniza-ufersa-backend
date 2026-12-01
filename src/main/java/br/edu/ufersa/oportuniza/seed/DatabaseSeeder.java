package br.edu.ufersa.oportuniza.seed;

import br.edu.ufersa.oportuniza.candidacy.CandidacyStatus;
import br.edu.ufersa.oportuniza.opportunity.OpportunityStatus;
import br.edu.ufersa.oportuniza.opportunity.OpportunityType;
import br.edu.ufersa.oportuniza.professor.Department;
import br.edu.ufersa.oportuniza.professor.Professor;
import br.edu.ufersa.oportuniza.professor.ProfessorProfileExtras;
import br.edu.ufersa.oportuniza.professor.ProfessorProfileExtrasRepository;
import br.edu.ufersa.oportuniza.project.Project;
import br.edu.ufersa.oportuniza.project.ProjectRepository;
import br.edu.ufersa.oportuniza.project.ProjectStatus;
import br.edu.ufersa.oportuniza.proposal.ProposalStatus;
import br.edu.ufersa.oportuniza.proposalinterest.InterestStatus;
import br.edu.ufersa.oportuniza.student.Course;
import br.edu.ufersa.oportuniza.student.Student;
import br.edu.ufersa.oportuniza.student.StudentProfileExtras;
import br.edu.ufersa.oportuniza.student.StudentProfileExtrasRepository;
import br.edu.ufersa.oportuniza.user.Email;
import br.edu.ufersa.oportuniza.user.Password;
import br.edu.ufersa.oportuniza.user.Registration;
import br.edu.ufersa.oportuniza.user.User;
import br.edu.ufersa.oportuniza.user.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Optional;
import java.util.logging.Logger;

@Component
@ConditionalOnProperty(name = "app.seed.users", havingValue = "true")
public class DatabaseSeeder implements CommandLineRunner {

    private static final Logger LOGGER = Logger.getLogger(DatabaseSeeder.class.getName());

    private final UserRepository users;
    private final StudentProfileExtrasRepository studentExtras;
    private final ProfessorProfileExtrasRepository professorExtras;
    private final ProjectRepository projects;
    private final PasswordEncoder passwordEncoder;
    private final JdbcTemplate jdbc;

    public DatabaseSeeder(
            UserRepository users,
            StudentProfileExtrasRepository studentExtras,
            ProfessorProfileExtrasRepository professorExtras,
            ProjectRepository projects,
            PasswordEncoder passwordEncoder,
            JdbcTemplate jdbc
    ) {
        this.users = users;
        this.studentExtras = studentExtras;
        this.professorExtras = professorExtras;
        this.projects = projects;
        this.passwordEncoder = passwordEncoder;
        this.jdbc = jdbc;
    }

    @Override
    @Transactional
    public void run(String... args) {
        LOGGER.info("Iniciando carga idempotente dos dados locais");

        seedUsers();
        seedProjects();
        seedOpportunities();
        seedProjectProposals();
        seedCandidacies();
        seedProposalInterests();
        seedDeliverablesAndSubmissions();
        seedNotifications();

        LOGGER.info("Dados locais carregados com sucesso");
    }

    private void seedUsers() {
        List.of(
                new StudentSeed(
                        "joao.silva",
                        "20240001",
                        "João Silva",
                        "joao.silva@alunos.ufersa.edu.br",
                        "JoaoSilva@2026!",
                        Course.CIENCIA_DA_COMPUTACAO,
                        6,
                        8.7,
                        "Estudante de Ciência da Computação focado em backend, computação em nuvem e dados.",
                        List.of("Java", "Spring Boot", "PostgreSQL", "Docker"),
                        List.of("Sistemas distribuídos", "Engenharia de software", "Computação em nuvem")
                ),
                new StudentSeed(
                        "maria.oliveira",
                        "20240002",
                        "Maria Oliveira",
                        "maria.oliveira@alunos.ufersa.edu.br",
                        "Maria@2026#123",
                        Course.ENGENHARIA_DE_SOFTWARE,
                        5,
                        9.1,
                        "Estudante de Engenharia de Software interessada em interfaces acessíveis e experiência do usuário.",
                        List.of("React", "TypeScript", "Figma", "Acessibilidade digital"),
                        List.of("Interação humano-computador", "Tecnologias assistivas", "Design inclusivo")
                ),
                new StudentSeed(
                        "pedro.santos",
                        "20240003",
                        "Pedro Santos",
                        "pedro.santos@alunos.ufersa.edu.br",
                        "Pedro$2026Safe",
                        Course.CIENCIA_DA_COMPUTACAO,
                        4,
                        8.3,
                        "Estudante de Ciência da Computação com interesse em inteligência artificial e educação.",
                        List.of("Python", "TensorFlow", "Análise de dados", "Git"),
                        List.of("Aprendizado de máquina", "Visão computacional", "Educação digital")
                ),
                new StudentSeed(
                        "ana.ferreira",
                        "20240004",
                        "Ana Ferreira",
                        "ana.ferreira@alunos.ufersa.edu.br",
                        "Ana@2026Tech",
                        Course.ENGENHARIA_DE_SOFTWARE,
                        6,
                        8.9,
                        "Desenvolvedora em formação interessada em arquitetura de sistemas e automação.",
                        List.of("Kotlin", "Kubernetes", "CI/CD", "Terraform"),
                        List.of("Arquitetura de software", "DevOps", "Sistemas resilientes")
                ),
                new StudentSeed(
                        "carlos.gomes",
                        "20240005",
                        "Carlos Gomes",
                        "carlos.gomes@alunos.ufersa.edu.br",
                        "Carlos#2026Dev",
                        Course.CIENCIA_DA_COMPUTACAO,
                        3,
                        8.5,
                        "Estudante de Ciência da Computação com foco em desenvolvimento mobile e robótica.",
                        List.of("Kotlin", "Jetpack Compose", "Arduino", "APIs REST"),
                        List.of("Computação móvel", "Robótica educacional", "Internet das coisas")
                )
        ).forEach(this::seedStudent);

        List.of(
                new ProfessorSeed(
                        "carlos.santos",
                        "20230001",
                        "Dr. Carlos Santos",
                        "carlos.santos@ufersa.edu.br",
                        "DrCarlos@2026!",
                        Department.COMPUTACAO,
                        "Docente do Departamento de Computação com pesquisa em engenharia de software e sistemas distribuídos.",
                        List.of("Engenharia de software", "Sistemas distribuídos", "Computação em nuvem"),
                        List.of("Arquiteturas escaláveis", "Qualidade de software", "Plataformas acadêmicas")
                ),
                new ProfessorSeed(
                        "ana.costa",
                        "20230002",
                        "Dra. Ana Costa",
                        "ana.costa@ufersa.edu.br",
                        "DrAna@2026#",
                        Department.COMPUTACAO,
                        "Docente pesquisadora em inteligência artificial, ciência de dados e computação aplicada ao semiárido.",
                        List.of("Inteligência artificial", "Ciência de dados", "Processamento de linguagem natural"),
                        List.of("Aprendizado de máquina aplicado ao semiárido", "Dados educacionais")
                ),
                new ProfessorSeed(
                        "marcos.silva",
                        "20230003",
                        "Dr. Marcos Silva",
                        "marcos.silva@ufersa.edu.br",
                        "DrMarcos$2026",
                        Department.COMPUTACAO,
                        "Docente com atuação em desenvolvimento web, dispositivos conectados e inovação tecnológica.",
                        List.of("Desenvolvimento web", "Internet das coisas", "Computação móvel"),
                        List.of("Aplicações para cidades inteligentes", "Prototipagem de sistemas embarcados")
                )
        ).forEach(this::seedProfessor);

        users.flush();
    }

    private void seedStudent(StudentSeed data) {
        Optional<User> existing = users.findByUsername(data.username());
        Student student;

        if (existing.isPresent()) {
            if (!(existing.get() instanceof Student current)) {
                throw new IllegalStateException("O usuário '" + data.username() + "' não é um estudante.");
            }
            student = current;
            ensurePassword(student, data.rawPassword());
            users.save(student);
        } else {
            student = users.save(new Student.Builder(
                    data.username(),
                    new Registration(data.registration()),
                    data.name(),
                    new Email(data.email()),
                    new Password(passwordEncoder.encode(data.rawPassword())),
                    data.course(),
                    data.currentPeriod(),
                    data.ira()
            )
                    .withDescription(data.description())
                    .withReceiveNotifications(true)
                    .build());
        }

        StudentProfileExtras extras = studentExtras.findByStudentId(student.getId())
                .orElseGet(() -> new StudentProfileExtras(student.getId()));
        extras.setSkills(new LinkedHashSet<>(data.skills()));
        extras.setInterests(new LinkedHashSet<>(data.interests()));
        studentExtras.save(extras);
    }

    private void seedProfessor(ProfessorSeed data) {
        Optional<User> existing = users.findByUsername(data.username());
        Professor professor;

        if (existing.isPresent()) {
            if (!(existing.get() instanceof Professor current)) {
                throw new IllegalStateException("O usuário '" + data.username() + "' não é um professor.");
            }
            professor = current;
            ensurePassword(professor, data.rawPassword());
            users.save(professor);
        } else {
            professor = users.save(new Professor.Builder(
                    data.username(),
                    new Registration(data.registration()),
                    data.name(),
                    new Email(data.email()),
                    new Password(passwordEncoder.encode(data.rawPassword())),
                    data.department()
            )
                    .withDescription(data.description())
                    .build());
        }

        ProfessorProfileExtras extras = professorExtras.findByProfessorId(professor.getId())
                .orElseGet(() -> new ProfessorProfileExtras(professor.getId()));
        extras.setResearchAreas(new LinkedHashSet<>(data.researchAreas()));
        extras.setResearchLines(new LinkedHashSet<>(data.researchLines()));
        professorExtras.save(extras);
    }

    private void ensurePassword(User user, String rawPassword) {
        String encodedPassword = user.getPassword().value();
        boolean matches;
        try {
            matches = passwordEncoder.matches(rawPassword, encodedPassword);
        } catch (IllegalArgumentException invalidHash) {
            matches = false;
        }

        if (!matches) {
            user.changePassword(new Password(passwordEncoder.encode(rawPassword)));
        }
    }

    private void seedProjects() {
        LocalDate today = LocalDate.now();
        List.of(
                new ProjectSeed(
                        "Tecnologias assistivas para acessibilidade no campus",
                        today.minusMonths(8),
                        null,
                        ProjectStatus.ACTIVE,
                        List.of("carlos.santos"),
                        List.of("maria.oliveira", "joao.silva")
                ),
                new ProjectSeed(
                        "Painel de dados ambientais do semiárido",
                        today.minusMonths(6),
                        null,
                        ProjectStatus.ACTIVE,
                        List.of("ana.costa"),
                        List.of("pedro.santos", "ana.ferreira")
                ),
                new ProjectSeed(
                        "Protótipos IoT para uso racional da água",
                        today.minusMonths(3),
                        null,
                        ProjectStatus.ACTIVE,
                        List.of("marcos.silva"),
                        List.of("carlos.gomes", "pedro.santos")
                ),
                new ProjectSeed(
                        "Projeto de Inteligência Artificial",
                        LocalDate.of(2026, 10, 1),
                        null,
                        ProjectStatus.ACTIVE,
                        List.of("ana.costa"),
                        List.of("joao.silva", "pedro.santos")
                ),
                new ProjectSeed(
                        "Sistema de Gestão Acadêmica",
                        LocalDate.of(2026, 11, 1),
                        LocalDate.of(2027, 5, 1),
                        ProjectStatus.ACTIVE,
                        List.of("carlos.santos"),
                        List.of("maria.oliveira", "ana.ferreira")
                ),
                new ProjectSeed(
                        "Plataforma de E-Learning",
                        LocalDate.of(2026, 9, 15),
                        LocalDate.of(2027, 3, 15),
                        ProjectStatus.ACTIVE,
                        List.of("marcos.silva"),
                        List.of("maria.oliveira", "carlos.gomes")
                ),
                new ProjectSeed(
                        "Análise de Dados de Educação",
                        LocalDate.of(2026, 12, 1),
                        null,
                        ProjectStatus.ACTIVE,
                        List.of("ana.costa"),
                        List.of("pedro.santos", "joao.silva")
                ),
                new ProjectSeed(
                        "API de Integração Institucional",
                        LocalDate.of(2026, 10, 15),
                        LocalDate.of(2027, 2, 15),
                        ProjectStatus.ACTIVE,
                        List.of("carlos.santos"),
                        List.of("joao.silva", "ana.ferreira")
                ),
                new ProjectSeed(
                        "Biblioteca digital de materiais acessíveis",
                        today.minusYears(1).minusMonths(2),
                        today.minusMonths(2),
                        ProjectStatus.COMPLETED,
                        List.of("carlos.santos"),
                        List.of("maria.oliveira")
                ),
                new ProjectSeed(
                        "Classificação de textos acadêmicos com aprendizado de máquina",
                        today.minusMonths(10),
                        today.minusMonths(1),
                        ProjectStatus.COMPLETED,
                        List.of("ana.costa"),
                        List.of("pedro.santos", "joao.silva")
                ),
                new ProjectSeed(
                        "Aplicativo experimental de mobilidade acadêmica",
                        today.minusMonths(7),
                        today.minusMonths(4),
                        ProjectStatus.CANCELLED,
                        List.of("marcos.silva"),
                        List.of("carlos.gomes", "ana.ferreira")
                )
        ).forEach(this::seedProject);

        projects.flush();
    }

    private void seedProject(ProjectSeed data) {
        List<Professor> advisors = data.professorUsernames().stream()
                .map(this::requireProfessor)
                .toList();
        List<Student> members = data.studentUsernames().stream()
                .map(this::requireStudent)
                .toList();

        Optional<Long> existingProjectId = findId(
                "SELECT id FROM projects WHERE LOWER(title) = LOWER(?) ORDER BY id LIMIT 1",
                data.title()
        );

        if (existingProjectId.isEmpty()) {
            projects.save(new Project.Builder(data.title(), data.startDate(), advisors)
                    .withMembers(members)
                    .withEndDate(data.endDate())
                    .withStatus(data.status())
                    .build());
            return;
        }

        Long projectId = existingProjectId.get();

        for (Professor advisor : advisors) {
            if (!exists(
                    "SELECT 1 FROM project_advisors WHERE project_id = ? AND professor_id = ?",
                    projectId,
                    advisor.getId()
            )) {
                jdbc.update(
                        "INSERT INTO project_advisors (project_id, professor_id) VALUES (?, ?)",
                        projectId,
                        advisor.getId()
                );
            }
        }

        for (Student member : members) {
            if (!exists(
                    "SELECT 1 FROM project_students WHERE project_id = ? AND student_id = ?",
                    projectId,
                    member.getId()
            )) {
                jdbc.update(
                        "INSERT INTO project_students (project_id, student_id) VALUES (?, ?)",
                        projectId,
                        member.getId()
                );
            }
        }
    }

    private void seedOpportunities() {
        LocalDateTime now = LocalDateTime.now();
        LocalDate today = LocalDate.now();

        List.of(
                new OpportunitySeed(
                        "carlos.santos",
                        "Desenvolvimento de API REST para gestão de projetos acadêmicos",
                        "Evolução de uma API em Java e Spring Boot para organizar projetos, participantes, entregas e processos seletivos da UFERSA.",
                        OpportunityType.RESEARCH,
                        2,
                        20,
                        700.0,
                        OpportunityStatus.OPEN,
                        now.minusDays(20),
                        today.plusDays(30),
                        List.of("Java e orientação a objetos", "Spring Boot e APIs REST", "PostgreSQL", "Controle de versão com Git")
                ),
                new OpportunitySeed(
                        "ana.costa",
                        "Monitoria de Algoritmos e Estruturas de Dados",
                        "Atendimento a estudantes das disciplinas introdutórias, preparação de exercícios e apoio às atividades práticas em laboratório.",
                        OpportunityType.MONITORING,
                        2,
                        12,
                        0.0,
                        OpportunityStatus.OPEN,
                        now.minusDays(15),
                        today.plusDays(21),
                        List.of("Aprovação em Algoritmos", "Programação em Python ou Java", "Boa comunicação", "Disponibilidade para plantões")
                ),
                new OpportunitySeed(
                        "marcos.silva",
                        "Tecnologia assistiva para acessibilidade no campus",
                        "Projeto de extensão para mapear barreiras de acessibilidade e desenvolver recursos digitais inclusivos com a comunidade acadêmica.",
                        OpportunityType.EXTENSION,
                        3,
                        10,
                        400.0,
                        OpportunityStatus.OPEN,
                        now.minusDays(12),
                        today.plusDays(24),
                        List.of("Interesse em acessibilidade", "React ou desenvolvimento mobile", "Trabalho colaborativo", "Atenção a requisitos de inclusão")
                ),
                new OpportunitySeed(
                        "carlos.santos",
                        "Curso de introdução à engenharia de software para escolas",
                        "Planejamento de oficinas e materiais didáticos para apresentar práticas de desenvolvimento de software a estudantes do ensino médio.",
                        OpportunityType.TEACHING,
                        2,
                        8,
                        0.0,
                        OpportunityStatus.DRAFT,
                        null,
                        today.plusDays(45),
                        List.of("Interesse em ensino", "Conhecimentos básicos de programação", "Comunicação com público escolar")
                ),
                new OpportunitySeed(
                        "ana.costa",
                        "Mutirão de análise de dados ambientais",
                        "Ação voluntária para organizar séries históricas e produzir visualizações sobre clima, água e uso do solo no semiárido.",
                        OpportunityType.VOLUNTEER,
                        4,
                        6,
                        0.0,
                        OpportunityStatus.CLOSED,
                        now.minusMonths(2),
                        today.minusDays(10),
                        List.of("Python ou planilhas", "Organização de dados", "Interesse em temas ambientais")
                ),
                new OpportunitySeed(
                        "marcos.silva",
                        "Prototipagem de dispositivos IoT para irrigação",
                        "Desenvolvimento e avaliação de protótipos com sensores para apoiar o uso eficiente da água em cultivos de pequeno porte.",
                        OpportunityType.OTHER,
                        1,
                        16,
                        0.0,
                        OpportunityStatus.FINISHED,
                        now.minusMonths(4),
                        today.minusMonths(3),
                        List.of("Arduino", "Eletrônica básica", "Programação embarcada", "Interesse em automação")
                )
        ).forEach(this::seedOpportunity);
    }

    private void seedOpportunity(OpportunitySeed data) {
        Long professorId = requireProfessor(data.professorUsername()).getId();
        Long opportunityId = findId(
                "SELECT id FROM opportunities WHERE professor_id = ? AND title = ?",
                professorId,
                data.title()
        ).orElseGet(() -> {
            jdbc.update(
                    """
                    INSERT INTO opportunities (
                        title, description, published_at, professor_id, type, positions,
                        workload_hours, remuneration, status, application_deadline
                    ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                    """,
                    data.title(),
                    data.description(),
                    data.publishedAt(),
                    professorId,
                    data.type().name(),
                    data.positions(),
                    data.workloadHours(),
                    data.remuneration(),
                    data.status().name(),
                    data.applicationDeadline()
            );
            return requireId(
                    "SELECT id FROM opportunities WHERE professor_id = ? AND title = ?",
                    professorId,
                    data.title()
            );
        });

        for (String requirement : data.requirements()) {
            if (!exists(
                    "SELECT 1 FROM opportunity_requirements WHERE opportunity_id = ? AND requirement = ?",
                    opportunityId,
                    requirement
            )) {
                jdbc.update(
                        "INSERT INTO opportunity_requirements (opportunity_id, requirement) VALUES (?, ?)",
                        opportunityId,
                        requirement
                );
            }
        }
    }

    private void seedProjectProposals() {
        LocalDateTime now = LocalDateTime.now();
        List.of(
                new ProjectProposalSeed(
                        "maria.oliveira",
                        "Mapa colaborativo de acessibilidade no campus",
                        "Desenvolvimento de um mapa para identificar rotas acessíveis, rampas e barreiras arquitetônicas na UFERSA com contribuição da comunidade.",
                        ProposalStatus.OPEN,
                        now.minusDays(18),
                        List.of("React Native", "UX Research", "Acessibilidade digital"),
                        false,
                        true,
                        List.of()
                ),
                new ProjectProposalSeed(
                        "pedro.santos",
                        "Sensores de baixo custo para monitoramento de irrigação",
                        "Investigação de sensores acessíveis capazes de acompanhar a umidade do solo e apoiar pequenos produtores da região.",
                        ProposalStatus.OPEN,
                        now.minusDays(16),
                        List.of("Python", "Arduino", "Agricultura de precisão"),
                        false,
                        true,
                        List.of()
                ),
                new ProjectProposalSeed(
                        "ana.ferreira",
                        "Plataforma de observabilidade para serviços acadêmicos",
                        "Criação de dashboards e alertas para observar disponibilidade, latência e consumo de serviços digitais usados no ambiente universitário.",
                        ProposalStatus.IN_PROGRESS,
                        now.minusDays(22),
                        List.of("Kubernetes", "Métricas", "Grafana"),
                        false,
                        false,
                        List.of()
                ),
                new ProjectProposalSeed(
                        "carlos.gomes",
                        "Oficinas de robótica educacional com kits acessíveis",
                        "Organização de oficinas práticas de robótica para escolas públicas utilizando componentes reutilizáveis e materiais de baixo custo.",
                        ProposalStatus.OPEN,
                        now.minusDays(10),
                        List.of("Arduino", "Python", "Educação inclusiva"),
                        false,
                        true,
                        List.of()
                ),
                new ProjectProposalSeed(
                        "joao.silva",
                        "Plataforma de apoio a projetos de pesquisa estudantis",
                        "Aplicação para organizar cronogramas, referências, participantes e entregas de projetos acadêmicos da UFERSA.",
                        ProposalStatus.IN_PROGRESS,
                        now.minusDays(14),
                        List.of("React", "Spring Boot", "PostgreSQL"),
                        false,
                        true,
                        List.of(new ProposalInviteSeed("ana.ferreira", "Ana Ferreira", "student", "accepted"))
                ),
                new ProjectProposalSeed(
                        "maria.oliveira",
                        "Visualização de dados abertos sobre saúde no semiárido",
                        "Painéis interativos com dados públicos para facilitar a análise de indicadores de saúde e apoiar pesquisas interdisciplinares.",
                        ProposalStatus.CLOSED,
                        now.minusMonths(2),
                        List.of("Python", "Visualização de dados", "Estatística"),
                        false,
                        false,
                        List.of()
                ),
                new ProjectProposalSeed(
                        "carlos.gomes",
                        "Protótipo reservado para laboratório de robótica",
                        "Planejamento inicial de um protótipo modular para experiências práticas de robótica educacional.",
                        ProposalStatus.OPEN,
                        now.minusDays(5),
                        List.of("Arduino", "Prototipagem"),
                        true,
                        false,
                        List.of(new ProposalInviteSeed("marcos.silva", "Dr. Marcos Silva", "professor", "pending"))
                ),
                new ProjectProposalSeed(
                        "joao.silva",
                        "Framework para validação de contratos de APIs REST",
                        "Biblioteca para documentar, validar e testar contratos HTTP em projetos acadêmicos construídos com múltiplas tecnologias.",
                        ProposalStatus.CLOSED,
                        now.minusMonths(3),
                        List.of("OpenAPI", "Testes de integração", "Java"),
                        false,
                        false,
                        List.of()
                )
        ).forEach(this::seedProjectProposal);
    }

    private void seedProjectProposal(ProjectProposalSeed data) {
        Long studentId = requireStudent(data.studentUsername()).getId();
        Long proposalId = findId(
                "SELECT id FROM project_proposals WHERE student_id = ? AND title = ?",
                studentId,
                data.title()
        ).orElseGet(() -> {
            jdbc.update(
                    """
                    INSERT INTO project_proposals (
                        title, description, published_at, student_id, status, is_private, seeking_advisor
                    ) VALUES (?, ?, ?, ?, ?, ?, ?)
                    """,
                    data.title(),
                    data.description(),
                    data.publishedAt(),
                    studentId,
                    data.status().name(),
                    data.isPrivate(),
                    data.seekingAdvisor()
            );
            return requireId(
                    "SELECT id FROM project_proposals WHERE student_id = ? AND title = ?",
                    studentId,
                    data.title()
            );
        });

        for (String skill : data.desiredSkills()) {
            if (!exists(
                    "SELECT 1 FROM project_proposal_desired_skills " +
                            "WHERE project_proposal_id = ? AND desired_skill = ?",
                    proposalId,
                    skill
            )) {
                jdbc.update(
                        "INSERT INTO project_proposal_desired_skills " +
                                "(project_proposal_id, desired_skill) VALUES (?, ?)",
                        proposalId,
                        skill
                );
            }
        }

        for (ProposalInviteSeed invite : data.invites()) {
            Long inviteUserId = requireUser(invite.username()).getId();
            if (!exists(
                    "SELECT 1 FROM project_proposal_invites " +
                            "WHERE project_proposal_id = ? AND user_id = ?",
                    proposalId,
                    inviteUserId
            )) {
                jdbc.update(
                        "INSERT INTO project_proposal_invites " +
                                "(project_proposal_id, user_id, user_name, user_role, status) " +
                                "VALUES (?, ?, ?, ?, ?)",
                        proposalId,
                        inviteUserId,
                        invite.name(),
                        invite.role(),
                        invite.status()
                );
            }
        }
    }

    private void seedCandidacies() {
        LocalDateTime now = LocalDateTime.now();
        List.of(
                new CandidacySeed(
                        "joao.silva",
                        "Desenvolvimento de API REST para gestão de projetos acadêmicos",
                        CandidacyStatus.IN_SELECTION,
                        now.minusDays(14)
                ),
                new CandidacySeed(
                        "maria.oliveira",
                        "Tecnologia assistiva para acessibilidade no campus",
                        CandidacyStatus.HISTORY_REVIEW,
                        now.minusDays(13)
                ),
                new CandidacySeed(
                        "carlos.gomes",
                        "Prototipagem de dispositivos IoT para irrigação",
                        CandidacyStatus.INTERVIEW,
                        now.minusDays(12)
                ),
                new CandidacySeed(
                        "pedro.santos",
                        "Monitoria de Algoritmos e Estruturas de Dados",
                        CandidacyStatus.FINAL_REVIEW,
                        now.minusDays(11)
                ),
                new CandidacySeed(
                        "ana.ferreira",
                        "Desenvolvimento de API REST para gestão de projetos acadêmicos",
                        CandidacyStatus.APPROVED,
                        now.minusDays(10)
                ),
                new CandidacySeed(
                        "maria.oliveira",
                        "Monitoria de Algoritmos e Estruturas de Dados",
                        CandidacyStatus.REJECTED,
                        now.minusDays(9)
                ),
                new CandidacySeed(
                        "carlos.gomes",
                        "Tecnologia assistiva para acessibilidade no campus",
                        CandidacyStatus.WITHDRAWN,
                        now.minusDays(8)
                )
        ).forEach(this::seedCandidacy);
    }

    private void seedCandidacy(CandidacySeed data) {
        Long studentId = requireStudent(data.studentUsername()).getId();
        Long opportunityId = requireId(
                "SELECT id FROM opportunities WHERE title = ? ORDER BY id LIMIT 1",
                data.opportunityTitle()
        );

        if (!exists(
                "SELECT 1 FROM candidacies WHERE student_id = ? AND opportunity_id = ?",
                studentId,
                opportunityId
        )) {
            jdbc.update(
                    "INSERT INTO candidacies (student_id, opportunity_id, applied_at, status) " +
                            "VALUES (?, ?, ?, ?)",
                    studentId,
                    opportunityId,
                    data.appliedAt(),
                    data.status().name()
            );
        }
    }

    private void seedProposalInterests() {
        LocalDateTime now = LocalDateTime.now();
        List.of(
                new ProposalInterestSeed(
                        "Mapa colaborativo de acessibilidade no campus",
                        "carlos.santos",
                        InterestStatus.PENDING,
                        now.minusDays(8)
                ),
                new ProposalInterestSeed(
                        "Sensores de baixo custo para monitoramento de irrigação",
                        "marcos.silva",
                        InterestStatus.ACCEPTED,
                        now.minusDays(7)
                ),
                new ProposalInterestSeed(
                        "Oficinas de robótica educacional com kits acessíveis",
                        "ana.costa",
                        InterestStatus.REJECTED,
                        now.minusDays(6)
                ),
                new ProposalInterestSeed(
                        "Plataforma de apoio a projetos de pesquisa estudantis",
                        "pedro.santos",
                        InterestStatus.PENDING,
                        now.minusDays(5)
                )
        ).forEach(this::seedProposalInterest);
    }

    private void seedProposalInterest(ProposalInterestSeed data) {
        Long proposalId = requireId(
                "SELECT id FROM project_proposals WHERE title = ? ORDER BY id LIMIT 1",
                data.proposalTitle()
        );
        Long userId = requireUser(data.username()).getId();

        if (!exists(
                "SELECT 1 FROM proposal_interests WHERE project_proposal_id = ? AND user_id = ?",
                proposalId,
                userId
        )) {
            jdbc.update(
                    "INSERT INTO proposal_interests " +
                            "(project_proposal_id, user_id, status, created_at) VALUES (?, ?, ?, ?)",
                    proposalId,
                    userId,
                    data.status().name(),
                    data.createdAt()
            );
        }
    }

    private void seedDeliverablesAndSubmissions() {
        LocalDate today = LocalDate.now();
        List<DeliverableSeed> deliverables = List.of(
                new DeliverableSeed(
                        "Tecnologias assistivas para acessibilidade no campus",
                        "Plano de trabalho e requisitos de acessibilidade",
                        today.plusDays(15)
                ),
                new DeliverableSeed(
                        "Tecnologias assistivas para acessibilidade no campus",
                        "Protótipo de mapa colaborativo",
                        today.plusDays(45)
                ),
                new DeliverableSeed(
                        "Painel de dados ambientais do semiárido",
                        "Inventário das fontes de dados",
                        today.plusDays(20)
                ),
                new DeliverableSeed(
                        "Painel de dados ambientais do semiárido",
                        "Painel interativo e relatório de validação",
                        today.plusDays(60)
                ),
                new DeliverableSeed(
                        "Protótipos IoT para uso racional da água",
                        "Montagem e calibração dos sensores",
                        today.plusDays(25)
                ),
                new DeliverableSeed(
                        "Protótipos IoT para uso racional da água",
                        "Relatório de testes de campo",
                        today.plusDays(55)
                )
        );
        deliverables.forEach(this::seedDeliverable);

        List.of(
                new SubmissionSeed(
                        "Tecnologias assistivas para acessibilidade no campus",
                        "Plano de trabalho e requisitos de acessibilidade",
                        "maria.oliveira",
                        "Plano_Acessibilidade_Maria.pdf",
                        "APPROVED",
                        "Plano aprovado para execução.",
                        LocalDateTime.now().minusDays(10)
                ),
                new SubmissionSeed(
                        "Tecnologias assistivas para acessibilidade no campus",
                        "Protótipo de mapa colaborativo",
                        "joao.silva",
                        "Prototipo_Mapa_Joao.pdf",
                        "PENDING",
                        null,
                        LocalDateTime.now().minusDays(2)
                ),
                new SubmissionSeed(
                        "Painel de dados ambientais do semiárido",
                        "Inventário das fontes de dados",
                        "pedro.santos",
                        "Inventario_Dados_Pedro.pdf",
                        "REJECTED",
                        "Inclua as fontes oficiais e descreva a metodologia de coleta.",
                        LocalDateTime.now().minusDays(5)
                ),
                new SubmissionSeed(
                        "Painel de dados ambientais do semiárido",
                        "Painel interativo e relatório de validação",
                        "ana.ferreira",
                        null,
                        "WAITING",
                        null,
                        null
                ),
                new SubmissionSeed(
                        "Protótipos IoT para uso racional da água",
                        "Montagem e calibração dos sensores",
                        "carlos.gomes",
                        "Calibracao_Sensores_Carlos.pdf",
                        "PENDING",
                        null,
                        LocalDateTime.now().minusDays(1)
                )
        ).forEach(this::seedSubmission);
    }

    private void seedDeliverable(DeliverableSeed data) {
        Long projectId = requireId(
                "SELECT id FROM projects WHERE title = ? ORDER BY id LIMIT 1",
                data.projectTitle()
        );

        if (!exists(
                "SELECT 1 FROM deliverables WHERE project_id = ? AND title = ?",
                projectId,
                data.title()
        )) {
            jdbc.update(
                    "INSERT INTO deliverables (project_id, title, deadline) VALUES (?, ?, ?)",
                    projectId,
                    data.title(),
                    data.deadline()
            );
        }
    }

    private void seedSubmission(SubmissionSeed data) {
        Long projectId = requireId(
                "SELECT id FROM projects WHERE title = ? ORDER BY id LIMIT 1",
                data.projectTitle()
        );
        Long deliverableId = requireId(
                "SELECT id FROM deliverables WHERE project_id = ? AND title = ?",
                projectId,
                data.deliverableTitle()
        );
        Long studentId = requireStudent(data.studentUsername()).getId();

        if (exists(
                "SELECT 1 FROM submissions WHERE deliverable_id = ? AND student_id = ?",
                deliverableId,
                studentId
        )) {
            return;
        }

        jdbc.update(
                "INSERT INTO submissions " +
                        "(deliverable_id, student_id, file_path, submitted_at, status, feedback) " +
                        "VALUES (?, ?, ?, ?, ?, ?)",
                deliverableId,
                studentId,
                data.filePath(),
                data.submittedAt(),
                data.status(),
                data.feedback()
        );

        if (data.filePath() != null && data.submittedAt() != null) {
            Long submissionId = requireId(
                    "SELECT id FROM submissions WHERE deliverable_id = ? AND student_id = ?",
                    deliverableId,
                    studentId
            );
            jdbc.update(
                    "INSERT INTO submission_versions " +
                            "(submission_id, version_number, file_path, submitted_at) " +
                            "VALUES (?, 1, ?, ?)",
                    submissionId,
                    data.filePath(),
                    data.submittedAt()
            );
        }
    }

    private void seedNotifications() {
        LocalDate today = LocalDate.now();
        List.of(
                new NotificationSeed(
                        "maria.oliveira",
                        "Candidatura em análise",
                        "Sua candidatura para Tecnologia assistiva para acessibilidade no campus está em análise.",
                        "SELECTION_PROCESS_UPDATE",
                        false,
                        today.minusDays(3)
                ),
                new NotificationSeed(
                        "joao.silva",
                        "Nova oportunidade compatível",
                        "A oportunidade de desenvolvimento de API REST possui requisitos compatíveis com o seu perfil.",
                        "NEW_OPPORTUNITY",
                        false,
                        today.minusDays(2)
                ),
                new NotificationSeed(
                        "carlos.santos",
                        "Interesse em proposta estudantil",
                        "Maria Oliveira publicou uma proposta sobre acessibilidade e busca orientação docente.",
                        "PITCH_INTEREST",
                        false,
                        today.minusDays(1)
                )
        ).forEach(this::seedNotification);
    }

    private void seedNotification(NotificationSeed data) {
        Long recipientId = requireUser(data.recipientUsername()).getId();

        if (!exists(
                "SELECT 1 FROM notifications WHERE recipient_id = ? AND title = ? AND message = ?",
                recipientId,
                data.title(),
                data.message()
        )) {
            jdbc.update(
                    "INSERT INTO notifications " +
                            "(recipient_id, title, message, type, is_read, sent_at) " +
                            "VALUES (?, ?, ?, ?, ?, ?)",
                    recipientId,
                    data.title(),
                    data.message(),
                    data.type(),
                    data.isRead(),
                    data.sentAt()
            );
        }
    }

    private Student requireStudent(String username) {
        User user = requireUser(username);
        if (!(user instanceof Student student)) {
            throw new IllegalStateException("O usuário '" + username + "' não é um estudante.");
        }
        return student;
    }

    private Professor requireProfessor(String username) {
        User user = requireUser(username);
        if (!(user instanceof Professor professor)) {
            throw new IllegalStateException("O usuário '" + username + "' não é um professor.");
        }
        return professor;
    }

    private User requireUser(String username) {
        return users.findByUsername(username)
                .orElseThrow(() -> new IllegalStateException(
                        "Usuário necessário para o seed não encontrado: " + username
                ));
    }

    private boolean exists(String sql, Object... arguments) {
        return !jdbc.query(sql, (resultSet, rowNumber) -> 1, arguments).isEmpty();
    }

    private Optional<Long> findId(String sql, Object... arguments) {
        return jdbc.query(sql, (resultSet, rowNumber) -> resultSet.getLong("id"), arguments)
                .stream()
                .findFirst();
    }

    private Long requireId(String sql, Object... arguments) {
        return findId(sql, arguments)
                .orElseThrow(() -> new IllegalStateException(
                        "Registro necessário para o seed não encontrado."
                ));
    }

    private record StudentSeed(
            String username,
            String registration,
            String name,
            String email,
            String rawPassword,
            Course course,
            Integer currentPeriod,
            Double ira,
            String description,
            List<String> skills,
            List<String> interests
    ) {
    }

    private record ProfessorSeed(
            String username,
            String registration,
            String name,
            String email,
            String rawPassword,
            Department department,
            String description,
            List<String> researchAreas,
            List<String> researchLines
    ) {
    }

    private record ProjectSeed(
            String title,
            LocalDate startDate,
            LocalDate endDate,
            ProjectStatus status,
            List<String> professorUsernames,
            List<String> studentUsernames
    ) {
    }

    private record OpportunitySeed(
            String professorUsername,
            String title,
            String description,
            OpportunityType type,
            Integer positions,
            Integer workloadHours,
            Double remuneration,
            OpportunityStatus status,
            LocalDateTime publishedAt,
            LocalDate applicationDeadline,
            List<String> requirements
    ) {
    }

    private record ProjectProposalSeed(
            String studentUsername,
            String title,
            String description,
            ProposalStatus status,
            LocalDateTime publishedAt,
            List<String> desiredSkills,
            boolean isPrivate,
            boolean seekingAdvisor,
            List<ProposalInviteSeed> invites
    ) {
    }

    private record ProposalInviteSeed(
            String username,
            String name,
            String role,
            String status
    ) {
    }

    private record CandidacySeed(
            String studentUsername,
            String opportunityTitle,
            CandidacyStatus status,
            LocalDateTime appliedAt
    ) {
    }

    private record ProposalInterestSeed(
            String proposalTitle,
            String username,
            InterestStatus status,
            LocalDateTime createdAt
    ) {
    }

    private record DeliverableSeed(
            String projectTitle,
            String title,
            LocalDate deadline
    ) {
    }

    private record SubmissionSeed(
            String projectTitle,
            String deliverableTitle,
            String studentUsername,
            String filePath,
            String status,
            String feedback,
            LocalDateTime submittedAt
    ) {
    }

    private record NotificationSeed(
            String recipientUsername,
            String title,
            String message,
            String type,
            boolean isRead,
            LocalDate sentAt
    ) {
    }
}
