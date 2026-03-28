package com.gfl.logistics.controller;

import com.gfl.logistics.model.contact;
import com.gfl.logistics.model.quote;
import com.gfl.logistics.repository.quoteRepository;
import com.gfl.logistics.service.emailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class quoteController {

    @Autowired
    private emailService emailService;

    @Autowired
    private quoteRepository quoteRepository;

    @PostMapping("/submitQuote")
    public String submitQuote(quote quote) {

        System.out.println("===== NEW QUOTE RECEIVED =====");

        quoteRepository.save(quote);

        emailService.sendQuoteEmail(quote);
        emailService.sendCustomerConfirmation(quote);

        // ✅ THIS WILL NOW WORK
        return "redirect:/thankyou.html?name=" + quote.getName();
    }

    @PostMapping("/contact")
    public String submitContact(contact contact) {

        emailService.sendContactEmail(contact);

        return "redirect:/contact-thankyou.html?name=" + contact.getName();
    }
}