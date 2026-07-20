package com.example.Atlas.controller;

import com.example.Atlas.entity.ReceiveEntity;
import com.example.Atlas.entity.TSEntity;
import com.example.Atlas.service.TSService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

public class TSController {

    @Autowired
    private TSService tsService;

    @GetMapping("/TotalSale")
    public String gett(Model model){
        List<TSEntity> allreceive=tsService.getDetails();
        model.addAttribute("TotalSales",allreceive);
        model.addAttribute("TotalSale", new TSEntity());
        return "TotalSale";
    }
}
