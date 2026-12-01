package br.edu.ufersa.oportuniza.projectproposal;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
class ProjectProposalInvite {

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "user_name", nullable = false)
    private String userName;

    @Column(name = "user_role", nullable = false)
    private String userRole;

    @Column(name = "status", nullable = false)
    private String status;

    protected ProjectProposalInvite() {
    }

    ProjectProposalInvite(Long userId, String userName, String userRole, String status) {
        this.userId = userId;
        this.userName = userName;
        this.userRole = userRole;
        this.status = status;
    }

    public Long getUserId() {
        return userId;
    }

    public String getUserName() {
        return userName;
    }

    public String getUserRole() {
        return userRole;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
