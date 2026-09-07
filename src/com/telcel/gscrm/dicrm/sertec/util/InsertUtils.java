package com.telcel.gscrm.dicrm.sertec.util;

import java.lang.reflect.Field;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.*;
import java.sql.Connection;

public class InsertUtils {

    public static PreparedStatement buildInsertFromVO(Connection con, Object vo, String tableName)
            throws SQLException, IllegalAccessException {

        Class<?> clazz = vo.getClass();
        Field[] fields = clazz.getDeclaredFields();

        StringBuilder sql = new StringBuilder("INSERT INTO " + tableName + " (");
        StringBuilder values = new StringBuilder("VALUES (");

        List<Object> params = new ArrayList<>();

        for (Field field : fields) {
            field.setAccessible(true);

            Object value = field.get(vo);

            if (value != null) {

                String columnName = field.getName().toUpperCase();

                columnName = mapFieldToColumn(columnName);

                // 🔥 VALIDACIÓN IMPORTANTE
                if (columnName == null || !COLUMNAS_VALIDAS.contains(columnName)) {
                    continue;
                }

                sql.append(columnName).append(",");
                values.append("?,");

                params.add(value);
            }
        }

        // evitar insert vacío
        if (params.isEmpty()) {
            throw new SQLException("No hay columnas válidas para insertar en " + tableName);
        }

        // quitar última coma
        sql.setLength(sql.length() - 1);
        values.setLength(values.length() - 1);

        sql.append(") ").append(values).append(")");

        PreparedStatement ps = con.prepareStatement(sql.toString());

        for (int i = 0; i < params.size(); i++) {

            Object value = params.get(i);

            if (value instanceof String) {
                ps.setString(i + 1, (String) value);

            } else if (value instanceof Integer) {
                ps.setInt(i + 1, (Integer) value);

            } else if (value instanceof Long) {
                ps.setLong(i + 1, (Long) value);

            } else if (value instanceof java.util.Date) {
                ps.setTimestamp(i + 1,
                        new java.sql.Timestamp(((java.util.Date) value).getTime()));

            } else if (value instanceof Boolean) {
                ps.setInt(i + 1, ((Boolean) value) ? 1 : 0);

            } else {
                ps.setObject(i + 1, value);
            }
        }

        return ps;
    }

    private static final Set<String> COLUMNAS_VALIDAS = new HashSet<>(Arrays.asList(
            "FOLIO",
            "NIP",
            "IDESTATUS",
            "ESNIMEI",
            "CVEOFICINADEVENTAS",
            "REGION",
            "CVEMARCA",
            "CVEMODELO",
            "PLATAFORMA",
            "VENDIDO",
            "FECHAFACTURACION",
            "ESTATUSSERIE",
            "NUMFACTURA",
            "CVEPROVEEDOR",
            "COMENTARIOSAP",
            "TELEFONO",
            "REGIONTEL",
            "IDDISTRIBUIDOR",
            "IDTIPOCLIENTE",
            "CLIENTE",
            "FECHAACTIVACION",
            "TELCON1",
            "TELCON2",
            "EXT1",
            "EXT2",
            "EMAIL",
            "ICCID",
            "FALLA",
            "ACCESORIOS",
            "NOTA",
            "IDEQUIPODEPRESTAMO",
            "FECHAPRESTAMO",
            "USUARIOPRESTAMO",
            "FECHADEVOLUCION",
            "FECHAENTREGA",
            "USUARIOENTREGA",
            "IDANTENA",
            "IDCARCAZA",
            "IDDISPLAY",
            "IDTECLADO",
            "DESCEDOFISICO",
            "FECHAALTA",
            "USUARIOALTA",
            "NOMBREFACTURASAP",
            "FOLIOPADRE",
            "FOLIOMASIVO",
            "EPOPRESTAMOCSA",
            "CACSEGUIMIENTO",
            "MATERIAL",
            "ALMACEN",
            "MAT9000",
            "ASESORIAS",
            "TIPOASESORIA",
            "PROGRAMAHTC",
            "FECHAACTIVACIONIMEI",
            "CLAIMID",
            "FOLIOASURION",
            "PAYMENTS",
            "PAYMENTD",
            "FOLIOSMART",
            "IDCAMARAT",
            "IDBOTONESL",
            "IDSENSORH"
    ));

    private static String mapFieldToColumn(String field) {
        if ("PAYMENTSTATUS".equals(field)) {
            return "PAYMENTS";
        }

        if ("PAYMENTDATE".equals(field)) {
            return "PAYMENTD";
        }

        if ("CALIMID".equals(field)) {
            return "CLAIMID";
        }

        if ("MATERIAL9000".equals(field)) {
            return "MAT9000";
        }

        if ("COMENTARIOASESORIA".equals(field)) {
            return "ASESORIAS";
        }

        if ("CVETIPOASESORIA".equals(field)) {
            return "TIPOASESORIA";
        }

        // Campos que existen en el VO pero NO existen en FOLIOS
        if ("DESCPROVEEDOR".equals(field)
                || "ISASIGNACIONSERIE".equals(field)
                || "ISREINGRESO".equals(field)
                || "INDICAPENDIENTES".equals(field)
                || "DIFERENCIAHORARIA".equals(field)) {
            return null;
        }

        return field;
    }
}