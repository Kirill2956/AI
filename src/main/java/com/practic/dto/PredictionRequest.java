package com.practic.dto;

import jakarta.validation.constraints.*;
import com.practic.entity.StudentFeatures.SchoolType;
import com.practic.entity.StudentFeatures.SexType;
import com.practic.entity.StudentFeatures.AddressType;
import com.practic.entity.StudentFeatures.FamilySize;
import com.practic.entity.StudentFeatures.ParentStatus;
import com.practic.entity.StudentFeatures.JobType;
import com.practic.entity.StudentFeatures.ReasonType;
import com.practic.entity.StudentFeatures.GuardianType;
import com.practic.entity.StudentFeatures.SupportType;
import com.practic.entity.StudentFeatures.InternetType;
import com.practic.entity.StudentFeatures.RomanticType;

public class PredictionRequest {
    
    @NotNull(message = "School is required")
    private SchoolType school;
    
    @NotNull(message = "Sex is required")
    private SexType sex;
    
    @NotNull(message = "Age is required")
    @Min(value = 15, message = "Age must be at least 15")
    @Max(value = 22, message = "Age must be at most 22")
    private Integer age;
    
    @NotNull(message = "Address is required")
    private AddressType address;
    
    @NotNull(message = "Family size is required")
    private FamilySize famsize;
    
    @NotNull(message = "Parent status is required")
    private ParentStatus pstatus;
    
    @NotNull(message = "Mother education is required")
    @Min(value = 0, message = "Mother education must be at least 0")
    @Max(value = 4, message = "Mother education must be at most 4")
    private Integer medu;
    
    @NotNull(message = "Father education is required")
    @Min(value = 0, message = "Father education must be at least 0")
    @Max(value = 4, message = "Father education must be at most 4")
    private Integer fedu;
    
    @NotNull(message = "Mother job is required")
    private JobType mjob;
    
    @NotNull(message = "Father job is required")
    private JobType fjob;
    
    @NotNull(message = "Reason is required")
    private ReasonType reason;
    
    @NotNull(message = "Guardian is required")
    private GuardianType guardian;
    
    @NotNull(message = "Travel time is required")
    @Min(value = 1, message = "Travel time must be at least 1")
    @Max(value = 4, message = "Travel time must be at most 4")
    private Integer traveltime;
    
    @NotNull(message = "Study time is required")
    @Min(value = 1, message = "Study time must be at least 1")
    @Max(value = 4, message = "Study time must be at most 4")
    private Integer studytime;
    
    @NotNull(message = "Failures is required")
    @Min(value = 0, message = "Failures must be at least 0")
    @Max(value = 3, message = "Failures must be at most 3")
    private Integer failures;
    
    @NotNull(message = "School support is required")
    private SupportType schoolsup;
    
    @NotNull(message = "Family support is required")
    private SupportType famsup;
    
    @NotNull(message = "Paid is required")
    private SupportType paid;
    
    @NotNull(message = "Activities is required")
    private SupportType activities;
    
    @NotNull(message = "Nursery is required")
    private SupportType nursery;
    
    @NotNull(message = "Higher is required")
    private SupportType higher;
    
    @NotNull(message = "Internet is required")
    private InternetType internet;
    
    @NotNull(message = "Romantic is required")
    private RomanticType romantic;
    
    @NotNull(message = "Family relations is required")
    @Min(value = 1, message = "Family relations must be at least 1")
    @Max(value = 5, message = "Family relations must be at most 5")
    private Integer famrel;
    
    @NotNull(message = "Free time is required")
    @Min(value = 1, message = "Free time must be at least 1")
    @Max(value = 5, message = "Free time must be at most 5")
    private Integer freetime;
    
    @NotNull(message = "Go out is required")
    @Min(value = 1, message = "Go out must be at least 1")
    @Max(value = 5, message = "Go out must be at most 5")
    private Integer goout;
    
    @NotNull(message = "Workday alcohol consumption is required")
    @Min(value = 1, message = "Workday alcohol consumption must be at least 1")
    @Max(value = 5, message = "Workday alcohol consumption must be at most 5")
    private Integer dalc;
    
    @NotNull(message = "Weekend alcohol consumption is required")
    @Min(value = 1, message = "Weekend alcohol consumption must be at least 1")
    @Max(value = 5, message = "Weekend alcohol consumption must be at most 5")
    private Integer walc;
    
