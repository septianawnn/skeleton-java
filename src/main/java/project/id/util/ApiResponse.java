package project.id.util;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author pi
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponse<T extends Object>{
    private String code;
    private String message;
    private T data;
}
