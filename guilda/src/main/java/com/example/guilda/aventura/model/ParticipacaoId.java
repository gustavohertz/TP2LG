package com.example.guilda.aventura.model;

import jakarta.persistence.Embeddable;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

@Embeddable
@EqualsAndHashCode
public class ParticipacaoId implements Serializable {
    private Long missaoId;
    private Long aventureiroId;
}
