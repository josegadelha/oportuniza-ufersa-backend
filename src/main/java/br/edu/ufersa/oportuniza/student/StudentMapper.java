package br.edu.ufersa.oportuniza.student;

import br.edu.ufersa.oportuniza.student.dto.StudentCreate;
import br.edu.ufersa.oportuniza.student.dto.StudentPatch;
import br.edu.ufersa.oportuniza.student.dto.StudentResponse;
import br.edu.ufersa.oportuniza.student.dto.StudentUpdate;
import br.edu.ufersa.oportuniza.user.Email;
import br.edu.ufersa.oportuniza.user.Password;
import br.edu.ufersa.oportuniza.user.Registration;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface StudentMapper {

    default Student toEntity(
            StudentCreate dto,
            String encodedPassword
    ) {
        if (dto == null) {
            return null;
        }

        return new Student.Builder(
                dto.username(),
                new Registration(dto.registration()),
                dto.name(),
                new Email(dto.email()),
                new Password(encodedPassword),
                dto.course(),
                dto.currentPeriod(),
                dto.ira()
        )
                .withLattesUrl(dto.lattesUrl())
                .withGithubUrl(dto.githubUrl())
                .withLinkedinUrl(dto.linkedinUrl())
                .withDescription(dto.description())
                .withReceiveNotifications(dto.receiveNotifications())
                .build();
    }

    default StudentResponse toResponse(Student entity) {
        if (entity == null) {
            return null;
        }

        return new StudentResponse(
                entity.getId(),
                entity.getUsername(),
                entity.getRegistration().value(),
                entity.getName(),
                entity.getEmail().value(),
                entity.getLattesUrl(),
                entity.getGithubUrl(),
                entity.getLinkedinUrl(),
                entity.getDescription(),
                entity.getCourse(),
                entity.getCurrentPeriod(),
                entity.getIra(),
                entity.isReceiveNotifications()
        );
    }

    default List<StudentResponse> toResponseList(
            List<Student> entities
    ) {
        if (entities == null) {
            return null;
        }

        return entities.stream()
                .map(this::toResponse)
                .toList();
    }

    default void updateEntityFromDto(
            StudentUpdate dto,
            Student entity,
            String encodedPassword
    ) {
        entity.changeEmail(new Email(dto.email()));
        entity.changePassword(new Password(encodedPassword));
        entity.updateProfile(
                dto.lattesUrl(),
                dto.githubUrl(),
                dto.linkedinUrl(),
                dto.description()
        );
        entity.updateAcademicData(
                dto.course(),
                dto.currentPeriod(),
                dto.ira()
        );

        if (dto.receiveNotifications()) {
            entity.enableOpportunityNotifications();
        } else {
            entity.disableOpportunityNotifications();
        }
    }

    default void updateEntityFromDto(
            StudentPatch dto,
            Student entity,
            String encodedPassword
    ) {
        if (dto.email() != null) {
            entity.changeEmail(new Email(dto.email()));
        }

        if (encodedPassword != null) {
            entity.changePassword(new Password(encodedPassword));
        }

        if (dto.lattesUrl() != null
                || dto.githubUrl() != null
                || dto.linkedinUrl() != null
                || dto.description() != null) {
            entity.updateProfile(
                    dto.lattesUrl() != null
                            ? dto.lattesUrl()
                            : entity.getLattesUrl(),
                    dto.githubUrl() != null
                            ? dto.githubUrl()
                            : entity.getGithubUrl(),
                    dto.linkedinUrl() != null
                            ? dto.linkedinUrl()
                            : entity.getLinkedinUrl(),
                    dto.description() != null
                            ? dto.description()
                            : entity.getDescription()
            );
        }

        if (dto.course() != null
                || dto.currentPeriod() != null
                || dto.ira() != null) {
            entity.updateAcademicData(
                    dto.course() != null
                            ? dto.course()
                            : entity.getCourse(),
                    dto.currentPeriod() != null
                            ? dto.currentPeriod()
                            : entity.getCurrentPeriod(),
                    dto.ira() != null
                            ? dto.ira()
                            : entity.getIra()
            );
        }

        if (dto.receiveNotifications() != null) {
            if (dto.receiveNotifications()) {
                entity.enableOpportunityNotifications();
            } else {
                entity.disableOpportunityNotifications();
            }
        }
    }
}