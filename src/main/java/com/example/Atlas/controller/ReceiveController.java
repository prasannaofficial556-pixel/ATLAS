package com.example.Atlas.controller;

import com.example.Atlas.entity.ReceiveEntity;
import com.example.Atlas.service.ReceiveService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class ReceiveController {

    @Autowired
    private ReceiveService receiveService;

    @GetMapping("/receive")
    public String gett(Model model){
    List<ReceiveEntity> allreceive=receiveService.getdetails();
    model.addAttribute("receives",allreceive);
    model.addAttribute("receive", new ReceiveEntity());
        return "receive";
    }
    @PostMapping("/receive/add")
    public String postt(@ModelAttribute ReceiveEntity receiveEntity){
        receiveService.savedetails(receiveEntity);
        return "redirect:/receive";
    }
    @PostMapping("/receive/delete/{id}")
    public String deletee(@PathVariable String id){
        receiveService.deletedetails(id);
        return "redirect:/receive";
    }
}
