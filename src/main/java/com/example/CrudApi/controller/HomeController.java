package com.example.CrudApi.controller;

import com.example.CrudApi.models.Actor;
import com.example.CrudApi.service.ActorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;


@Controller
public class HomeController {
    @Autowired
    ActorService actorService;

    @GetMapping("/")
    public String home(Actor actor, Model model, RedirectAttributes redirectAttributes) {
    model.addAttribute("actor",actorService.findAll());
    return "Home";
    }

    @GetMapping("/add")
    public String add(Model model){
        model.addAttribute("actor", new Actor());
        return "Add";
    }
    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("actor") Actor actor, Model model, BindingResult bindingResult, RedirectAttributes redirectAttributes){
        try{
            System.out.println("Received actor: " + actor);
            if(bindingResult.hasErrors()){
                model.addAttribute("actor", actor);
                return "Add";
            }
            actorService.save(actor);
            redirectAttributes.addFlashAttribute("successMessage", "New Address saved !");
        }catch(Exception e){
            redirectAttributes.addFlashAttribute("errorMessage", "Something went wrong.");
        }
        return "redirect:/";
    }
}