    @NotNull(message = "Health is required")
    @Min(value = 1, message = "Health must be at least 1")
    @Max(value = 5, message = "Health must be at most 5")
    private Integer health;
    
    @NotNull(message = "Absences is required")
    @Min(value = 0, message = "Absences must be at least 0")
    @Max(value = 93, message = "Absences must be at most 93")
    private Integer absences;
    
    @NotNull(message = "G1 is required")
    @Min(value = 0, message = "G1 must be at least 0")
    @Max(value = 20, message = "G1 must be at most 20")
    private Integer g1;
    
    @NotNull(message = "G2 is required")
    @Min(value = 0, message = "G2 must be at least 0")
    @Max(value = 20, message = "G2 must be at most 20")
    private Integer g2;
    
    // Getters and Setters
    public SchoolType getSchool() { return school; }
    public void setSchool(SchoolType school) { this.school = school; }
    
    public SexType getSex() { return sex; }
    public void setSex(SexType sex) { this.sex = sex; }
    
    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }
    
    public AddressType getAddress() { return address; }
    public void setAddress(AddressType address) { this.address = address; }
    
    public FamilySize getFamsize() { return famsize; }
    public void setFamsize(FamilySize famsize) { this.famsize = famsize; }
    
    public ParentStatus getPstatus() { return pstatus; }
    public void setPstatus(ParentStatus pstatus) { this.pstatus = pstatus; }
    
    public Integer getMedu() { return medu; }
    public void setMedu(Integer medu) { this.medu = medu; }
    
    public Integer getFedu() { return fedu; }
    public void setFedu(Integer fedu) { this.fedu = fedu; }
    
    public JobType getMjob() { return mjob; }
    public void setMjob(JobType mjob) { this.mjob = mjob; }
    
    public JobType getFjob() { return fjob; }
    public void setFjob(JobType fjob) { this.fjob = fjob; }
    
    public ReasonType getReason() { return reason; }
    public void setReason(ReasonType reason) { this.reason = reason; }
    
    public GuardianType getGuardian() { return guardian; }
    public void setGuardian(GuardianType guardian) { this.guardian = guardian; }
    
    public Integer getTraveltime() { return traveltime; }
    public void setTraveltime(Integer traveltime) { this.traveltime = traveltime; }
    
    public Integer getStudytime() { return studytime; }
    public void setStudytime(Integer studytime) { this.studytime = studytime; }
    
    public Integer getFailures() { return failures; }
    public void setFailures(Integer failures) { this.failures = failures; }
    
    public SupportType getSchoolsup() { return schoolsup; }
    public void setSchoolsup(SupportType schoolsup) { this.schoolsup = schoolsup; }
    
    public SupportType getFamsup() { return famsup; }
    public void setFamsup(SupportType famsup) { this.famsup = famsup; }
    
    public SupportType getPaid() { return paid; }
    public void setPaid(SupportType paid) { this.paid = paid; }
    
    public SupportType getActivities() { return activities; }
    public void setActivities(SupportType activities) { this.activities = activities; }
    
    public SupportType getNursery() { return nursery; }
    public void setNursery(SupportType nursery) { this.nursery = nursery; }
    
    public SupportType getHigher() { return higher; }
    public void setHigher(SupportType higher) { this.higher = higher; }
    
    public InternetType getInternet() { return internet; }
    public void setInternet(InternetType internet) { this.internet = internet; }
    
    public RomanticType getRomantic() { return romantic; }
    public void setRomantic(RomanticType romantic) { this.romantic = romantic; }
    
    public Integer getFamrel() { return famrel; }
    public void setFamrel(Integer famrel) { this.famrel = famrel; }
    
    public Integer getFreetime() { return freetime; }
    public void setFreetime(Integer freetime) { this.freetime = freetime; }
    
    public Integer getGoout() { return goout; }
    public void setGoout(Integer goout) { this.goout = goout; }
    
    public Integer getDalc() { return dalc; }
    public void setDalc(Integer dalc) { this.dalc = dalc; }
    
    public Integer getWalc() { return walc; }
    public void setWalc(Integer walc) { this.walc = walc; }
    
    public Integer getHealth() { return health; }
    public void setHealth(Integer health) { this.health = health; }
    
    public Integer getAbsences() { return absences; }
    public void setAbsences(Integer absences) { this.absences = absences; }
    
    public Integer getG1() { return g1; }
    public void setG1(Integer g1) { this.g1 = g1; }
    
    public Integer getG2() { return g2; }
    public void setG2(Integer g2) { this.g2 = g2; }
}
