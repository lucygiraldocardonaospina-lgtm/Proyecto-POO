package Persistencia;

import Servicios.Agencia;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Base64;
import java.util.LinkedList;

public class AlmacenamientoJSON {
    private static final int VERSION_FORMATO = 1;

    private final Path directorio;
    private final Path archivo;
    private final Gson gson;

    public AlmacenamientoJSON() {
        this(Paths.get("datos"));
    }

    public AlmacenamientoJSON(Path directorio) {
        this.directorio = directorio;
        this.archivo = directorio.resolve("agencia.json");
        this.gson = new GsonBuilder().setPrettyPrinting().create();
    }

    public void guardar(Agencia agencia) throws Exception {
        if (agencia == null) {
            throw new Exception("No se puede guardar una Agencia nula.");
        }
        Files.createDirectories(directorio);

        byte[] datosSerializados;
        try (ByteArrayOutputStream bytes = new ByteArrayOutputStream();
             ObjectOutputStream salida = new ObjectOutputStream(bytes)) {
            salida.writeObject(agencia);
            salida.flush();
            datosSerializados = bytes.toByteArray();
        }

        DocumentoJson documento = new DocumentoJson();
        documento.version = VERSION_FORMATO;
        documento.contenidoSerializado = Base64.getEncoder().encodeToString(datosSerializados);
        documento.resumen = crearResumen(agencia);
        Files.write(archivo, gson.toJson(documento).getBytes(StandardCharsets.UTF_8));
    }

    public Agencia cargar() throws Exception {
        String contenido = new String(Files.readAllBytes(archivo), StandardCharsets.UTF_8);
        DocumentoJson documento = gson.fromJson(contenido, DocumentoJson.class);
        if (documento == null || documento.version != VERSION_FORMATO
                || documento.contenidoSerializado == null || documento.contenidoSerializado.isEmpty()) {
            throw new Exception("El archivo JSON no tiene un formato de Agencia válido.");
        }

        byte[] datosSerializados = Base64.getDecoder().decode(documento.contenidoSerializado);
        try (ObjectInputStream entrada = new ObjectInputStream(new ByteArrayInputStream(datosSerializados))) {
            Object objeto = entrada.readObject();
            if (!(objeto instanceof Agencia)) {
                throw new Exception("El JSON no contiene una Agencia válida.");
            }
            return (Agencia) objeto;
        }
    }

    public boolean existe() {
        return Files.exists(archivo);
    }

    private ResumenJson crearResumen(Agencia agencia) {
        ResumenJson resumen = new ResumenJson();
        resumen.clientes = cantidad(agencia.getClientes());
        resumen.guias = cantidad(agencia.getGuias());
        resumen.municipios = cantidad(agencia.getMunicipios());
        resumen.hoteles = cantidad(agencia.getHoteles());
        resumen.habitaciones = cantidad(agencia.getHabitaciones());
        resumen.aerolineas = cantidad(agencia.getAerolineas());
        resumen.planes = cantidad(agencia.getPlanes());
        resumen.actividadesTuristicas = cantidad(agencia.getActividadesTuristicas());
        resumen.viajes = cantidad(agencia.getViajes());
        return resumen;
    }

    private int cantidad(LinkedList<?> elementos) {
        return elementos == null ? 0 : elementos.size();
    }

    private static class DocumentoJson {
        private int version;
        private String contenidoSerializado;
        private ResumenJson resumen;
    }

    private static class ResumenJson {
        private int clientes;
        private int guias;
        private int municipios;
        private int hoteles;
        private int habitaciones;
        private int aerolineas;
        private int planes;
        private int actividadesTuristicas;
        private int viajes;
    }
}
