package com.bookingCab.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.bookingCab.model.BookingForm;
import com.bookingCab.model.ContactForm;
import com.bookingCab.service.BookingFormService;
import com.bookingCab.service.ContactFormService;



@Controller
@RequestMapping("admin")
public class AdminController {
	
	private ContactFormService contactFormService;
	private BookingFormService bookingFormService;
	
	@Autowired
	public void setContactFormService(ContactFormService contactFormService) {
		this.contactFormService=contactFormService;
	}
	
	@Autowired
	public void setBookingFormService(BookingFormService bookingFormService) {
		this.bookingFormService=bookingFormService;
	}
	
	@GetMapping("/dashboard")
	public String adminDashboard() {
		return "admin/dashboard";
	}
	
	@GetMapping("/readAllContacts")
	public String readAllContacts(Model model) {
		
		List<ContactForm> allContactsService=contactFormService.readAllContactsService();
		model.addAttribute("allcontacts",allContactsService);
		
		

//		model.addAttribute("allcontacts",contactFormService.readAllContactsService());
				
		return "admin/readallcontacts";
	}
	
	
	
	@GetMapping("deleteContact/{id}")
	public String deleteContact(@PathVariable int id,RedirectAttributes redirectAttributes) {
		contactFormService.deleteContactService(id);
		redirectAttributes.addFlashAttribute("message","Contact Deleted Succesfully");
		return "redirect:/admin/readAllContacts";
	}
	
	@GetMapping("/readAllBookings")
	public String readAllBookings(Model model) {
		List<BookingForm> allBookingsService=bookingFormService.readAllBookingsService();
		model.addAttribute("allBookings",allBookingsService);
				
		return "admin/readallbookings";
	}
	
	
	
	@GetMapping("deleteBooking/{id}")
	public String deleteBooking(@PathVariable int id,RedirectAttributes redirectAttributes) {
		bookingFormService.deleteBookingService(id);
		redirectAttributes.addFlashAttribute("message","Booking  Deleted Succesfully");
		return "redirect:/admin/readAllBookings";
	}
	
	
	
	
	
	

}
