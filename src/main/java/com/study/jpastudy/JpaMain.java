package com.study.jpastudy;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.PersistenceConfiguration;

public class JpaMain {

  public static void main(String[] args) {
    PersistenceConfiguration configuration = JpaConfig.createConfiguration();
    EntityManagerFactory emf = configuration.createEntityManagerFactory();
    EntityManager em = emf.createEntityManager();

    EntityTransaction tx = em.getTransaction(); //트랜젝션 획득
    tx.begin();

    //여기에 실제 동작하는 코드 작성
    try{
      Member member = new Member();
      member.setId(2L);
      member.setName("HelloB");

      em.persist(member);  //예외발생

      tx.commit();
    }catch(Exception e){
      e.printStackTrace();  //예외 출력
      tx.rollback();
      //추가 코드 끝
    }finally{
      em.close();
    }







    emf.close();
  }

}
