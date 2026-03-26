
package com.example.demo.repository;
import com.example.demo.entity.TempData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.time.LocalDateTime;
import java.util.List;

public interface TempDataRepository extends JpaRepository<TempData, Integer> {
    @Query("SELECT t FROM TempData t WHERE t.dataDate >= :dateLimit")
    List<TempData> findLast30Days(LocalDateTime dateLimit);
}
