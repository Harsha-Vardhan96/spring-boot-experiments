package com.example.captcha;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpSession;

@RestController
public class FormController {

  @PostMapping("/submit")
  public String submitForm(@RequestParam String captchaInput, HttpSession session) {
    
    String captcha = (String)session.getAttribute("captcha");
    
    if(captcha == null || !captcha.equalsIgnoreCase(captchaInput)) {
      return "<p style='color:red'>Captcha is Invalid</p>";
    }
    return "<p style='color:green'>Captcha is Valid</p>";
  }
}

