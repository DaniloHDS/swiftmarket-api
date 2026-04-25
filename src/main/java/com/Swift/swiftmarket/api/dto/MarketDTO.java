package com.Swift.swiftmarket.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.hibernate.validator.constraints.br.CNPJ;

public record MarketDTO(
        @NotBlank
        String nameFantasy,

        @NotBlank
        @CNPJ
        String cnpj,

        @NotBlank
        String address,

        @NotBlank
        String telephone,

        @NotNull
        Boolean active
) {}
