package com.bookingCab.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.bookingCab.model.BookingForm;
import com.bookingCab.model.ContactForm;
import com.bookingCab.service.BookingFormService;
import com.bookingCab.service.ContactFormService;
import com.bookingCab.service.FareCalculationService;
import com.bookingCab.service.NominatimGeocodingService;
//import com.bookingCab.service.ContactFormServiceImpl;
import com.bookingCab.service.OsrmDistanceService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;


@Controller

public class MyController {
	
	@Autowired
	private OsrmDistanceService osrmDistanceService;

	@Autowired
	private NominatimGeocodingService geocodingService;

	@Autowired
	private FareCalculationService fareCalculationService;

	private ContactFormService contactFormService;
	private BookingFormService bookingFormService;

	@Autowired
	public void setContactFormService(ContactFormService contactFormService) {
		this.contactFormService = contactFormService;
	}
	
	@Autowired
	public void setBookingFormService(BookingFormService bookingFormService) {
		this.bookingFormService = bookingFormService;
	}
	
	@GetMapping("/calculateFareByAddress")
	@ResponseBody
	public double calculateFareByAddress(
	        @RequestParam String cabType,
	        @RequestParam String originAddress,
	        @RequestParam String destinationAddress,
	        @RequestParam(defaultValue = "1.0") double surgeMultiplier
	) throws Exception {

	    // 1. Convert addresses to coordinates
	    var originCoords = geocodingService.geocode(originAddress);
	    var destCoords = geocodingService.geocode(destinationAddress);

	    // 2. Get driving distance & duration from OSRM
	    double[] distDur = osrmDistanceService.getDistanceDuration(
	            originCoords.lat, originCoords.lon,
	            destCoords.lat, destCoords.lon
	    );

	    // 3. Calculate fare
	    double fare = fareCalculationService.calculateFare(
	            cabType, distDur[0], distDur[1], surgeMultiplier
	    );

	    return fare; // returned as JSON number
	}


	

	@GetMapping(path= {"/","/index","/home"})
	public String welcomeView(Model model, HttpServletRequest request) {
	    model.addAttribute("mycurrentpage", request.getRequestURI());
	    model.addAttribute("bookingForm", new BookingForm()); 
	    return "index";
	}
	

	@GetMapping("/about")
	public String aboutView(Model model, HttpServletRequest request) {
	    model.addAttribute("mycurrentpage", request.getRequestURI());
	    return "about";
	}
	
	@GetMapping("/cars")
	public String carsView(Model model, HttpServletRequest request) {
	    model.addAttribute("mycurrentpage", request.getRequestURI());
	    return "cars";
	}
	
	@GetMapping("/services")
	public String servicesView(Model model, HttpServletRequest request) {
	    model.addAttribute("mycurrentpage", request.getRequestURI());
	    return "services";
	}
	
	@GetMapping("/contacts")
	public String contactsView(Model model, HttpServletRequest request) {
	    model.addAttribute("mycurrentpage", request.getRequestURI());
	    model.addAttribute("contactForm",new ContactForm());
	    return "/contacts";
	}
	
	
	@PostMapping("contactform")
	public String contactForm(@Valid @ModelAttribute("contactForm")  ContactForm contactForm, 
			BindingResult bindingResult,Model m,RedirectAttributes redirectAttributes) {
		
		if(bindingResult.hasErrors()) {
			m.addAttribute("bindingResult", bindingResult);
			return "contacts";
		}
		
		ContactForm saveContactFormService  =contactFormService.saveContactFormService(contactForm);
		if(saveContactFormService!=null) {
			
			redirectAttributes.addFlashAttribute("message","message sent succesfully");
		}
		else {
			redirectAttributes.addFlashAttribute("message","something went wrong");
		}
		
		System.out.println(contactForm);
		return "redirect:/contacts";
	}
	
	
	@PostMapping("bookingform")
	public String bookingForm(@Valid @ModelAttribute("bookingForm") BookingForm bookingForm, 
	                          BindingResult bindingResult, Model model, RedirectAttributes redirectAttributes) {

	    if (bindingResult.hasErrors()) {
	        model.addAttribute("bindingResult", bindingResult);

	        return "index"; // return same page with errors
	    }

	    // Process booking form here (save to DB, send email, etc.)

	    
	    //Service
	    BookingForm saveBookingFormService=bookingFormService.saveBookingFormService(bookingForm);
	    if(saveBookingFormService!=null) {
			
			redirectAttributes.addFlashAttribute("message","booking done succesfully");
		}
		else {
			redirectAttributes.addFlashAttribute("message","something went wrong");
		}
		
	    
	    
	    return "redirect:/index";
	}

	

}

	
	






















	
	
	
	
	
	
	
	

