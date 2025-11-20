package com.app;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

public class ContactoRepositoryTest {

    private ContactoRepository repo;

    @BeforeEach
    void setUp() {
        repo = new ContactoRepository();
    }

    @Test
    void guardarContacto() {
        Contacto c = new Contacto(1, "Juan", "a@b.com", 20);
        repo.guardar(c);
        assertEquals(1, repo.buscarTodos().size());
    }

    @Test
    void buscarPorId() {
        Contacto c = new Contacto(1, "Ana", "x@y.com", 25);
        repo.guardar(c);

        assertTrue(repo.buscarPorId(1).isPresent());
        assertFalse(repo.buscarPorId(2).isPresent());
    }

    @Test
    void listarContactos() {
        repo.guardar(new Contacto(1, "A", "a@a.com", 10));
        repo.guardar(new Contacto(2, "B", "b@b.com", 20));

        List<Contacto> lista = repo.buscarTodos();
        assertEquals(2, lista.size());
    }

    @Test
    void eliminarContacto() {
        repo.guardar(new Contacto(1, "A", "a@a.com", 10));
        repo.eliminar(1);

        assertTrue(repo.buscarTodos().isEmpty());
    }
}

