package service.impl;

import dto.Course.CourseDTO;
import dto.Major.GraduationStatusDTO;
import dto.Major.MajorDTO;
import dto.Major.MajorStatsDTO;
import entities.Enums.Status;
import entities.People.Student;
import entities.University.Major;
import entities.University.StudentClass;
import mapper.CourseMapper;
import mapper.MajorMapper;
import org.springframework.stereotype.Service;
import repository.*;
import service.MajorService;

import java.util.List;

@Service
public class MajorServiceImpl implements MajorService {
    private MajorRepository majorRepository;
    private MajorMapper majorMapper ;
    private CourseRepository courseRepository ;
    private CourseMapper courseMapper ;
    private StudentClassRepository studentClassRepository ;
    private StudentRepository studentRepository ;
    private EnrollmentRepository enrollmentRepository ;
    private StudentClassServiceImpl studentClassService ;

    @Override
    public MajorDTO createMajor(MajorDTO majorDTO) {
        Major major = new Major();
        major.setMajorId(majorDTO.getMajorId());
        major.setMajorName(majorDTO.getMajorName());
        major.setClassYearId(majorDTO.getClassYearId());
        if(majorRepository.existsByClassYearIdAndMajorNameIgnoreCase(major.getClassYearId(),major.getMajorName())){
            throw new IllegalStateException("New major's name overlaps with another in the same class year");
        }
        if(majorDTO.getNecessaryCredit() <= 1 || majorDTO.getNecessaryCredit() >= 301){
            throw new IllegalStateException("Necessary credit to pass must be between 1 and 300 credits");
        }
        major.setNecessaryCredit(major.getNecessaryCredit());

        Major savedMajor = majorRepository.save(major);
        return majorMapper.convertToDTO(savedMajor);
    }

    @Override
    public MajorDTO updateMajor(String majorId, MajorDTO majorDTO) {
        Major major = majorRepository.findById(majorId)
                .orElseThrow(() -> new RuntimeException("Major cannot be found"));
        if(majorDTO.getMajorId() != null){
            if(majorDTO.getMajorId().equals(majorId)) throw new IllegalStateException("New ID has to be different from old one");
            if(majorRepository.existsById(majorDTO.getMajorId())) throw new IllegalStateException("Another major is using this ID");
            major.setMajorId(majorDTO.getMajorId());
        }
        if(majorDTO.getMajorName() != null){
            if(majorRepository.existsByClassYearIdAndMajorNameIgnoreCase(major.getClassYearId(),majorDTO.getMajorName())){
                throw new IllegalStateException("New major's name overlaps with another in the same class year");
            }
            major.setMajorName(majorDTO.getMajorName());
        }
        if(majorDTO.getClassYearId() != null){
            if(majorRepository.existsByClassYearIdAndMajorNameIgnoreCase(majorDTO.getClassYearId(),major.getMajorName())){
                throw new IllegalStateException("New major's name overlaps with another in the same class year");
            }
            major.setClassYearId(majorDTO.getClassYearId());
        }
        if(majorDTO.getNecessaryCredit() != null){
            if(majorDTO.getNecessaryCredit() <= 1 || majorDTO.getNecessaryCredit() > 301){
                throw new IllegalStateException("Necessary credit to pass must be between 1 and 300 credits");
            }
            major.setNecessaryCredit(major.getNecessaryCredit());
        }

        Major savedMajor = majorRepository.save(major);
        return majorMapper.convertToDTO(savedMajor);
    }

    @Override
    public MajorDTO getMajorById(String majorId) {
        return majorMapper.convertToDTO(majorRepository.findById(majorId)
                .orElseThrow(() -> new RuntimeException("Major cannot be found")));
    }

    @Override
    public List<MajorDTO> getAllMajors() {
        return majorRepository.findAll().stream().map(majorMapper::convertToDTO).toList();
    }

    @Override
    public void deleteMajor(String majorId) {

    }

    @Override
    public List<MajorDTO> getAllMajorVersions(String majorName) {
        return majorRepository.findByMajorNameContainingIgnoreCase(majorName).stream()
                .map(majorMapper::convertToDTO).toList() ;
    }

    @Override
    public List<CourseDTO> getCoursesByMajor(String majorId) {
        return courseRepository.findByMajorId(majorId).stream()
                .map(courseMapper::convertToDTO).toList();
    }

    @Override
    public GraduationStatusDTO checkGraduationEligibility(String studentId) {
        GraduationStatusDTO studentStatus = new GraduationStatusDTO();
        studentStatus.setStudentId(studentId);

        Student checkedStudent = studentRepository.findById(studentId)
                        .orElseThrow(() -> new RuntimeException("Student cannot be found"));
        studentStatus.setMajorId(checkedStudent.getMajorId());
        studentStatus.setStudentName(checkedStudent.getFullName());

        Major major = majorRepository.findById(checkedStudent.getMajorId())
                        .orElseThrow(() -> new RuntimeException("Major cannot be found"));
        studentStatus.setCreditRequired(major.getNecessaryCredit());

        Integer creditEarned = enrollmentRepository.countMajorCredits(studentId, checkedStudent.getMajorId());
        studentStatus.setCreditEarned(creditEarned);
        if(creditEarned >= major.getNecessaryCredit()) studentStatus.setEligibleForGraduation(true);
        else studentStatus.setEligibleForGraduation(false);

        return studentStatus;
    }

    @Override
    public MajorStatsDTO getMajorStatistics(String majorId) {
        MajorStatsDTO statsDTO = new MajorStatsDTO();

        Major major = majorRepository.findById(majorId)
                        .orElseThrow(() -> new RuntimeException("Major cannot be found"));
        statsDTO.setMajorId(majorId);
        statsDTO.setMajorName(major.getMajorName());

        List<StudentClass> classList = studentClassRepository.findByMajorIdAndStatus(majorId, Status.ACTIVE);
        int totalStudent = 0 ;
        for(StudentClass studentClass:classList){
            totalStudent += studentClassService.getStudentCountInClass(studentClass.getClassId());
        }

        statsDTO.setTotalStudents(totalStudent);
        statsDTO.setTotalNumberOfClass(classList.size());
        statsDTO.setAverageStudentGPA(majorRepository.calculateAverageGpaForMajor(majorId));

        return statsDTO ;
    }


}
