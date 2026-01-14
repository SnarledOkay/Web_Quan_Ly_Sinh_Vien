package service;

import dto.Subject.*;

import java.util.List;
import java.util.Set;

public interface SubjectService {

    SubjectDTO createSubject(SubjectCreateDTO dto);
    SubjectDTO updateSubject(String subjectId, SubjectUpdateDTO dto);
    SubjectDTO updateSubjectDepartment(String subjectId, String departmentId);

    void deleteSubject(String subjectId);

    SubjectDTO updatePrerequisites(String subjectId, Set<String> newPrerequisiteIds);
    List<SubjectDTO> searchSubjects(SubjectSearchCriteriaDTO criteria);
    SubjectDTO getSubjectById(String subjectId);
    /**
     * Returns the syllabus (Description + Goal) for frontend display.
     * (Simple lookup, but separate DTO might be useful later).
     */
    SubjectDetailDTO getSubjectDetails(String subjectId);
}
