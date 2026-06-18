package com.example.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import ch.qos.logback.core.model.Model;

@Controller
public class BusController
{

	 @Autowired
	    private BusService busService;

	    @GetMapping("/search")
	    public String searchPage() {
	        return "search";
	    }

	    @PostMapping("/search")
	    public String searchBus(@RequestParam String source,
	                            @RequestParam String destination,
	                            Model model) {

	        List<Bus> buses =
	                busService.searchBus(source, destination);

	        model.addAttribute("buses", buses);

	        return "bus-list";
	    }
	}
