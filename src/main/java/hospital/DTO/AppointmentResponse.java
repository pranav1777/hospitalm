package hospital.DTO;

import lombok.Data;
import java.util.List;

@Data
public class AppointmentResponse {

    private String doctorName;
    private String specialization;
    private List<String> availableSlots;
}
