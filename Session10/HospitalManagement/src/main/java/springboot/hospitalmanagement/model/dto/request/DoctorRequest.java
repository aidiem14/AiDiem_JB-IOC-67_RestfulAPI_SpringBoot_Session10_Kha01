package springboot.hospitalmanagement.model.dto.request;

import lombok.Builder;
import lombok.Data;

@Data

public class DoctorRequest {
    private String name;
    private String specialty;
    private Integer experienceYears;
}
