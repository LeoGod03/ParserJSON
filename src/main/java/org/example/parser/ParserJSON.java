package org.example.parser;
import jakarta.json.*;
import org.example.Main;
import org.example.modelo.Direccion;
import org.example.modelo.Empleado;
import org.example.modelo.Telefono;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class ParserJSON {
    JsonReader reader = Json.createReader(Main.class.getResourceAsStream("/nuevo.json"));
    JsonStructure structure;

    public ParserJSON() {
        structure = reader.read();
    }

    public List<Empleado> obtenerEmpleados() {
        List<Empleado> listaDeEmpleados = new ArrayList<>();

        if (structure == null || !structure.asJsonObject().containsKey("empleados")) {
            return listaDeEmpleados;
        }

        JsonArray empleadosArray = structure.asJsonObject().getJsonArray("empleados");

        for (JsonValue valorEmpleado : empleadosArray) {
            JsonObject empleadoJson = valorEmpleado.asJsonObject();

            UUID id = UUID.fromString(empleadoJson.getString("id"));

            String nombre = empleadoJson.getString("firstName");
            String apellido = empleadoJson.getString("lastName");
            int edad = empleadoJson.getInt("age");
            Direccion dir = obtenerDir(empleadoJson.getJsonObject("address"));
            List<Telefono> tels = obtenerTelefonos(empleadoJson.getJsonArray("phoneNumbers"));

            Empleado emp = new Empleado(id, nombre, apellido, edad, dir, tels);

            listaDeEmpleados.add(emp);
        }

        return listaDeEmpleados;
    }

    private Direccion obtenerDir(JsonObject direccionJson) {
        Direccion dire = new Direccion();
        dire.setCalle(direccionJson.getString("streetAddress"));
        dire.setCiudad(direccionJson.getString("city"));
        dire.setEstado(direccionJson.getString("state"));
        dire.setCp(direccionJson.getInt("postalCode"));
        return dire;
    }

    private List<Telefono> obtenerTelefonos(JsonArray telefonosJson) {
        List<Telefono> telefonoList = new ArrayList<>();
        for (JsonValue valorTelefono : telefonosJson) {
            JsonObject jsonTelefono = valorTelefono.asJsonObject();

            Telefono telefono = new Telefono();

            telefono.setTipo(jsonTelefono.getString("type"));
            telefono.setNumero(jsonTelefono.getString("number"));

            telefonoList.add(telefono);
        }
        return telefonoList;
    }

    public void agrgearEmpleado(Empleado empleado) {
        JsonArrayBuilder telefonosBuilder = Json.createArrayBuilder();
        for (Telefono tel : empleado.getTelefonos()) {
            telefonosBuilder.add(Json.createObjectBuilder()
                    .add("type", tel.getTipo())
                    .add("number", tel.getNumero()));
        }

        JsonObject empleadoJson = Json.createObjectBuilder()
                .add("id", empleado.getId().toString())
                .add("firstName", empleado.getNombre())
                .add("lastName", empleado.getApellido())
                .add("age", empleado.getEdad())
                .add("address", Json.createObjectBuilder()
                        .add("streetAddress", empleado.getDir().getCalle())
                        .add("city", empleado.getDir().getCiudad())
                        .add("state", empleado.getDir().getEstado())
                        .add("postalCode", empleado.getDir().getCp()))
                .add("phoneNumbers", telefonosBuilder)
                .build();

        JsonArray empleadosActuales;
        if (structure != null && structure.getValueType() == JsonValue.ValueType.OBJECT && structure.asJsonObject().containsKey("empleados")) {
            empleadosActuales = structure.asJsonObject().getJsonArray("empleados");
        } else {
            empleadosActuales = Json.createArrayBuilder().build();
        }

        JsonArrayBuilder nuevoArrayBuilder = Json.createArrayBuilder(empleadosActuales);
        nuevoArrayBuilder.add(empleadoJson);

        structure = Json.createObjectBuilder()
                .add("empleados", nuevoArrayBuilder.build())
                .build();

        System.out.println("Empleado agregado a la lista 'empleados' correctamente.");
    }
    public void eliminarEmpleado(Empleado e) {
        if (structure == null || !structure.asJsonObject().containsKey("empleados")) {
            System.out.println("No hay empleados para eliminar.");
            return;
        }

        JsonArray empleadosActuales = structure.asJsonObject().getJsonArray("empleados");
        JsonArrayBuilder nuevoArrayBuilder = Json.createArrayBuilder();
        boolean encontrado = false;

        for (JsonValue valorEmpleado : empleadosActuales) {
            JsonObject empleadoObj = valorEmpleado.asJsonObject();

            System.out.println(empleadoObj.toString());
            if (!empleadoObj.getString("id").equals(e.getId().toString())) {
                nuevoArrayBuilder.add(empleadoObj);
            } else {
                encontrado = true;
            }
        }

        if (encontrado) {
            structure = Json.createObjectBuilder()
                    .add("empleados", nuevoArrayBuilder.build())
                    .build();
            System.out.println("Empleado con ID " + e.getId().toString() + " eliminado con éxito.");
        } else {
            System.out.println("No se encontró ningún empleado con el ID " + e.getId().toString() + ".");
        }
    }
    public void contenido() {
        JsonValue valores = structure.getValue("");
        JsonObject objeto = (JsonObject) valores;
        for(String e :  objeto.keySet()) {

            JsonObject valore = (JsonObject) objeto.getValue("/" + e);
            for(String v : valore.keySet()) {
                System.out.println(v + ":");
                if (valore.get(v).getValueType() == JsonValue.ValueType.ARRAY) {
                    JsonArray array = (JsonArray) valore.getJsonArray(v);
                    for(JsonValue j : array){
                        JsonObject obj = (JsonObject) j;
                        for (String k : obj.keySet()) {
                            System.out.println(k + ": " );
                            System.out.println(obj.get(k));
                        }
                    }
                }else if (valore.get(v).getValueType() == JsonValue.ValueType.OBJECT) {
                    JsonObject objeto1 = (JsonObject) valore.get(v);
                    for(String e1 : objeto1.keySet()) {
                        System.out.println(e1 + ":");
                        System.out.println(objeto1.get(e1));
                    }
                } else {
                    System.out.println(valore.get(v));
                }
            }
        }
    }




}
