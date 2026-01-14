package dto.Subject;

public class SubjectSearchCriteriaDTO {
    private String keyword ;
    private String departmentId ;
    private Integer minCredit ;
    private Integer maxCredit ;

    public SubjectSearchCriteriaDTO(String keyword, String departmentId, Integer minCredit, Integer maxCredit) {
        this.keyword = keyword;
        this.departmentId = departmentId;
        this.minCredit = minCredit;
        this.maxCredit = maxCredit;
    }

    public String getKeyword() {
        return keyword;
    }

    public void setKeyword(String keyword) {
        this.keyword = keyword;
    }

    public String getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(String departmentId) {
        this.departmentId = departmentId;
    }

    public Integer getMinCredit() {
        return minCredit;
    }

    public void setMinCredit(Integer minCredit) {
        this.minCredit = minCredit;
    }

    public Integer getMaxCredit() {
        return maxCredit;
    }

    public void setMaxCredit(Integer maxCredit) {
        this.maxCredit = maxCredit;
    }
}
