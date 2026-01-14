package service;

import dto.Course.CourseDTO;
import dto.Major.GraduationStatusDTO;
import dto.Major.MajorDTO;
import dto.Major.MajorStatsDTO;

import java.util.List;

public interface MajorService {
    MajorDTO createMajor(MajorDTO majorDTO);

    MajorDTO updateMajor(String majorId, MajorDTO majorDTO);
    MajorDTO getMajorById(String majorId);
    List<MajorDTO> getAllMajors();

    void deleteMajor(String majorId);
    List<MajorDTO> getAllMajorVersions(String majorName);
    List<CourseDTO> getCoursesByMajor(String majorId);

    GraduationStatusDTO checkGraduationEligibility(String studentId);
    MajorStatsDTO getMajorStatistics(String majorId);
}
