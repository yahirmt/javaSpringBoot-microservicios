package com.codigoprueba.empleadoservice.init;

import com.codigoprueba.empleadoservice.entity.Empleado;
import com.codigoprueba.empleadoservice.repository.EmpleadoRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class LoadDatabase {
    private static final Logger log = LoggerFactory.getLogger(LoadDatabase.class);

    @Bean
    CommandLineRunner initDatabase(EmpleadoRepository empleadoRepository) {
        return args -> {
            Empleado empleado1 = new Empleado("Javier", "Hernandez", "DEV");
            Empleado empleado2 = new Empleado("Javier2", "Hernandez2", "DEV2");
            Empleado empleado3 = new Empleado("Javier3", "Hernandez3", "DEV3");

            log.info("Iniciando el registro de empleados {}",empleadoRepository.save(empleado1));
            log.info("Iniciando el registro de empleados {}",empleadoRepository.save(empleado2));
            log.info("Iniciando el registro de empleados {}",empleadoRepository.save(empleado3));
        };
    }

}
