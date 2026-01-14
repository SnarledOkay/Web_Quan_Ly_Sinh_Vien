package dto.Course;

import entities.Enums.Weekday;

import java.time.LocalDate;
import java.time.LocalTime;

public class CourseDetailDTO {
    private String courseId ;
    private String courseName ;
    private String professorId ;

    private String majorId ;
    private String subjectId ;
    private String semesterId ;

    private Weekday weekday ;
    private LocalTime startTime ;
    private Integer durationMinute ;
    private LocalTime endTime ;
    private LocalDate startDate ;
    private LocalDate endDate ;

    private Integer lessonNumber ;
    private Integer credit;
    private Integer admissionFee ;

    private Integer capacity ;
}
