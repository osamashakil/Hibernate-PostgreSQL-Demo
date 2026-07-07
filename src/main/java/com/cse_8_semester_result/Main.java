package com.cse_8_semester_result;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Main {
    public static void main(String[] args) {
        Result r1 = new Result("osama shakil","22cs41","male",8.67f);
        Result r2 = new Result("suhail khan","22cs43","male",8.43f);
        Result r3 = new Result("Nawed Ahmad","22CS23","male",7.43f);
        Result r4 = new Result( "Rahim Uddin", "22CS44", "male", 8.75f);
        Result r5 = new Result( "Karim Hasan", "22CS45", "male", 6.62f);
        Result r6 = new Result( "Nusrat Jahan", "22CS46", "female", 7.91f);
        Result r7 = new Result( "Fahim Ahmed", "22CS47", "male", 7.48f);
        Result r8 = new Result( "Sadia Akter", "22CS48", "female", 5.84f);
        Result r9 = new Result( "Tanvir Hossain", "22CS49", "male", 6.57f);
        Result r10 = new Result("Mim Islam", "22CS50", "female", 8.96f);
        Result r11 = new Result("Arif Chowdhury", "22CS51", "male", 4.69f);
        Result r12 = new Result("Jannatul Ferdous", "22CS52", "female", 7.88f);
        Result r13 = new Result("Sabbir Rahman", "22CS53", "male", 5.73f);
        Result r14 = new Result("Shakib Al Hasan", "22CS54", "male", 9.12f);
        Result r15 = new Result("Mehedi Hasan", "22CS55", "male", 8.01f);
        Result r16 = new Result("Farzana Akter", "22CS56", "female", 7.35f);
        Result r17 = new Result("Rifat Hossain", "22CS57", "male", 6.98f);
        Result r18 = new Result("Tanjina Islam", "22CS58", "female", 8.56f);
        Result r19 = new Result("Rakibul Hasan", "22CS59", "male", 5.94f);
        Result r20 = new Result("Sumaiya Rahman", "22CS60", "female", 9.34f);
        Result r21 = new Result("Mahmudul Hasan", "22CS61", "male", 7.61f);
        Result r22 = new Result("Priya Sarker", "22CS62", "female", 8.19f);
        Result r23 = new Result("Siam Ahmed", "22CS63", "male", 6.73f);
        Result r24 = new Result("Nabila Noor", "22CS64", "female", 8.87f);
        Result r25 = new Result("Hasib Chowdhury", "22CS65", "male", 7.24f);
        Result r26 = new Result("Anika Tasnim", "22CS66", "female", 9.48f);
        Result r27 = new Result("Zubair Rahman", "22CS67", "male", 6.45f);
        Result r28 = new Result("Maliha Khan", "22CS68", "female", 8.73f);
        Result r29 = new Result("Nayeem Islam", "22CS69", "male", 7.82f);
        Result r30 = new Result("Tasfia Jannat", "22CS70", "female", 9.05f);

        Result[] results = {r1,r2,r3,r4,r5,r6,r7,r8,r9,r10,r11,r12,r13,r14,r15,r16,r17,r18,r19,r20,r21,r22,r23,r24,r25,r26,r27,r28,r29,r30};

        Configuration config = new Configuration();
        config.addAnnotatedClass(com.cse_8_semester_result.Result.class);

        config.configure(); // it will load the configur

        SessionFactory  factory = config.buildSessionFactory();
        Session session = factory.openSession();
        Transaction transaction = session.beginTransaction();
        for(Result r: results) {
            session.persist(r);
        }
        transaction.commit();
    }
}