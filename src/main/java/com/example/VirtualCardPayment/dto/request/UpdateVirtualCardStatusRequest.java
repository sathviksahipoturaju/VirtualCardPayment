package com.example.VirtualCardPayment.dto.request;

import com.example.VirtualCardPayment.enums.VirtualCardStatus;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UpdateVirtualCardStatusRequest {

    @NotNull(message = "Status is required")
    private VirtualCardStatus status;
}
