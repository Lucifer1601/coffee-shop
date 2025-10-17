package com.setec.controller;

import java.security.PrivateKey;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.setec.entities.Booked;
import com.setec.repos.BookedRepo;
import com.setec.telegrambot.MyTelegramBot;

@Controller
public class MyController {
	//http://localhost:8081/
	
	@ModelAttribute("booked")
	public Booked booked() {
	    return new Booked();
	}
	
	@GetMapping({"/", "/home"})
    public String home(Model mod) {
        return "index";
    }
	
	@GetMapping("/about")
	public String about() {
		return "about";
	}
	
	@GetMapping("/service")
	public String service() {
		return "service";
	}
	
	@GetMapping("/menu")
	public String menu() {
		return "menu";
	}
	
	@GetMapping("/reservation")
    public String reservation(Model mod) {
        return "reservation";
    }
	
	@GetMapping("/testimonial")
	public String testimonial() {
		return "testimonial";
	}
	
	@GetMapping("/contact")
	public String contact() {
		return "contact";
	}
	
	@Autowired
	private BookedRepo bookedRepo;
	
	@Autowired
	private MyTelegramBot bot;
	
	@PostMapping("/success")
	public String success(@ModelAttribute Booked booked, Model model) {
	    // Save booking
	    Booked savedBooking = bookedRepo.save(booked);

	    // Add to model for Thymeleaf
	    model.addAttribute("booked", savedBooking);

	    // Format Telegram message
//	    String message = String.format(
//	        "🆔 ID: %d\n" +
//	        "👤 Name: %s\n" +
//	        "☎️ Phone Number: %s\n" +
//	        "📩 Email: %s\n" +
//	        "📅 Date: %s\n" +
//	        "🕐 Time: %s\n" +
//	        "👥 Person: %d",
//	        savedBooking.getId(),
//	        savedBooking.getName(),
//	        savedBooking.getPhoneNumber(),
//	        savedBooking.getEmail(),
//	        savedBooking.getDate(),
//	        savedBooking.getTime(),
//	        savedBooking.getPerson()
//	    );
	    
	    

	    bot.message("🆔 id: " + savedBooking.getId() + "\n"
	            + "👤 name: " + savedBooking.getName() + "\n"
	            + "☎️ phone: " + savedBooking.getPhoneNumber()+ "\n"
	            + "📩 Email: " + savedBooking.getEmail() + "\n"
	            + "📅 Date: " + savedBooking.getDate() + "\n"
	            + "🕐 Time: " + savedBooking.getTime() + "\n"
	            + "👥 Person: " + savedBooking.getPerson());
	    
	    return "success";
	}


}
