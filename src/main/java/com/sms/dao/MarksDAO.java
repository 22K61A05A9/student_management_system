package com.sms.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import com.sms.DBConnection;
import com.sms.model.Marks;

import java.util.*;
public class MarksDAO {

    public static int addMarks(Marks m) {

        int status = 0;

        try {

            Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(
                    "insert into marks(student_id,subject,marks) values(?,?,?)");

            ps.setInt(1, m.getStudentId());
            ps.setString(2, m.getSubject());
            ps.setInt(3, m.getMarks());

            status = ps.executeUpdate();

        } catch(Exception e) {
            e.printStackTrace();
        }

        return status;
    }
    public static List<Marks> getAllMarks() {

        List<Marks> list = new ArrayList<>();

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement("select * from marks");

            ResultSet rs = ps.executeQuery();

            while(rs.next()) {

                Marks m = new Marks();

                m.setId(rs.getInt("id"));
                m.setStudentId(rs.getInt("student_id"));
                m.setSubject(rs.getString("subject"));
                m.setMarks(rs.getInt("marks"));

                list.add(m);
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    public static int getTotalMarksRecords() {

    	int count = 0;

        try {

            Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(
                    "select count(*) from marks");

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {
                count = rs.getInt(1);
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        return count;
    }

    public static List<Map<String,Object>> getStudentMarks() {

        List<Map<String,Object>> list =
                new ArrayList<>();

        try {

            Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(
                    "SELECT m.id, s.name, s.course, m.subject, m.marks " +
                    "FROM students s " +
                    "INNER JOIN marks m ON s.id = m.student_id");

            ResultSet rs =
                    ps.executeQuery();

            while(rs.next()) {

                Map<String,Object> row =
                        new HashMap<>();
                row.put("id", rs.getInt("id"));
                row.put("name",
                        rs.getString("name"));

                row.put("course",
                        rs.getString("course"));

                row.put("subject",
                        rs.getString("subject"));

                row.put("marks",
                        rs.getInt("marks"));

                list.add(row);
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    
    public static int updateMarks(Marks m) {

        int status = 0;

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(
                    "update marks set subject=?, marks=? where id=?");

            ps.setString(1,m.getSubject());
            ps.setInt(2,m.getMarks());
            ps.setInt(3,m.getId());

            status = ps.executeUpdate();

        } catch(Exception e) {
            e.printStackTrace();
        }

        return status;
    }
    public static int deleteMarks(int id) {

        int status = 0;

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(
                    "delete from marks where id=?");

            ps.setInt(1,id);

            status = ps.executeUpdate();

        } catch(Exception e) {
            e.printStackTrace();
        }

        return status;
    }
    public static List<Map<String,Object>> getPerformanceReport() {

        List<Map<String,Object>> list = new ArrayList<>();

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps =
                con.prepareStatement(
                "SELECT s.name, s.course, m.subject, m.marks " +
                "FROM students s " +
                "INNER JOIN marks m ON s.id = m.student_id");

            ResultSet rs = ps.executeQuery();

            while(rs.next()) {

                Map<String,Object> row = new HashMap<>();

                row.put("name", rs.getString("name"));
                row.put("course", rs.getString("course"));
                row.put("subject", rs.getString("subject"));
                row.put("marks", rs.getInt("marks"));

                list.add(row);
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    public static List<Map<String,Object>> searchMarksByName(String keyword){

        List<Map<String,Object>> list =
                new ArrayList<>();

        try{

            Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(

                    "SELECT s.name,s.course,m.subject,m.marks " +
                    "FROM students s " +
                    "INNER JOIN marks m " +
                    "ON s.id=m.student_id " +
                    "WHERE s.name LIKE ?"

                    );

            ps.setString(1,"%"+keyword+"%");

            ResultSet rs = ps.executeQuery();

            while(rs.next()){

                Map<String,Object> row =
                        new HashMap<>();

                row.put("name",
                        rs.getString("name"));

                row.put("course",
                        rs.getString("course"));

                row.put("subject",
                        rs.getString("subject"));

                row.put("marks",
                        rs.getInt("marks"));

                list.add(row);
            }

        }catch(Exception e){
            e.printStackTrace();
        }

        return list;
    }
    public static Marks getMarksById(int id) {

        Marks m = null;

        try {

            Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(
                    "select * from marks where id=?");

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {

                m = new Marks();

                m.setId(rs.getInt("id"));
                m.setStudentId(rs.getInt("student_id"));
                m.setSubject(rs.getString("subject"));
                m.setMarks(rs.getInt("marks"));
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        return m;
    }
}
