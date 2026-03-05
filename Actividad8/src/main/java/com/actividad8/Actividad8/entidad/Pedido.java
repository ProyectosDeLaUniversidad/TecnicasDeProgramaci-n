package com.actividad8.Actividad8.entidad;

import lombok.*;

import javax.persistence.*;
import java.time.LocalDate;
import java.util.Set;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "productoPedido")
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idPedido;

    @Column(name="pedidoFecha")
    private LocalDate pedidoFecha;

    @Column(name="entregaFecha")
    private LocalDate entregaFecha;

    private String estado;

    @ManyToOne
    @JoinColumn(name = "clienteId")
    private Cliente cliente;

    @ManyToMany
    @JoinTable(
            name = "pedido_productoRelacion",
            joinColumns = { @JoinColumn(name = "idPedido") },
            inverseJoinColumns = { @JoinColumn(name = "idProducto") }
    )
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    Set<Producto> productos;
}

