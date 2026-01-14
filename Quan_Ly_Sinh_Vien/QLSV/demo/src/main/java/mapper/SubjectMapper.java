package mapper;

import dto.Subject.SubjectDTO;
import dto.Subject.SubjectDetailDTO;
import entities.University.Subject;
import repository.SubjectRepository;

import java.util.List;

public class SubjectMapper {
    private SubjectRepository subjectRepository ;

    public SubjectDTO convertToDTO(Subject subject){
        return new SubjectDTO(subject.getSubjectId(), subject.getSubjectName(), subject.getCredit(), subject.getDescription(),
                subject.getSubjectGoal(), subject.getDepartmentId(), subject.getPrerequisiteSubjectIds());
    }

    public SubjectDetailDTO convertToDetailDTO(Subject subject){
        List<Subject> prerequisiteSubjects = subjectRepository.findAllById(subject.getPrerequisiteSubjectIds());
        return new SubjectDetailDTO(subject.getSubjectId(), subject.getSubjectName(), subject.getCredit(), subject.getDescription(),
                subject.getSubjectGoal(), subject.getDepartmentId(), prerequisiteSubjects);
    }
}
