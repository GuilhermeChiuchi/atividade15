package com.seufrontend.produtos_frontend.controller;

import org.springframework.web.bind.annotation.GetMapping;

public class HomeController {
 @GetMapping("/")
 public String home() {
 return "forward:/index.html";

 }
}