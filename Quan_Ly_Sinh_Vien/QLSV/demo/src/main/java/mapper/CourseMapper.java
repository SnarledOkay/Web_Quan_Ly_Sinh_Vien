package mapper;

import dto.Course.CourseDTO;
import entities.University.Course;
import entities.University.Major;
import entities.University.Subject;
import repository.MajorRepository;
import repository.SemesterRepository;
import repository.SubjectRepository;

public class CourseMapper {
    private SubjectRepository subjectRepository ;
    private MajorRepository majorRepository ;
    private SemesterRepository semesterRepository ;

    public CourseDTO convertToDTO(Course course){
        String subjectId = course.getSubjectId() ;
        String majorId = course.getMajorId() ;

        Subject subject = subjectRepository.findById(subjectId)
                .orElseThrow(() -> new RuntimeException("Subject cannot be found"));
        Major major = majorRepository.findById(majorId)
                .orElseThrow(() -> new RuntimeException("Major cannot be found"));

        String majorName = major.getMajorName() ;
        String subjectName = subject.getSubjectName() ;

        return new CourseDTO(course.getCourseId(), course.getCourseName(), majorName, subjectName, course.getSemesterId(), course.getProfessorId(),
                course.getWeekday(), course.getStartTime(), course.getEndTime(), course.getDurationMinute(), course.getStartDate(), course.getEndDate(),
                course.getLessonNumber(), course.getCredit(), course.getAdmissionFee(), course.getStudentList(), course.getCapacity(), course.getStatus());
    }
}
