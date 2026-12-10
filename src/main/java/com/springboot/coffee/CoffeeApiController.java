package com.springboot.coffee;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@ResponseBody
@RequestMapping("/api/v1/coffees")
public class CoffeeApiController {

    // GET /api/v1/coffees/info
    @GetMapping("/info")
    public Map<String, Object> getCoffeeInfo() {
        Map<String, Object> map = new HashMap<>();
        map.put("name", "콜드브루");
        map.put("price", 4000);
        return map;
    }
}
