package com.timeea.CafeCluj.cafe;

import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/cafes")
public class CafeController {

    private final CafeService cafeService;

    public CafeController(CafeService cafeService) {
        this.cafeService = cafeService;
    }

    @GetMapping
    public List<Cafe> getCafes(@RequestParam(defaultValue = "false") boolean wifi,
                               @RequestParam(defaultValue = "false") boolean sockets,
                               @RequestParam(required = false) BigDecimal maxPrice,
                               @RequestParam(required = false) Integer minQuietness,
                               @RequestParam(required = false) List<String> tags){
        return cafeService.findCafes(wifi, sockets, maxPrice, minQuietness, tags);
    }

    @GetMapping("/{id}")
    public Cafe getCafe(@PathVariable Long id) {
        return cafeService.findCafe(id);
    }
}