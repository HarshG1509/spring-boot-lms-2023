package lms;
import jakarta.persistence.*;import com.fasterxml.jackson.annotation.JsonIgnore;
@MappedSuperclass class Row { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id; }
@Entity @Table(name="accounts") class Account extends Row { @Column(unique=true,nullable=false) public String email; public String name,role; @JsonIgnore public String password; public boolean approved,enabled=true; }
@Entity @Table(name="lms_category") class Category extends Row {public String name;}
@Entity @Table(name="lms_course") class Course extends Row {public String title; @Column(length=10000) public String description; public Long categoryId,ownerId; public double rating; public long reviewCount;}
@Entity @Table(name="lms_section") class Section extends Row {public Long courseId; public String title; public int position;}
@Entity @Table(name="lms_lesson") class Lesson extends Row {public Long sectionId; public String title,type; @Column(length=20000) public String content; public int position;}
@Entity @Table(uniqueConstraints=@UniqueConstraint(columnNames={"studentId","courseId"})) class Enrollment extends Row {public Long studentId,courseId,lastAccessedLessonId;}
@Entity @Table(uniqueConstraints=@UniqueConstraint(columnNames={"studentId","lessonId"})) class Completion extends Row {public Long studentId,lessonId;}
@Entity @Table(uniqueConstraints=@UniqueConstraint(columnNames={"studentId","courseId"})) class Review extends Row {public Long studentId,courseId; public int stars; @Column(length=4000) public String comment;}
@Entity @Table(name="lms_quiz") class Quiz extends Row {public Long courseId; public String title; public int seconds;}
@Entity @Table(name="lms_question") class Question extends Row {public Long quizId; public String prompt,a,b,c,d; @JsonIgnore public int correct;}
@Entity @Table(name="lms_attempt") class Attempt extends Row {public Long studentId,quizId; public long started,finished; public int score,total;}
@Entity @Table(name="lms_assignment") class Assignment extends Row {public Long courseId; public String title; @Column(length=4000) public String instructions;}
@Entity @Table(name="lms_submission") class Submission extends Row {public Long studentId,assignmentId; public String filename,storedName; public long submitted;}
