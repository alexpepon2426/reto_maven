package com.app;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ContactoRepository {
    private final List<Contacto> contactos = new ArrayList<>();

    public void guardar(Contacto c) {
        contactos.add(c);
    }

    public Optional<Contacto> buscarPorId(int id) {
        return contactos.stream().filter(c -> c.getId() == id).findFirst();
    }

    public List<Contacto> buscarTodos() {
        return new ArrayList<>(contactos);
    }

    public void eliminar(int id) {
        contactos.removeIf(c -> c.getId() == id);
    }
}

