package com.university.canteen.dao;
import java.util.List;
import com.university.entity.Student;

public class StudentDAO extends BasicDAO<Student> {
    /** 根据姓名+班级查询学生 */
    public Student findByNameAndClass(String name, String className) {
        String sql = "SELECT StudentID, Name, ClassName "
                + "FROM Student WHERE Name = ? AND ClassName = ?";
        return querySingle(sql, Student.class, name, className);
    }

    /** 插入新学生 */
    public int insert(String name, String className) {
        String sql = "INSERT INTO Student(Name, ClassName) VALUES(?,?)";
        return update(sql, name, className);
    }

    /** 查询所有学生 */
    public List<Student> findAll() {
        String sql = "SELECT StudentID AS studentID, Name AS name, ClassName AS className FROM Student";
        return queryMultiply(sql, Student.class);
    }


}
