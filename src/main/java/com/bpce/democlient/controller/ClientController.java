package com.bpce.democlient.controller;

import com.bpce.democlient.model.Client;
import com.bpce.democlient.service.AccountService;
import com.bpce.democlient.service.ClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/clients")
public class ClientController {

    private final ClientService clientService;
    private final AccountService accountService;

    @Autowired
    public ClientController(ClientService clientService, AccountService accountService) {
        this.clientService = clientService;
        this.accountService = accountService;
    }

    @GetMapping
    public String listClients(Model model) {
        model.addAttribute("clients", clientService.findAllClients());
        model.addAttribute("client", new Client());
        model.addAttribute("content", "clients/list :: content");
        model.addAttribute("title", "Clients - Bank Account Management");
        return "layout";
    }

    @GetMapping("/{id}")
    public String viewClient(@PathVariable Long id, Model model) {
        clientService.findClientById(id).ifPresent(client -> {
            model.addAttribute("client", client);
            model.addAttribute("accounts", accountService.findAccountsByClientId(id));
            model.addAttribute("title", "Client: " + client.getNom() + " - Bank Account Management");
        });
        model.addAttribute("content", "clients/view :: content");
        return "layout";
    }

    @GetMapping("/new")
    public String newClientForm(Model model) {
        model.addAttribute("client", new Client());
        model.addAttribute("content", "clients/form :: content");
        model.addAttribute("title", "New Client - Bank Account Management");
        return "layout";
    }

    @GetMapping("/{id}/edit")
    public String editClientForm(@PathVariable Long id, Model model) {
        clientService.findClientById(id).ifPresent(client -> {
            model.addAttribute("client", client);
            model.addAttribute("title", "Edit Client: " + client.getNom() + " - Bank Account Management");
        });
        model.addAttribute("content", "clients/form :: content");
        return "layout";
    }

    @PostMapping
    public String saveClient(@ModelAttribute Client client, RedirectAttributes redirectAttributes) {
        clientService.saveClient(client);
        redirectAttributes.addFlashAttribute("message", "Client saved successfully!");
        return "redirect:/clients";
    }

    @GetMapping("/{id}/delete")
    public String deleteClient(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        clientService.deleteClient(id);
        redirectAttributes.addFlashAttribute("message", "Client deleted successfully!");
        return "redirect:/clients";
    }
}
