package com_To_Do_List.DTO;

import jakarta.validation.constraints.NotNull;

public interface IUsuarioDto {
    Long getId();
    @NotNull
    String getEmail();
    String getPassword();
}