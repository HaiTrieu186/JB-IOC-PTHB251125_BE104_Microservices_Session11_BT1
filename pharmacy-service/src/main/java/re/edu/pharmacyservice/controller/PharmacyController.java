package re.edu.pharmacyservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import re.edu.pharmacyservice.entity.Medicine;
import re.edu.pharmacyservice.service.PharmacyServiceImpl;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/v1/medicines")
public class PharmacyController {
    private final PharmacyServiceImpl pharmacyService;

    @GetMapping("/{id}")
    private ResponseEntity<?> getMedicineById(
            @PathVariable Long id
    ) {
        Medicine m = pharmacyService.getMedicineById(id);
        return ResponseEntity.ok().body(m);
    }
}
