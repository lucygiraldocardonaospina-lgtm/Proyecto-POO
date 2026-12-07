package Persistencia;

import Servicios.Agencia;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class AlmacenamientoBinario {
    private final Path directorio;
    private final Path archivo;

    public AlmacenamientoBinario() {
        this(Paths.get("datos"));
    }

    public AlmacenamientoBinario(Path directorio) {
        this.directorio = directorio;
        this.archivo = directorio.resolve("agencia.bin");
    }

    public void guardar(Agencia agencia) throws Exception {
        if (agencia == null) {
            throw new Exception("No se puede guardar una Agencia nula.");
        }
        Files.createDirectories(directorio);
        try (ObjectOutputStream salida = new ObjectOutputStream(Files.newOutputStream(archivo))) {
            salida.writeObject(agencia);
        }
    }

    public Agencia cargar() throws Exception {
        try (ObjectInputStream entrada = new ObjectInputStream(Files.newInputStream(archivo))) {
            Object objeto = entrada.readObject();
            if (!(objeto instanceof Agencia)) {
                throw new Exception("El archivo binario no contiene una Agencia válida.");
            }
            return (Agencia) objeto;
        }
    }

    public boolean existe() {
        return Files.exists(archivo);
    }
}
