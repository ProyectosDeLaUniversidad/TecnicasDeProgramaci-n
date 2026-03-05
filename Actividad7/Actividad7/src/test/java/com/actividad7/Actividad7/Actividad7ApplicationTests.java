package com.actividad7.Actividad7;

import com.actividad7.Actividad7.dao.ClienteDao;
import com.actividad7.Actividad7.dao.PedidoDao;
import com.actividad7.Actividad7.dao.ProductoDao;
import com.actividad7.Actividad7.entidad.Cliente;
import com.actividad7.Actividad7.entidad.Pedido;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@Slf4j
@DataJpaTest
class EjercicioFuncionalApplicationTests {

    @Autowired
    private ClienteDao clienteDao;

    @Autowired
    private PedidoDao pedidoDao;

    @Autowired
    private ProductoDao productoDao;

    @Test
    @DisplayName("Obtener un mapa (map) de datos con el id del pedido y el número de productos del mismo")
    public void ejercicio1() {
        long startTime = System.currentTimeMillis();
        List<Pedido> result = pedidoDao.findAll();
        Map <Long, Integer> lista = result.stream().collect(Collectors.toMap((p-> p.getIdPedido()),(p-> p.getProductos().size())));
        long endTime = System.currentTimeMillis();

        log.info(String.format("Ejercicio de prueba - tiempo de ejecución: %1$d ms", (endTime - startTime)));
        log.info("Mapa: "+lista);
    }

    @Test
    @DisplayName("Generar un mapa (map) de datos con registros de pedidos agrupados por cliente")
    public void ejercicio2() {
        long startTime = System.currentTimeMillis();
        List<Pedido> result = pedidoDao.findAll();
        Map <Cliente, List<Pedido>> lista = result.stream().collect(Collectors.groupingBy(Pedido::getCliente));
        long endTime = System.currentTimeMillis();
        log.info(String.format("Ejercicio de prueba - tiempo de ejecución: %1$d ms", (endTime - startTime)));
        log.info("Mapa: "+lista);
    }
}


