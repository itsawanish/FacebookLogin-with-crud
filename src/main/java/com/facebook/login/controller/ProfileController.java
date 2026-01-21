package com.facebook.login.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.facebook.login.request.ProfileRequest;
import com.facebook.login.service.ProfileService;

@Controller
//marks this class as a spring MVC controller all request comes here and handled by this class:
//Registers this class as a web request handler
//Now Spring knows-> This class will handle browser requests:
public class ProfileController {

	@Autowired
	// field injection
	ProfileService profileService; // contains business logic

	// HOME PAGE
	// handle http get request:
	@GetMapping("viewProfile")
	public String viewProfile() {
		return "myPage";
	}

	// CREATE
	// handle http post request& save:
	@PostMapping("createProfile") // object that holds form data
	
	public String createProfile(@ModelAttribute ProfileRequest profileRequest) {

		int id = profileService.createProfile(profileRequest);
		System.out.println("Profile created with ID: " + id);

		return "success";
	}

	// READ ALL
	// take all data from database:
	@GetMapping("profileList")
	public String profileList(Model model) {

		model.addAttribute("profiles", profileService.fetchAllProfiles());

		return "profile-list";
	}

	// EDIT

	@GetMapping("editProfile")
	public String editProfile(@RequestParam("id") int id, Model model) {
		// here i use Model->for send data from controller to jsp:
		
		model.addAttribute("profile", profileService.fetchProfileById(id));

		return "profile-form";
	}

	// update
	@PostMapping("updateProfile")
	public String updateProfile(@ModelAttribute ProfileRequest profileRequest) {
		// set the http form data automatically into java object:
		
		profileService.updateProfile(profileRequest);
		return "redirect:/profileList";
	}

	// Delete
	@GetMapping("deleteProfile")
	public String deleteProfile(@RequestParam("id") int id) {
		// @RequestParam->Read values from url parameters:
		profileService.deleteProfile(id);
		return "redirect:/profileList";
	}

}
