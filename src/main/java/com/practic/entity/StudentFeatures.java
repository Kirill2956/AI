package com.practic.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "student_features")
public class StudentFeatures {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SchoolType school;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SexType sex;
    
    @Min(15) @Max(22)
    @Column(nullable = false)
    private Integer age;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AddressType address;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private FamilySize famsize;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ParentStatus pstatus;
    
    @Min(0) @Max(4)
    @Column(nullable = false)
    private Integer medu;
    
    @Min(0) @Max(4)
    @Column(nullable = false)
    private Integer fedu;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private JobType mjob;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private JobType fjob;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ReasonType reason;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private GuardianType guardian;
    
    @Min(1) @Max(4)
    @Column(nullable = false)
    private Integer traveltime;
    
    @Min(1) @Max(4)
    @Column(nullable = false)
    private Integer studytime;
    
    @Min(0) @Max(3)
    @Column(nullable = false)
    private Integer failures;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SupportType schoolsup;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SupportType famsup;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SupportType paid;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SupportType activities;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SupportType nursery;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SupportType higher;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private InternetType internet;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private RomanticType romantic;
    
    @Min(1) @Max(5)
    @Column(nullable = false)
    private Integer famrel;
    
    @Min(1) @Max(5)
    @Column(nullable = false)
    private Integer freetime;
    
    @Min(1) @Max(5)
    @Column(nullable = false)
    private Integer goout;
    
    @Min(1) @Max(5)
    @Column(nullable = false)
    private Integer dalc;
    
    @Min(1) @Max(5)
    @Column(nullable = false)
    private Integer walc;
    
    @Min(1) @Max(5)
    @Column(nullable = false)
    private Integer health;
    
    @Min(0) @Max(93)
    @Column(nullable = false)
    private Integer absences;
    
    @Min(0) @Max(20)
    @Column(nullable = false)
    private Integer g1;
    
    @Min(0) @Max(20)
    @Column(nullable = false)
    private Integer g2;
    
    // Enums
    public enum SchoolType { GP, MS }
    public enum SexType { F, M }
    public enum AddressType { U, R }
    public enum FamilySize { LE3, GT3 }
    public enum ParentStatus { T, A }
    public enum JobType { teacher, health, services, at_home, other }
    public enum ReasonType { home, reputation, course, other }
    public enum GuardianType { mother, father, other }
    public enum SupportType { yes, no }
    public enum InternetType { yes, no }
    public enum RomanticType { yes, no }
    

    public StudentFeatures() {}
    

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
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
