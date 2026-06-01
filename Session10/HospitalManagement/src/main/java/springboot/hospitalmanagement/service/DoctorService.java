package springboot.hospitalmanagement.service;

import springboot.hospitalmanagement.model.dto.request.DoctorRequest;
import springboot.hospitalmanagement.model.dto.response.DoctorResponse;

import java.util.List;

public interface DoctorService {
    List<DoctorResponse> getAllDoctors();
    DoctorResponse getDoctorById(Long id);
    DoctorResponse createDoctor(DoctorRequest request);
    DoctorResponse updateDoctor(Long id, DoctorRequest request);
    void deleteDoctor(Long id);
}
