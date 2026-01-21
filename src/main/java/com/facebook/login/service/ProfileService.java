package com.facebook.login.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.facebook.login.entity.ProfileEntity;
import com.facebook.login.exception.ProfileAlreadyRegisteredException;
import com.facebook.login.repository.ProfileRepository;
import com.facebook.login.request.ProfileRequest;

import jakarta.transaction.Transactional;

@Service
public class ProfileService {

    @Autowired
    ProfileRepository profileRepository;


    // CREATE
    @Transactional
    public int createProfile(ProfileRequest profileRequest) {

        // Check if email already exists
        ProfileEntity existingProfile =
                profileRepository.getProfileByEmail(profileRequest.getEmail());

        if (existingProfile != null) {
            //Throw custom exception (handled globally)
            throw new ProfileAlreadyRegisteredException("PEC-001");
        }

        //Create and save entity
        ProfileEntity profileEntity = new ProfileEntity();
        profileEntity.setName(profileRequest.getName());
        profileEntity.setEmail(profileRequest.getEmail());
        profileEntity.setPhone(profileRequest.getPhone());

        return profileRepository.saveProfile(profileEntity);
    }

    // READ ALL
    public List<ProfileEntity> fetchAllProfiles() {
        return profileRepository.getAllProfiles();
    }

    // READ BY ID
    public ProfileEntity fetchProfileById(int id) {
        return profileRepository.getProfileById(id);
    }

    // UPDATE
    public void updateProfile(ProfileRequest profileRequest) {

        ProfileEntity entity = new ProfileEntity();
        entity.setId(profileRequest.getId());   // IMPORTANT
        entity.setName(profileRequest.getName());
        entity.setEmail(profileRequest.getEmail());
        entity.setPhone(profileRequest.getPhone());

        profileRepository.updateProfile(entity);
    }

    // DELETE
    public void deleteProfile(int id) {
        profileRepository.deleteProfile(id);
    }
}
