package com.actividad8.Actividad8;

import com.actividad8.Actividad8.dao.ClienteDao;
import com.actividad8.Actividad8.dao.PedidoDao;
import com.actividad8.Actividad8.dao.ProductoDao;
import com.actividad8.Actividad8.entidad.Pedido;
import com.actividad8.Actividad8.entidad.Producto;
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
class Actividad8ApplicationTests {

	@Autowired
	private ClienteDao clienteDao;

	@Autowired
	private PedidoDao pedidoDao;

	@Autowired
	private ProductoDao productoDao;


	@Test
	@DisplayName("Obtener los 5 pedidos más recientes")
	public void ejercicio1() {
		long startTime = System.currentTimeMillis();
		List<Pedido> result = pedidoDao.findAll().stream()
				.sorted(Comparator.comparing(Pedido::getPedidoFecha).reversed()).limit(5)
				.collect(Collectors.toList());
		long endTime = System.currentTimeMillis();

		log.info(String.format("Ejercicio de prueba - tiempo de ejecución: %1$d ms", (endTime - startTime)));
		result.forEach(p -> log.info(p.toString()));
	}

	@Test
	@DisplayName("Obtener una lista de productos con categoría = \"Juguetes\" y luego aplicar el 15% de descuento")
	public void ejercicio2() {
		long startTime = System.currentTimeMillis();
		Double porcentaje = 0.15;
		List<Producto> result = productoDao.findAll().stream()
				.filter(p -> p.getCategoria().equalsIgnoreCase("Juguetes"))
				.collect(Collectors.toList());
		result.stream().forEach(s -> s.setPrecio(s.getPrecio()-(s.getPrecio()*porcentaje)));
		long endTime = System.currentTimeMillis();

		log.info(String.format("Ejercicio de prueba - tiempo de ejecución: %1$d ms", (endTime-startTime)));
		result.forEach(p -> log.info(p.toString()));
	}


	@Test
	@DisplayName("Obtener una lista de pedidos con productos pertenecientes a la categoría = \"Bebé\"")
	public void ejercicio3() {
		long startTime = System.currentTimeMillis();
		List<Pedido> result =  pedidoDao.findAll().stream()
				.filter(p -> p.getProductos().stream().anyMatch(s -> s.getCategoria().equalsIgnoreCase("Bebé")))
				.collect(Collectors.toList());
		long endTime = System.currentTimeMillis();

		log.info(String.format("Ejercicio de prueba - tiempo de ejecución: %1$d ms", (endTime - startTime)));
		result.forEach(p -> log.info(p.toString()));
	}

	@Test
	@DisplayName("Obtener una lista de productos pertenecientes a la categoría \"Libros\" con precio > 100")
	public void ejercicio4() {
		long startTime = System.currentTimeMillis();
		List<Producto> result = productoDao.findAll()
				.stream().filter(p -> p.getCategoria().equalsIgnoreCase("Libros"))
				.filter(p -> p.getPrecio()>100 ).collect(Collectors.toList());
		long endTime = System.currentTimeMillis();

		log.info(String.format("Ejercicio de prueba - tiempo de ejecución: %1$d ms", (endTime - startTime)));
		result.forEach(p -> log.info(p.toString()));
	}
}

