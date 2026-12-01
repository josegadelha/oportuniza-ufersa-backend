package br.edu.ufersa.oportuniza.professor;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "tb_professor_profile_extras")
public class ProfessorProfileExtras {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "professor_id", nullable = false, unique = true)
    private Long professorId;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "tb_professor_research_areas", joinColumns = @JoinColumn(name = "professor_id", referencedColumnName = "professor_id"))
    @Column(name = "research_area")
    private Set<String> researchAreas = new HashSet<>();

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "tb_professor_research_lines", joinColumns = @JoinColumn(name = "professor_id", referencedColumnName = "professor_id"))
    @Column(name = "research_line")
    private Set<String> researchLines = new HashSet<>();

    protected ProfessorProfileExtras() {
    }

    public ProfessorProfileExtras(Long professorId) {
        this.professorId = professorId;
    }

    public Long getId() {
        return id;
    }

    public Long getProfessorId() {
        return professorId;
    }

    public Set<String> getResearchAreas() {
        return researchAreas;
    }

    public void setResearchAreas(Set<String> researchAreas) {
        this.researchAreas = researchAreas != null ? researchAreas : new HashSet<>();
    }

    public Set<String> getResearchLines() {
        return researchLines;
    }

    public void setResearchLines(Set<String> researchLines) {
        this.researchLines = researchLines != null ? researchLines : new HashSet<>();
    }
}
