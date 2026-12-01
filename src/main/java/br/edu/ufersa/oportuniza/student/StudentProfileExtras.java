package br.edu.ufersa.oportuniza.student;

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
@Table(name = "tb_student_profile_extras")
public class StudentProfileExtras {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "student_id", nullable = false, unique = true)
    private Long studentId;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "tb_student_skills", joinColumns = @JoinColumn(name = "student_id", referencedColumnName = "student_id"))
    @Column(name = "skill")
    private Set<String> skills = new HashSet<>();

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "tb_student_interests", joinColumns = @JoinColumn(name = "student_id", referencedColumnName = "student_id"))
    @Column(name = "interest")
    private Set<String> interests = new HashSet<>();

    protected StudentProfileExtras() {
    }

    public StudentProfileExtras(Long studentId) {
        this.studentId = studentId;
    }

    public Long getId() {
        return id;
    }

    public Long getStudentId() {
        return studentId;
    }

    public Set<String> getSkills() {
        return skills;
    }

    public void setSkills(Set<String> skills) {
        this.skills = skills != null ? skills : new HashSet<>();
    }

    public Set<String> getInterests() {
        return interests;
    }

    public void setInterests(Set<String> interests) {
        this.interests = interests != null ? interests : new HashSet<>();
    }
}
