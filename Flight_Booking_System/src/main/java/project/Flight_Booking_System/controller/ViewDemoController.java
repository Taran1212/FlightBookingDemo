package project.Flight_Booking_System.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * Serves Thymeleaf UI pages that showcase every REST API.
 * The pages themselves are simple HTML + JS; all actual API calls
 * are made from the browser via fetch() using JWT from localStorage.
 */
@Controller
@RequestMapping("/ui")
public class ViewDemoController {

    @GetMapping({"", "/"})
    public String dashboard() {
        return "index";
    }

    @GetMapping("/auth")
    public String auth() {
        return "auth";
    }

    @GetMapping("/flights")
    public String flights() {
        return "flights";
    }

    @GetMapping("/bookings")
    public String bookings() {
        return "bookings";
    }

    @GetMapping("/payment")
    public String payment() {
        return "payment";
    }
}
