package com.springboot.order;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/v1/orders")
public class OrderController {

    @PostMapping
    public String postOrder(@RequestParam("memberId") long memberId,
                            @RequestParam("coffeeId") long coffeeId,
                            Model model) {
        System.out.println("# memberId: " + memberId);
        System.out.println("# coffeeId: " + coffeeId);
        model.addAttribute("memberId", memberId);
        model.addAttribute("coffeeId", coffeeId);
        return "orderResult";
    }

    @GetMapping("/{order-id}")
    public String getOrder(@PathVariable("order-id") long orderId, Model model) {
        System.out.println("# orderId: " + orderId);
        model.addAttribute("orderId", orderId);
        return "orderDetail";
    }

    @GetMapping
    public String getOrders() {
        System.out.println("# get Orders");
        return "orderList";
    }
}
