package com.bpce.democlient.controller;

import com.bpce.democlient.model.Account;
import com.bpce.democlient.service.AccountService;
import com.bpce.democlient.service.ClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/accounts")
public class AccountController {

    private final AccountService accountService;
    private final ClientService clientService;

    @Autowired
    public AccountController(AccountService accountService, ClientService clientService) {
        this.accountService = accountService;
        this.clientService = clientService;
    }

    @GetMapping
    public String listAccounts(Model model) {
        model.addAttribute("accounts", accountService.findAllAccounts());
        model.addAttribute("content", "accounts/list :: content");
        model.addAttribute("title", "Accounts - Bank Account Management");
        return "layout";
    }

    @GetMapping("/{id}")
    public String viewAccount(@PathVariable Long id, Model model) {
        accountService.findAccountById(id).ifPresent(account -> {
            model.addAttribute("account", account);
            model.addAttribute("title", "Account: " + account.getLibelle() + " - Bank Account Management");
        });
        model.addAttribute("content", "accounts/view :: content");
        return "layout";
    }

    @GetMapping("/new")
    public String newAccountForm(Model model) {
        model.addAttribute("account", new Account());
        model.addAttribute("clients", clientService.findAllClients());
        model.addAttribute("content", "accounts/form :: content");
        model.addAttribute("title", "New Account - Bank Account Management");
        return "layout";
    }

    @GetMapping("/{id}/edit")
    public String editAccountForm(@PathVariable Long id, Model model) {
        accountService.findAccountById(id).ifPresent(account -> {
            model.addAttribute("account", account);
            model.addAttribute("title", "Edit Account: " + account.getLibelle() + " - Bank Account Management");
        });
        model.addAttribute("clients", clientService.findAllClients());
        model.addAttribute("content", "accounts/form :: content");
        return "layout";
    }

    @PostMapping
    public String saveAccount(@ModelAttribute Account account, RedirectAttributes redirectAttributes) {
        accountService.saveAccount(account);
        redirectAttributes.addFlashAttribute("message", "Account saved successfully!");
        return "redirect:/accounts";
    }

    @GetMapping("/{id}/delete")
    public String deleteAccount(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        accountService.deleteAccount(id);
        redirectAttributes.addFlashAttribute("message", "Account deleted successfully!");
        return "redirect:/accounts";
    }

    @GetMapping("/client/{clientId}")
    public String listAccountsByClient(@PathVariable Long clientId, Model model) {
        model.addAttribute("accounts", accountService.findAccountsByClientId(clientId));
        clientService.findClientById(clientId).ifPresent(client -> {
            model.addAttribute("client", client);
            model.addAttribute("title", "Accounts for Client: " + client.getNom() + " - Bank Account Management");
        });
        model.addAttribute("content", "accounts/list-by-client :: content");
        return "layout";
    }
}
