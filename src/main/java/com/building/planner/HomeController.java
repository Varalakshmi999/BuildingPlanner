package com.building.planner;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @PostMapping("/plan")
    public String plan(@RequestParam double length,
                       @RequestParam double width,
                       @RequestParam int bhk,
                       @RequestParam int floors,
                       @RequestParam double quality,
                       @RequestParam String facing,
                       @RequestParam int loanYears,
                       Model model) {

        double area = length * width * floors;
        double totalCost = area * quality;

        model.addAttribute("length", length);
        model.addAttribute("width", width);
        model.addAttribute("bhk", bhk);
        model.addAttribute("floors", floors);
        model.addAttribute("area", area);
        model.addAttribute("totalCost", totalCost);
        model.addAttribute("cement", Math.round(area * 0.4));
        model.addAttribute("steel", Math.round(area * 4));
        model.addAttribute("bricks", Math.round(area * 8));
        String tip;
        if (facing.equals("East")) {
            tip = "Kitchen South-East lo pettandi, morning sunlight vastundi.";
        } else if (facing.equals("West")) {
            tip = "Bedroom West side pettandi, evening heat thagguthundi.";
        } else if (facing.equals("North")) {
            tip = "Living Room North side pettandi, Vastu ki manchidi.";
        } else {
            tip = "Main Door South side unte, door peddaga pettandi.";
        }
        model.addAttribute("facing", facing);
        model.addAttribute("tip", tip);
        double loanAmount = totalCost * 0.8;
        double monthlyRate = 8.5 / 12 / 100;
        int months = loanYears * 12;
        double emi = loanAmount * monthlyRate * Math.pow(1 + monthlyRate, months)
                / (Math.pow(1 + monthlyRate, months) - 1);

        model.addAttribute("loanAmount", Math.round(loanAmount));
        model.addAttribute("loanYears", loanYears);
        model.addAttribute("emi", Math.round(emi));

        return "result";
    }
}