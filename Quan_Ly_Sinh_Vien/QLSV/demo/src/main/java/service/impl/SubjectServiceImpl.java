package service.impl;

import dto.Subject.*;
import entities.Enums.Status;
import entities.University.Course;
import entities.University.Department;
import entities.University.Semester;
import entities.University.Subject;
import mapper.SubjectMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import repository.CourseRepository;
import repository.DepartmentRepository;
import repository.SemesterRepository;
import repository.SubjectRepository;
import service.CourseService;
import service.SubjectService;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
public class SubjectServiceImpl implements SubjectService {
    private SubjectRepository subjectRepository ;
    private DepartmentRepository departmentRepository ;
    private SubjectMapper subjectMapper ;
    private SemesterRepository semesterRepository ;
    private CourseRepository courseRepository ;

    @Override
    public SubjectDTO getSubjectById(String subjectId) {
        Optional<Subject> subject = subjectRepository.findById(subjectId);
        if(subject.isEmpty()) throw new RuntimeException("Subject cannot be found");
        Subject selectedSubject = subject.get();
        return subjectMapper.convertToDTO(selectedSubject);
    }

    @Override
    public SubjectDTO createSubject(SubjectCreateDTO dto) {
        Subject newSubject = new Subject() ;

        Optional<Subject> subject = subjectRepository.findById(dto.getSubjectId());
        if(subject.isPresent()) throw new IllegalStateException("This ID is being assigned to another subject");
        newSubject.setSubjectId(dto.getSubjectId());

        newSubject.setSubjectName(dto.getSubjectName());

        Optional<Department> department = departmentRepository.findById(dto.getDepartmentId());
        if(department.isEmpty()) throw new RuntimeException("Department cannot be found");
        newSubject.setDepartmentId(dto.getDepartmentId());

        newSubject.setCredit(dto.getCredit());
        newSubject.setDescription(dto.getDescription());
        newSubject.setSubjectGoal(dto.getSubjectGoal());

        Set<String> prerequisiteSubjectIds = new HashSet<>() ;
        newSubject.setPrerequisiteSubjectIds(prerequisiteSubjectIds);

        Subject savedSubject = subjectRepository.save(newSubject);
        return subjectMapper.convertToDTO(savedSubject);
    }

    @Override
    @Transactional
    public SubjectDTO updateSubject(String subjectId, SubjectUpdateDTO dto) {
        Optional<Subject> subject = subjectRepository.findById(subjectId);
        if(subject.isEmpty()) throw new RuntimeException("Subject cannot be found");
        Subject updatedSubject = subject.get() ;

        if(dto.getSubjectName() != null){
            if(subjectRepository.existsByDepartmentIdAndSubjectNameIgnoreCase(updatedSubject.getDepartmentId(), dto.getSubjectName())){
                throw new IllegalStateException("New name is being used for another subject managed by this department");
            }
            updatedSubject.setSubjectName(dto.getSubjectName());
        }
        if(dto.getNewCredit() !=  null) updatedSubject.setCredit(dto.getNewCredit());
        if(dto.getNewDescription() != null) updatedSubject.setDescription(dto.getNewDescription());
        if(dto.getNewSubjectGoal() != null) updatedSubject.setSubjectGoal(dto.getNewSubjectGoal());

        Subject savedSubject = subjectRepository.save(updatedSubject);
        return subjectMapper.convertToDTO(savedSubject);
    }

    @Override
    @Transactional
    public SubjectDTO updateSubjectDepartment(String subjectId, String departmentId) {
        Optional<Subject> subject = subjectRepository.findById(subjectId);
        if(subject.isEmpty()) throw new RuntimeException("Subject cannot be found");

        Optional<Department> department = departmentRepository.findById(departmentId);
        if(department.isEmpty()) throw new RuntimeException("Department cannot be found");

        Subject updatedSubject = subject.get();
        Department selectedDepartment = department.get();

        if(updatedSubject.getDepartmentId().equals(departmentId)){
            throw new IllegalStateException("Selected department is the current one assigned");
        }

        Department formerDepartment = departmentRepository.findById(updatedSubject.getDepartmentId())
                .orElseThrow(() -> new RuntimeException("Department cannot be found"));
        if(subjectRepository.existsByDepartmentIdAndSubjectNameIgnoreCase(departmentId,updatedSubject.getSubjectName())){
            throw new IllegalStateException("Current subject's name overlaps with one being managed by this department");
        }

        updatedSubject.setDepartmentId(departmentId);
        Subject savedSubject = subjectRepository.save(updatedSubject);
        return subjectMapper.convertToDTO(savedSubject);
    }

    @Override
    public SubjectDTO updatePrerequisites(String subjectId, Set<String> newPrerequisiteIds) {
        Optional<Subject> subject = subjectRepository.findById(subjectId);
        if(subject.isEmpty()) throw new RuntimeException("Subject cannot be found");
        Subject updatedSubject = subject.get();

        Set<String> actualPrerequisiteIds = new HashSet<>();
        for(String newPrerequisiteSubjectId:newPrerequisiteIds){
            Optional<Subject> subject1 = subjectRepository.findById(newPrerequisiteSubjectId);
            if(subject1.isEmpty()) continue;
            Subject checkedSubject = subject1.get();
            if(checkedSubject.getPrerequisiteSubjectIds().contains(subjectId)) throw new IllegalStateException("Current subject is already a prerequisite of subject "+ checkedSubject.getSubjectName());
            actualPrerequisiteIds.add(newPrerequisiteSubjectId);
        }

        updatedSubject.setPrerequisiteSubjectIds(actualPrerequisiteIds);
        Subject savedSubject = subjectRepository.save(updatedSubject);
        return subjectMapper.convertToDTO(savedSubject);
    }

    @Override
    @Transactional
    public void deleteSubject(String subjectId) {
        Optional<Subject> subject = subjectRepository.findById(subjectId);
        if(subject.isEmpty()) throw new RuntimeException("Subject cannot be found");
        Subject deletedSubject = subject.get() ;

        List<Course> coursesOfSubject = courseRepository.findBySubjectId(subjectId);
        if(coursesOfSubject.isEmpty()){
            throw new IllegalStateException("Cannot delete subject because there are courses assigned to it");
        }
        if(subjectRepository.isPrerequisiteForOtherSubjects(subjectId)){
            throw new IllegalStateException("Cannot delete subject because it is prerequisite subject for another subject");
        }
        subjectRepository.deleteById(subjectId);
    }

    @Override
    public List<SubjectDTO> searchSubjects(SubjectSearchCriteriaDTO criteria) {
        List<Subject> correspondingSubjects = subjectRepository.findBySearchCriteria(criteria.getKeyword(),
                criteria.getDepartmentId(), criteria.getMinCredit(), criteria.getMaxCredit());
        return correspondingSubjects.stream().map(subjectMapper::convertToDTO).toList();
    }

    @Override
    public SubjectDetailDTO getSubjectDetails(String subjectId) {
        Optional<Subject> subject = subjectRepository.findById(subjectId);
        if(subject.isEmpty()) throw new RuntimeException("Subject cannot be found");
        Subject selectedSubject = subject.get() ;
        return subjectMapper.convertToDetailDTO(selectedSubject);
    }
}
