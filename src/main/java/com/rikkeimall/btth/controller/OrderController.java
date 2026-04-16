package com.rikkeimall.btth.controller;

import com.rikkeimall.btth.model.dto.OrderDto;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.bind.support.SessionStatus;

@Controller
@RequestMapping("/order")
@SessionAttributes("order")
public class OrderController {

    @ModelAttribute("order")
    public OrderDto initOrder() {
        return new OrderDto();
    }

    @GetMapping("/step1")
    public String step1(@ModelAttribute("order") OrderDto order) {
        return "step1";
    }

    @PostMapping("/step1")
    public String saveAddress(@ModelAttribute("order") OrderDto order,
                              @RequestParam("address") String address) {
        order.setAddress(address);
        return "redirect:/order/step2";
    }

    @GetMapping("/step2")
    public String step2(@ModelAttribute("order") OrderDto order) {
        return "step2";
    }

    @PostMapping("/step2")
    public String saveVoucher(@ModelAttribute("order") OrderDto order,
                              @RequestParam("voucherCode") String voucherCode) {
        order.setVoucherCode(voucherCode);
        return "redirect:/order/step3";
    }

    @GetMapping("/step3")
    public String step3(@ModelAttribute("order") OrderDto order, Model model) {
        model.addAttribute("order", order);
        return "step3";
    }

    @PostMapping("/checkout")
    public String checkout(@ModelAttribute("order") OrderDto order,
                           @RequestParam("paymentMethod") String paymentMethod,
                           SessionStatus sessionStatus) {
        order.setPaymentMethod(paymentMethod);
        sessionStatus.setComplete();
        return "redirect:/?checkoutSuccess=true";
    }
}


