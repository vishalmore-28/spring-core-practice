package com.NIT.Exam2.model;

import com.NIT.Exam2.validation.BeanValidator;
import java.util.Set;

public class Course {

    private String courseId;
    private String courseName;
    private String trainerName;
    private Set<String> topics;

    public Course() {
    }

    public Course(String courseId, String courseName, String trainerName, Set<String> topics) {
        setCourseId(courseId);
        setCourseName(courseName);
        setTrainerName(trainerName);
        setTopics(topics);
    }

    public String getCourseId() {
        return courseId;
    }

    public void setCourseId(String courseId) {
        this.courseId = BeanValidator.requireNonBlank(courseId, "courseId");
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = BeanValidator.requireNonBlank(courseName, "courseName");
    }

    public String getTrainerName() {
        return trainerName;
    }

    public void setTrainerName(String trainerName) {
        this.trainerName = BeanValidator.requireNonBlank(trainerName, "trainerName");
    }

    public Set<String> getTopics() {
        return topics;
    }

    public void setTopics(Set<String> topics) {
        this.topics = BeanValidator.requireNonEmptyCollection(topics, "topics");
    }

    @Override
    public String toString() {
        return "Course [courseId=" + courseId + ", courseName=" + courseName
                + ", trainerName=" + trainerName + ", topics=" + topics + "]";
    }
}
