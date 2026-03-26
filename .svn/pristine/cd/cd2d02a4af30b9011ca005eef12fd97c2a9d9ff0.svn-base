/*
 * e-cac
 * Creado el Feb 13, 2005
 *
 * @author <a href='mailto:alfredo.ledezma@mail.telcel.com'>Alfredo Ledezma Mel&eacute;ndez</code>
 * @version 1.0
 * RadioM&oacute;vil DIPSA, S. A. de C. V.
 */
package com.telcel.gscrm.dicrm.sertec.util;

import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang.StringUtils;


/**
 * Utiler&iacute;s varias para el manejo de sentencias SQL.
 * @author <a href='mailto:alfredo.ledezma@mail.telcel.com'>Alfredo Ledezma 
 * Mel&eacute;ndez</a>
 * @version 1.0
 * RadioM&oacute;vil DIPSA, S. A. de C. V.<br/>
 */
public class SQLUtils {
	
	/**
	 * Crea una condici&oacute;n para un query donde se quiera evaluar una 
	 * condici&oacute;n que cumpla estar en un rango de datos m&aacute;ximo y
	 * m&iacute;nimo proveyendo los valores para los mismos como una cadena. 
	 * Si alguno de los valores es <code>null</code> se devuelve una 
	 * condici&oacute;n sencilla de igualdad.
	 * @param nombreCampo El nombre de la columna la cual se evaluar&aacute;
	 * @param minimo El valor m&iacute;nimo.
	 * @param maximo El valor m&aacute;ximo.
	 * @return Una cadena con la condici&oacute;n generada o la cadena 
	 * vac&iacute;a si no se pasan valores no vac&iacute;os para el m&acute;ximo
	 * y el m&iacute;nimo.
	 */
	public static String createMaxMinCond(
		String nombreCampo,
		String minimo,
		String maximo) {
		String condicion = "";
		
		if ( !StringUtils.isEmpty(minimo) &&  !StringUtils.isEmpty(maximo) ){
			condicion += "( " + nombreCampo + " >= '" + minimo + "' ";
			condicion += "AND " + nombreCampo + " <= '" + maximo + "' )";
		} else if (!StringUtils.isEmpty(minimo) && StringUtils.isEmpty(maximo) ){
			condicion += "( " + nombreCampo + " = '" + minimo + "' )";
		} else if (StringUtils.isEmpty(minimo) && !StringUtils.isEmpty(maximo) ){
			condicion += "( " + nombreCampo + " = '" + maximo + "' )";
		}
		return condicion;
	}

	/**
	 * Crea una condici&oacute;n para un query donde se quiera evaluar una 
	 * condici&oacute;n que cumpla estar en un rango de datos m&aacute;ximo y
	 * m&iacute;nimo proveyendo los valores para los mismos como una cadena. 
	 * Si alguno de los valores es <code>null</code> se devuelve una 
	 * condici&oacute;n sencilla de igualdad.
	 * @param colName El nombre de la columna la cual se evaluar&aacute;
	 * @param minimum El valor m&iacute;nimo como un objeto <code>Number</code>.
	 * @param maximum El valor m&aacute;ximo como un objeto <code>Number</code>.
	 * @return Una cadena con la condici&oacute;n generada.
	 */
	public static String createMaxMinCond(
		String nombreCampo,
		Number minimo,
		Number maximo) {
		return createMaxMinCond(
			nombreCampo,
			"" + minimo.doubleValue(),
			"" + maximo.doubleValue());
	}
	
	/**
	 * Construye un arreglo de objetos cuya primera posicion ser&aacute; la 
	 * condici&oacute;n de m&aacute;ximo y m&iacute;nimo, mientras que el resto
	 * de las posiciones del arreglo (sumo dos) son los par&aacute;metros que se
	 * deben pasar para la ejecuci&oacute;n de un query usando un 
	 * <code>PreparedStatement</code>.
	 * @param nombreCampo el nombre del campo en la base de datos.
	 * @param minimo El m&iacute;nimo.
	 * @param maximo El m&aacute;ximo.
	 * @return Un arreglo que en la primera posici&oacute;n tiene la 
	 * condici&oacute;n m&aacute;ximo m&iacute;nimo, y como elementos restantes
	 * los valores (en el orden que aparecen en el query); un arreglo 
	 * vac&iacute;o si <code>minimo</code> y <code>maximo</code> son
	 * <code>null</code>.
	 */
	public static Object[] buildArrayMaxMinCond(String nombreCampo, 
	Object minimo, Object maximo){
		
		if( minimo != null && maximo != null ){
			return new Object[]{"("+nombreCampo+" BETWEEN ? AND ?+1) ",
				minimo, maximo};
		}else if( minimo != null && maximo == null ){
			return new Object[]{nombreCampo+" = ? ", minimo};
		}else if( minimo == null && maximo != null ){
			return new Object[]{nombreCampo+" = ? ", maximo};
		}else{
			return new Object[0];
		}
	}
	
