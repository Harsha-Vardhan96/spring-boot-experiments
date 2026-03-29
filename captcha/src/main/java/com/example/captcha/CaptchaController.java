package com.example.captcha;

import java.awt.image.BufferedImage;
import java.io.OutputStream;

import javax.imageio.ImageIO;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.google.code.kaptcha.impl.DefaultKaptcha;

import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@RestController
public class CaptchaController {
  
  @Autowired
  private DefaultKaptcha captchaProcedure;
  
  @GetMapping("/captcha")
  public void getCaptcha(HttpServletResponse res, HttpSession session) throws Exception{
    res.setContentType("image/jpeg");
    String text = captchaProcedure.createText();
    session.setAttribute("captcha", text);
    
    BufferedImage image = captchaProcedure.createImage(text);
    
    OutputStream out = res.getOutputStream();
    ImageIO.write(image, "jpg", out);
    
    out.flush();
    out.close();
  }

}
