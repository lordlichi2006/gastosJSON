package com.ee.gastosjson;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVPrinter;
import org.json.JSONArray;
import org.json.JSONObject;

public class GastosJSON {
    ERROR
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Leer Json
        System.out.println("Donde esta el Json: ");
        String jsonPath = sc.nextLine();
        System.out.println("Donde quieres guardar el CSV?: ");
        String csvPath = sc.nextLine();
        sc.close();

        List<Compra> compras = new ArrayList<>();

        try {
            String content = Files.readString(Path.of(jsonPath));

            JSONObject json = new JSONObject(content);
            JSONArray comprasJSON = json.getJSONArray("compras");

            for (Object obj : comprasJSON) {
                JSONObject compraJSON = (JSONObject) obj;

                Compra compra = new Compra(
                        compraJSON.getString("descripcion"),
                        compraJSON.getDouble("precio"),
                        compraJSON.getInt("unidades"),
                        compraJSON.getString("nombre"));
                Double precioTotal = (compra.getPrecio() + (compra.getPrecio() * 0.21)) * compra.getUnidades();

                compra.setPrecioTotal(precioTotal);

                compras.add(compra);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        try (FileWriter out = new FileWriter(csvPath + "compras.csv");
                CSVPrinter printer = new CSVPrinter(out,
                        CSVFormat.EXCEL.builder()
                                .setHeader("Nombre", "Precio total", "Precio Por Unidad", "Unidades", "Descripcion")
                                .get())) {

            for (Compra compra : compras) {
                printer.printRecord(
                        compra.getNombre(),
                        compra.getPrecioTotal(),
                        compra.getPrecio(),
                        compra.getUnidades(),
                        compra.getDescripcion());
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

    }
}