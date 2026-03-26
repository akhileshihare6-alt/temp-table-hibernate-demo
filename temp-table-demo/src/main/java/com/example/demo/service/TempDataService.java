
package com.example.demo.service;
import com.example.demo.entity.TempData;
import com.example.demo.repository.TempDataRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class TempDataService {
    private final TempDataRepository repository;
    public TempDataService(TempDataRepository repository) { this.repository = repository; }
    public List<TempData> getAll() { return repository.findAll(); }
    public List<TempData> getLast30Days() {
        return repository.findLast30Days(LocalDateTime.now().minusDays(30));
    }
}
