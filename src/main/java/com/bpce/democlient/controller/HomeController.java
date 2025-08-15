package com.bpce.democlient.controller;

import com.bpce.democlient.service.AccountService;
import com.bpce.democlient.service.ClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final ClientService clientService;
    private final AccountService accountService;

    @Autowired
    public HomeController(ClientService clientService, AccountService accountService) {
        this.clientService = clientService;
        this.accountService = accountService;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("clientCount", clientService.findAllClients().size());
        model.addAttribute("accountCount", accountService.findAllAccounts().size());
        model.addAttribute("content", "index :: content");
        model.addAttribute("title", "Home - Bank Account Management");
        return "layout";
    }
}
