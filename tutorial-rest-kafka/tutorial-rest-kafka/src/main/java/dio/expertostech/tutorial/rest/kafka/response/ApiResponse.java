package dio.expertostech.tutorial.rest.kafka.response;

import java.time.LocalDateTime;

public record ApiResponse(
        String message,
        int status,
        LocalDateTime timestamp

) {

}
