package com.training.institute.controller;
import com.training.institute.service.InstituteService; import org.springframework.web.bind.annotation.*; import java.util.Map;
@RestController @RequestMapping("/api/dashboard")
public class DashboardController { private final InstituteService service; public DashboardController(InstituteService s){service=s;} @GetMapping("/summary") public Map<String,Object> summary(){return service.dashboard();} }
