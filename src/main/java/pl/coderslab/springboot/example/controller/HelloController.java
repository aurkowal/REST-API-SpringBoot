package pl.coderslab.springboot.example.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;


@Controller
public class HelloController {

    @Value("${coderslab.custom.property}")
    private String myCustomValue;

    @Value("${coderslab.course.name}")
    private String sampleProperty;

    @GetMapping("/")
    @ResponseBody
    public String home() {
        return "hello world !!!" + sampleProperty;
    }
}

