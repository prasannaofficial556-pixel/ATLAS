package com.example.Atlas.controller;

import com.example.Atlas.entity.GiveEntity;
import com.example.Atlas.service.GiveService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller

public class GiveController {

    @Autowired
    private GiveService giveService;


    @GetMapping("/give")
    public String showGivePage(Model model) {
        List<GiveEntity> allGives = giveService.getAllGives();
        model.addAttribute("gives", allGives);
        return "give"; // matches give.html
    }



    @PostMapping("/give/add")
    public String addEntry(@ModelAttribute GiveEntity giveEntity) {
        giveService.saveGive(giveEntity);
        return "redirect:/give";
    }

    @PostMapping("/give/delete/{id}")
    public String deleteEntry(@PathVariable String id) {
        giveService.delete(id);
        return "redirect:/give";
    }

    @PostMapping("/postt")
    public GiveEntity addGive(@RequestBody GiveEntity give) {
        return giveService.saveGive(give);
    }
}
