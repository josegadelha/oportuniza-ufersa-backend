package br.edu.ufersa.oportuniza.projectproposal;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import br.edu.ufersa.oportuniza.projectproposal.dto.ProjectProposalCreate;
import br.edu.ufersa.oportuniza.projectproposal.dto.ProjectProposalInviteDTO;
import br.edu.ufersa.oportuniza.projectproposal.dto.ProjectProposalResponse;
import br.edu.ufersa.oportuniza.projectproposal.dto.ProjectProposalUpdate;
import br.edu.ufersa.oportuniza.proposal.ProposalStatus;
import br.edu.ufersa.oportuniza.student.Student;

@Component
class ProjectProposalMapper {

    public ProjectProposal toEntity(Student student, ProjectProposalCreate dto) {
        if (dto == null) {
            return null;
        }

        return new ProjectProposal.Builder(student, dto.title(), dto.description())
                .withStatus(dto.status() != null ? dto.status() : ProposalStatus.OPEN)
                .withPublishedAt(dto.publishedAt() != null ? dto.publishedAt() : LocalDateTime.now())
                .withDesiredSkills(dto.desiredSkills())
                .withIsPrivate(dto.isPrivate() != null ? dto.isPrivate() : false)
                .withSeekingAdvisor(dto.seekingAdvisor() != null ? dto.seekingAdvisor() : false)
                .withInvites(convertInviteDTOsToEntities(dto.invites()))
                .build();
    }

    public ProjectProposalResponse toResponse(ProjectProposal projectProposal) {
        if (projectProposal == null) {
            return null;
        }

        return new ProjectProposalResponse(
                projectProposal.getId(),
                projectProposal.getStudent().getId(),
                projectProposal.getTitle(),
                projectProposal.getDescription(),
                projectProposal.getStatus(),
                projectProposal.getPublishedAt(),
                projectProposal.getDesiredSkills(),
                projectProposal.isPrivate(),
                projectProposal.isSeekingAdvisor(),
                convertInvitesToDTOs(projectProposal.getInvites())
        );
    }

    public List<ProjectProposalResponse> toResponseList(List<ProjectProposal> projectProposals) {
        if (projectProposals == null) {
            return null;
        }

        return projectProposals.stream().map(this::toResponse).toList();
    }

    public ProjectProposal fromUpdate(ProjectProposal current, ProjectProposalUpdate dto, Student student) {
        return new ProjectProposal.Builder(student, dto.title(), dto.description())
                .withId(current.getId())
                .withStatus(dto.status())
                .withPublishedAt(dto.publishedAt() != null ? dto.publishedAt() : current.getPublishedAt())
                .withDesiredSkills(dto.desiredSkills())
                .withIsPrivate(dto.isPrivate() != null ? dto.isPrivate() : current.isPrivate())
                .withSeekingAdvisor(dto.seekingAdvisor() != null ? dto.seekingAdvisor() : current.isSeekingAdvisor())
                .withInvites(convertInviteDTOsToEntities(dto.invites() != null ? dto.invites() : convertInvitesToDTOs(current.getInvites())))
                .build();
    }

    private List<ProjectProposalInvite> convertInviteDTOsToEntities(List<ProjectProposalInviteDTO> dtos) {
        if (dtos == null) {
            return null;
        }

        return dtos.stream()
                .map(dto -> new ProjectProposalInvite(
                        Long.parseLong(dto.userId()),
                        dto.name(),
                        dto.role(),
                        dto.status()
                ))
                .collect(Collectors.toList());
    }

    private List<ProjectProposalInviteDTO> convertInvitesToDTOs(List<ProjectProposalInvite> invites) {
        if (invites == null) {
            return null;
        }

        return invites.stream()
                .map(invite -> new ProjectProposalInviteDTO(
                        invite.getUserId().toString(),
                        invite.getUserName(),
                        invite.getUserRole(),
                        invite.getStatus()
                ))
                .collect(Collectors.toList());
    }
}
