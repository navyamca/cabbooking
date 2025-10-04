package com.bookingCab.service;

import java.util.List;

import com.bookingCab.model.BookingForm;
//import com.bookingCab.model.ContactForm;

public interface BookingFormService {
	public BookingForm saveBookingFormService(BookingForm bookingForm);
	
	public List<BookingForm> readAllBookingsService();
	public void deleteBookingService(int id);
}




	