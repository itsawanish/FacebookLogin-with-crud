package com.facebook.login.repository;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.facebook.login.entity.ProfileEntity;

@Repository
public class ProfileRepository {

    @Autowired
    SessionFactory sessionFactory;

    // CREATE
    public int saveProfile(ProfileEntity profileEntity) {

        System.out.println("ProfileRepository.saveProfile() START");

        Session session = sessionFactory.openSession();
        Transaction txn = session.beginTransaction();

        int id = (Integer) session.save(profileEntity);

        txn.commit();
        session.close();

        System.out.println("ProfileRepository.saveProfile() END");
        return id;
    }
    public ProfileEntity getProfileByEmail(String _email) {

		System.out.println("ProfileRepository.getProfileByEmail():::::::::::: START");
		Session session = sessionFactory.openSession();

		ProfileEntity response = session.createQuery("from ProfileEntity where email=:email", ProfileEntity.class)
				.setParameter("email", _email).uniqueResult();

		System.out.println("ProfileRepository.getProfileByEmail()::::::::::::::::::::: END");

		return response;

	}

    // READ ALL
    public List<ProfileEntity> getAllProfiles() {

        Session session = sessionFactory.openSession();

        List<ProfileEntity> list =
                session.createQuery("from ProfileEntity", ProfileEntity.class)
                       .list();

        session.close();
        return list;
    }

    // READ BY ID
    public ProfileEntity getProfileById(int id) {

        Session session = sessionFactory.openSession();
        ProfileEntity profile = session.get(ProfileEntity.class, id);
        session.close();

        return profile;
    }

    // UPDATE
    public void updateProfile(ProfileEntity profileEntity) {

        Session session = sessionFactory.openSession();
        Transaction txn = session.beginTransaction();

        session.update(profileEntity);

        txn.commit();
        session.close();
    }

    // DELETE
    public void deleteProfile(int id) {

        Session session = sessionFactory.openSession();
        Transaction txn = session.beginTransaction();

        ProfileEntity profile = session.get(ProfileEntity.class, id);
        if (profile != null) {
            session.delete(profile);
        }

        txn.commit();
        session.close();
    }
    
}
