package com.example.StudentDemo;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

public class StudentDAO {

    private SessionFactory sessionFactory;

    public StudentDAO() {
        sessionFactory = Utility.getFactory();
    }

    private Session getSession() {
        return sessionFactory.openSession();
    }

    public void save(Student s) {
        Session session = getSession();
        Transaction tx = session.beginTransaction();

        session.persist(s);

        tx.commit();
        session.close();
    }

    public List<Student> findAll() {
        Session session = getSession();

        List<Student> students =
                session.createQuery("from Student", Student.class).list();

        session.close();

        return students;
    }

    public Student findById(int id) {
        Session session = getSession();

        Student student = session.get(Student.class, id);

        session.close();

        return student;
    }

    public void update(Student s) {
        Session session = getSession();
        Transaction tx = session.beginTransaction();

        session.merge(s);

        tx.commit();
        session.close();
    }

    public void delete(int id) {
        Session session = getSession();
        Transaction tx = session.beginTransaction();

        Student student = session.get(Student.class, id);

        if (student != null) {
            session.remove(student);
        }

        tx.commit();
        session.close();
    }
}