
package com.example.demo.controller;
import com.example.demo.entity.TempData;
import com.example.demo.service.TempDataService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/temp")
public class TempDataController {
    private final TempDataService service;
    public TempDataController(TempDataService service) { this.service = service; }

    @GetMapping("/all")
    public List<TempData> getAll() { return service.getAll(); }

    @GetMapping("/last30days")
    public List<TempData> getLast30() { return service.getLast30Days(); }
}
