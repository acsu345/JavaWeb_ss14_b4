package org.example.session14.controller;

import lombok.RequiredArgsConstructor;
import org.example.session14.repository.ITransferRepository;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
@RequestMapping
public class TransferController {

    private final ITransferRepository transferRepository;

    @GetMapping
    public String formBanking(){
        return "bank";
    }

    @PostMapping
    public String papaBank(
            @RequestParam(name = "senderId") Long senderId,
            @RequestParam(name = "receiverId")Long receiverId,
            @RequestParam(name = "amount") Double amount
    ){
        try {
            transferRepository.banking(senderId, receiverId, amount);
            return "redirect:/";
        } catch (Exception e) {
            return "bank";
        }
    }

}
