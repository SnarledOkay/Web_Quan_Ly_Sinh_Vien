package mapper;

import dto.Major.MajorDTO;
import entities.University.Major;

public class MajorMapper {
    public MajorDTO convertToDTO(Major major){
        return new MajorDTO(major.getMajorId(), major.getClassYearId(),
                major.getMajorName(), major.getNecessaryCredit());
    }
}
