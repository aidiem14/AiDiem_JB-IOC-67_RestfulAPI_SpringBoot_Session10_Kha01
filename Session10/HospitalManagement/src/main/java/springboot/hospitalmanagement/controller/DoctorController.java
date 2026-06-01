package springboot.hospitalmanagement.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import springboot.hospitalmanagement.model.dto.request.DoctorRequest;
import springboot.hospitalmanagement.model.dto.response.DoctorResponse;
import springboot.hospitalmanagement.service.DoctorService;

import java.util.List;

@RestController
@RequestMapping("/api/v1/doctors") // Danh từ số nhiều, có tiền tố phiên bản v1
public class DoctorController {
    @Autowired
    private DoctorService doctorService;

    //Lấy danh sách toàn bộ bác sĩ
    @GetMapping
    public ResponseEntity<List<DoctorResponse>> getAllDoctors() {
        return ResponseEntity.ok(doctorService.getAllDoctors());
    }

    //Lấy chi tiết bác sĩ theo ID
    @GetMapping("/{id}")
    public ResponseEntity<DoctorResponse> getDoctorById(@PathVariable Long id) {
        return ResponseEntity.ok(doctorService.getDoctorById(id));
    }

    //Thêm mới một bác sĩ
    @PostMapping
    public ResponseEntity<DoctorResponse> createDoctor(@RequestBody DoctorRequest request) {
        DoctorResponse response = doctorService.createDoctor(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED); // Trả về 201 Created
    }

    //Cập nhật thông tin bác sĩ
    @PutMapping("/{id}")
    public ResponseEntity<DoctorResponse> updateDoctor(@PathVariable Long id, @RequestBody DoctorRequest request) {
        return ResponseEntity.ok(doctorService.updateDoctor(id, request));
    }

    //Xóa bác sĩ khỏi hệ thống
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteDoctor(@PathVariable Long id) {
        doctorService.deleteDoctor(id);
        return ResponseEntity.ok("Xóa thành công bác sĩ có ID: " + id);
    }
}
