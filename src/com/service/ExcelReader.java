package com.service;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import com.dto.RegistroExcel;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class ExcelReader {

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyyMMdd");

    public static List<RegistroExcel> leerArchivoExcel(String rutaArchivo, String idArchivo) throws IOException {
        List<RegistroExcel> registros = new ArrayList<>();

        try (FileInputStream fis = new FileInputStream(rutaArchivo);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheetAt(0);
            if (sheet == null || sheet.getLastRowNum() < 1) {
                System.out.println("Hoja vacía o sin datos.");
                return registros;
            }

            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row == null || isRowEmpty(row)) continue;

                RegistroExcel registro = new RegistroExcel();
                registro.setIdArchivo(idArchivo);
                registro.setActivo(true); // valor por defecto

                registro.setNombre(getString(row, 0));
                registro.setDni(getString(row, 1));
                registro.setMonto(getDouble(row, 2));
                registro.setTipoComercio(getString(row, 3));
                registro.setTipoServicio(getString(row, 4));
                registro.setFechaInicio(parseFecha(getString(row, 5)));
                registro.setFechaVencimiento(parseFecha(getString(row, 6)));

                // Columna 7: activo (opcional)
                String activoStr = getString(row, 7);
                if (activoStr != null && !activoStr.isEmpty()) {
                    registro.setActivo(parseBoolean(activoStr));
                }

                registro.setNumeroTarjeta(getString(row, 8));
                registro.setNumeroRecibo(getString(row, 9));

                registros.add(registro);
            }
        }

        return registros;
    }

    // === MÉTODOS AUXILIARES MEJORADOS ===

    private static String getString(Row row, int col) {
        Cell cell = row.getCell(col, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);
        if (cell.getCellType() == CellType.BLANK) return null;

        return switch (cell.getCellType()) {
            case STRING -> cell.getStringCellValue().trim();
            case NUMERIC -> {
                double num = cell.getNumericCellValue();
                long longVal = (long) num;
                yield num == longVal ? String.valueOf(longVal) : String.valueOf(num);
            }
            case BOOLEAN -> String.valueOf(cell.getBooleanCellValue());
            default -> null;
        };
    }

    private static Double getDouble(Row row, int col) {
        Cell cell = row.getCell(col, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);
        if (cell.getCellType() == CellType.BLANK) return null;

        return switch (cell.getCellType()) {
            case NUMERIC -> cell.getNumericCellValue();
            case STRING -> {
                String val = cell.getStringCellValue().trim();
                try {
                    yield val.isEmpty() ? null : Double.parseDouble(val);
                } catch (NumberFormatException e) {
                    yield null;
                }
            }
            default -> null;
        };
    }

    private static LocalDate parseFecha(String fechaStr) {
        if (fechaStr == null || fechaStr.isEmpty()) return null;

        // Limpiar .0 si viene de número
        String cleaned = fechaStr.replace(".0", "").trim();

        if (cleaned.length() != 8 || !cleaned.matches("\\d{8}")) {
            System.err.println("Formato de fecha inválido: " + fechaStr);
            return null;
        }

        try {
            return LocalDate.parse(cleaned, DATE_FORMATTER);
        } catch (Exception e) {
            System.err.println("Error parseando fecha: " + cleaned);
            return null;
        }
    }

    private static boolean parseBoolean(String val) {
        if (val == null) return true;
        String lower = val.toLowerCase().trim();
        return "true".equals(lower) || "1".equals(lower) || "sí".equals(lower) || "si".equals(lower);
    }

    private static boolean isRowEmpty(Row row) {
        for (int c = 0; c < 10; c++) {
            Cell cell = row.getCell(c, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);
            if (cell.getCellType() != CellType.BLANK) {
                return false;
            }
        }
        return true;
    }
}