	/**
	 * Crea una sentencia <code>SELECT</code> dada la lista de condiciones 
	 * a incluir en la misma. 
	 * @param tableName El nombre de la tabla. 
	 * @param condList La lista de condiciones (como cadenas).
	 * @return La cadena que representa el query 
	 */
	public static String createSelectQuery(String tableName, List condList) {
		String query = "SELECT * FROM " + tableName;

		query += createWhereConditions(condList);

		return query;
	}
	
	/**
	 * Crea una lista de condiciones correspondientes para una sentencia 
	 * <code>SQL</code> incluyendo el <code>WHERE</code> inicial, as&iacute; 
	 * como los <code>AND</code> subsecuentes 
	 * @param condList La lista de condiciones (como cadenas).
	 * @return La cadena con las condiciones empezando con la palabara "WHERE" 
	 * y separadas por la cadena "AND"
	 */
	public static String createWhereConditions(List condList) {
		String condSQL = "";
		Iterator condiciones = condList.iterator();
		int donde = 0;
		while (condiciones.hasNext()) {
			String condicion = ((String) condiciones.next()).trim();
			if( condiciones.equals("") ){
				continue; // skip al elemento
			}
			if (donde == 0) {
				condSQL += " WHERE " + condicion;
			} else {
				condSQL += " AND " + condicion +" ";
			}
			donde++;
		}
		return condSQL;
	}
	
	/**
	 * Crea una lista de condiciones correspondientes para una sentencia 
	 * <code>SQL</code> con los <code>AND</code> subsecuentes 
	 * @param condList La lista de condiciones (como cadenas).
	 * @return La cadena con las condiciones separadas por la cadena "AND"
	 */
	public static String createConditions(List condList) {
		String condSQL = "";
		Iterator condiciones = condList.iterator();
		while (condiciones.hasNext()) {
			String condicion = ((String) condiciones.next()).trim();
			if( condicion.equals("") ){
				continue;
			}
			condSQL += " AND " + condicion +" ";
		}
		return condSQL;
	}
 

	/**
	 * Determina si dos arreglos tienen la misma longitud.
	 * @param a1 El primer arreglo.
	 * @param a2 El segundo arreglo.
	 * @return <code>true</code> si tienen la misma longitud, 
	 * <code>false</code> en cualquier otro caso.
	 */
	public static boolean sameLength(Object[] a1, Object[] a2) {
		return a1.length == a2.length;
	}

	/**
	 * Crea una condici&oacute;n del tipo UPDATE, poniendo como posibles 
	 * valores para la igualdad el s&iacute;mbolo <code>'?'</code>.
	 * @param columns El arreglo de columnas con el cual se crear&aacute; la
	 * condici&oacute;n.
	 * @return La condicici&oacute;n
	 */
	public static String createUpdateCond(String[] columns) {
		String result = "";
		for (int i = 0; i < columns.length; i++) {
			result += columns[i] + "=?,";
		}
		return StringUtils.chomp(result, ",");
	}

	/**
	 * Crea una condici&oacute;n del tipo UPDATE, poniendo como posibles 
	 * valores para la igualdad el s&iacute;mbolo <code>'?'</code>.
	 * @param columns El arreglo de columnas con el cual se crear&aacute; la
	 * condici&oacute;n.
	 * @return La condicici&oacute;n
	 */
	public static String createWhereCond(String[] columns) {
		String result = "";
		for (int i = 0; i < columns.length; i++) {
			result += columns[i] + "=? AND ";
		}
		return StringUtils.chomp(result, " AND ");
	}

	/**
	 * Crea una condici&oacute;n del tipo INSERT, poniendo como posibles 
	 * valores para la igualdad el s&iacute;mbolo <code>'?'</code>.
	 * @param columns El arreglo de columnas con el cual se crear&aacute; la
	 * condici&oacute;n.
	 * @return La condicici&oacute;n
	 */
	public static String createInsertCond(String[] columns) {
		String values = "(", tableCols = "(";
		for (int i = 0; i < columns.length; i++) {
			values += "?,";
			tableCols += columns[i] + ",";
		}

		// quitamos las comas de values y tableCols
		values = StringUtils.chomp(values, ",") + ")";
		tableCols = StringUtils.chomp(tableCols, ",") + ")";

		return tableCols + " VALUES " + values;
	}
}
