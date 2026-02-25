package com.project.messenger.controller;

import com.project.messenger.dto.MessageForm;
import com.project.messenger.service.MessageService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@AllArgsConstructor
@RequestMapping("/")
public class ViewController {

    private final MessageService messageService;

    @GetMapping
    public String showPublicView(){

        return "public-view";
    }

    @GetMapping("/main")
    public String showForm(Model model) {
        model.addAttribute("msg", new MessageForm());
        return "main-view";
    }

    @PostMapping("/main")
    public String processForm(@Valid @ModelAttribute("msg") MessageForm form,
                              BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "main-view";
        }
        messageService.sendMessage(form);
        return "redirect:/main";
    }
}