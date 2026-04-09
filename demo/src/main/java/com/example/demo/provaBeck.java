package com.example.demo;

import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("prova")
@CrossOrigin


public class provaBeck {
    @GetMapping("/realizarCalculo")
    public Map<String, Object> realizarCalculo(@RequestParam double numero ) {

        double divisor = numero / 3;


    }




    }

