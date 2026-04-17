package com.vcube.sappacurate05.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class MyController {
	@GetMapping("/")
String hello() {
	return "hello";
}
}
