package com.khandeshvivah.backend.controller;
import org.springframework.web.bind.annotation.*;
@RestController
public class HomeController {
 @GetMapping("/") public String h(){ return "Backend Running"; }
}