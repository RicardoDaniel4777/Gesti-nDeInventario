package com.proyecto.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "administradores")
public class Administrador extends Usuario {

    @OneToMany(mappedBy = "administrador", fetch = FetchType.LAZY)
    private List<MovimientoStock> movimientos = new ArrayList<>();
}
