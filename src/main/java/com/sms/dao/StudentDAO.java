package com.sms.dao;

import java.sql.*;
import java.util.*;


import com.sms.DBConnection;
import com.sms.model.Student;

public class StudentDAO {

    public static int addStudent(Student s) {

        int status = 0;

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(
                    "insert into students(name,email,course) values(?,?,?)");

            ps.setString(1, s.getName());
            ps.setString(2, s.getEmail());
            ps.setString(3, s.getCourse());

            status = ps.executeUpdate();

        } catch(Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    public static List<Student> getAllStudents() {

        List<Student> list = new ArrayList<>();

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement("select * from students");

            ResultSet rs = ps.executeQuery();

            while(rs.next()) {

                Student s = new Student();

                s.setId(rs.getInt("id"));
                s.setName(rs.getString("name"));
                s.setEmail(rs.getString("email"));
                s.setCourse(rs.getString("course"));

                list.add(s);
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public static Student getStudentById(int id) {

        Student s = new Student();

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(
                            "select * from students where id=?");

            ps.setInt(1,id);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {

                s.setId(rs.getInt("id"));
                s.setName(rs.getString("name"));
                s.setEmail(rs.getString("email"));
                s.setCourse(rs.getString("course"));
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        return s;
    }

    public static int updateStudent(Student s) {

        int status = 0;

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(
                            "update students set name=?,email=?,course=? where id=?");

            ps.setString(1,s.getName());
            ps.setString(2,s.getEmail());
            ps.setString(3,s.getCourse());
            ps.setInt(4,s.getId());

            status = ps.executeUpdate();

        } catch(Exception e) {
            e.printStackTrace();
        }

        return status;
    }
    public static int deleteStudent(int id) {

        int status = 0;

        try {

            Connection con = DBConnection.getConnection();

            // delete marks first
            PreparedStatement ps1 =
                    con.prepareStatement(
                            "delete from marks where student_id=?");

            ps1.setInt(1, id);
            ps1.executeUpdate();

            // then delete student
            PreparedStatement ps2 =
                    con.prepareStatement(
                            "delete from students where id=?");

            ps2.setInt(1, id);

            status = ps2.executeUpdate();

        } catch(Exception e) {
            e.printStackTrace();
        }

        return status;
    }
    public static List<Student> searchStudents(String keyword){

        List<Student> list = new ArrayList<>();

        try{

            Connection con = DBConnection.getConnection();

            PreparedStatement ps =
                con.prepareStatement(
                "select * from students where name like ? or email like ? or course like ?");

            String search="%"+keyword+"%";

            ps.setString(1,search);
            ps.setString(2,search);
            ps.setString(3,search);

            ResultSet rs=ps.executeQuery();

            while(rs.next()){

                Student s=new Student();

                s.setId(rs.getInt("id"));
                s.setName(rs.getString("name"));
                s.setEmail(rs.getString("email"));
                s.setCourse(rs.getString("course"));

                list.add(s);
            }

        }catch(Exception e){
            e.printStackTrace();
        }

        return list;
    }
    public static boolean emailExists(String email) {

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(
                            "select * from students where email=?");

            ps.setString(1,email);

            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch(Exception e) {
            e.printStackTrace();
        }

        return false;
    }
    public static int getTotalStudents(){

        int count=0;

        try{

            Connection con=DBConnection.getConnection();

            PreparedStatement ps=
                    con.prepareStatement(
                            "select count(*) from students");

            ResultSet rs=ps.executeQuery();

            if(rs.next()){
                count=rs.getInt(1);
            }

        }catch(Exception e){
            e.printStackTrace();
        }

        return count;
    }
    public static String getStudentNameById(int id) {

        String name = "";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(
                    "select name from students where id=?");

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {
                name = rs.getString("name");
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        return name;
    }
}