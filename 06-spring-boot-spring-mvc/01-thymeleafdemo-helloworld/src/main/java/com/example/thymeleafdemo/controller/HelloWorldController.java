package com.example.thymeleafdemo.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HelloWorldController {

    // new a controller method to show initial HTML form

    @GetMapping("/showForm")
    public String showForm(){
        return "helloworld-form";
    }


    @RequestMapping("/processForm")
    public String processForm(){
        return  "helloworld";
    }

    // need a controller method to read form data and
    // add data to the model

    @GetMapping("/processFormVersionTwo")
    public String letsShoutDude(HttpServletRequest request,
                                Model model){

        String theName = request.getParameter("studentName");

        theName = theName.toUpperCase();

        var result = "Yo! " + theName;

        model.addAttribute("message", result);

        return "helloworld";
    }

    @RequestMapping("/processFormVersionThree")
    public String processFormVersionThree(
            @RequestParam("studentName") String theName,
                                Model model
    ){

        theName = theName.toUpperCase();

        var result = "Hey my friend! " + theName;

        model.addAttribute("message", result);

        return "helloworld";
    }
}
