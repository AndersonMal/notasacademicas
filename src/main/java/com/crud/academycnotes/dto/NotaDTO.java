package com.crud.academycnotes.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class NotaDTO {

    @NotNull(message = "El valor es obligatorio")
    @Min(value = 0, message = "Mínimo 0")
    @Max(value = 5, message = "Máximo 5")
    private Double valor;
    private Long alumnoId;
    private Long materiaId;

}
