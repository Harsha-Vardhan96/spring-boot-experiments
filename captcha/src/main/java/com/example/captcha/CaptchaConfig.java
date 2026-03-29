package com.example.captcha;
import java.util.Properties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.google.code.kaptcha.impl.DefaultKaptcha;
import com.google.code.kaptcha.util.Config;


@Configuration
public class CaptchaConfig {
    @Bean
    DefaultKaptcha captchaProcedure() {
    
    DefaultKaptcha captcha = new DefaultKaptcha();
    Properties props = new Properties();
    props.put("kaptcha.border", "no");
    props.put("kaptcha.textproducer.char.length", "5");
    props.put("kaptcha.textproducer.font.size", "40");
    props.put("kaptcha.image.height", "50");
    props.put("kaptcha.image.width", "150");
    
    Config config = new Config(props);
    
    captcha.setConfig(config);
    
    return captcha;
  }

}

