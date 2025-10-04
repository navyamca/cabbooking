package com.bookingCab.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bookingCab.dao.BookingFormCrud;
import com.bookingCab.model.BookingForm;
//import com.bookingCab.model.ContactForm;

@Service
public class BookingFormServiceImpl implements BookingFormService {

	private BookingFormCrud bookingFormCrud;
	
	@Autowired
	public void setBookingFormCrud(BookingFormCrud bookingFormCrud) {
		this.bookingFormCrud = bookingFormCrud;
	}



	@Override
	public BookingForm saveBookingFormService(BookingForm bookingForm) {
		// TODO Auto-generated method stub
		
		return bookingFormCrud.save(bookingForm);
		
	}
	
	@Override
	public List<BookingForm> readAllBookingsService(){
		return bookingFormCrud.findAll();
	}
	
	
	@Override
	public void deleteBookingService(int id) {
		bookingFormCrud.deleteById(id);
		
	}

}
