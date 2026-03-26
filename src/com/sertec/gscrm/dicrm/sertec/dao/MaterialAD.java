package com.sertec.gscrm.dicrm.sertec.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.apache.logging.log4j.LogManager; 
import org.apache.logging.log4j.Logger;


import com.telcel.gscrm.dicrm.sertec.excepciones.ECACException;
import com.telcel.gscrm.dicrm.sertec.util.SQLUtils;
import com.telcel.gscrm.dicrm.sertec.vo.FiltroMaterial;
import com.telcel.gscrm.dicrm.sertec.vo.GenericCatalogBean;
import com.telcel.gscrm.dicrm.sertec.vo.Marca;
import com.telcel.gscrm.dicrm.sertec.vo.Material;

public class MaterialAD extends CommandDAO{

	/** Variable para el log de la consola. */
    private static Logger log = LogManager.getLogger(MaterialAD.class);
	
	public static String getNuevoMaterial(Connection con, String material) {
		String nuevoMaterial = "";
		try {
			/*Statement stmt = con.createStatement();
			ResultSet rs = stmt
					.executeQuery("SELECT nuevaclave FROM clavessap WHERE clave = '"+material+"'");*/
			String consulta = "SELECT nuevaclave FROM clavessap WHERE clave = ?";
			PreparedStatement ps = null;
			ResultSet rs = null;
			
			ps = con.prepareStatement(consulta);
			
			ps.setString(1, material);
			
			rs = ps.executeQuery();
			while (rs.next()) {
				nuevoMaterial = rs.getString("nuevaClave");
			}
			
			ps.close();
			if (rs != null) rs.close();

			return nuevoMaterial;
		} catch (SQLException e) {
			log.error("Error obteniendo todas las claves de los materiales", e);
			return "";
		}
	}
	
	/**
	 * Obtiene el material que tiene como clave <code>cveMaterial</code>
	 * @param con La conexi&oacute;n a la base de datos.
	 * @param cveMaterial La clave del material.
	 * @return El material con clave <code>cveMaterial</code>, <code>null</code>
	 * si no existe coincidencia.
	 * @throws ECACException Si ocurre alg&uacute;n error con la base de datos.
	 */
	public static Material getInstance(Connection con, String cveMaterial)
			throws ECACException {
		FiltroMaterial f = new FiltroMaterial();
		f.setMaterialMaximo(cveMaterial);

		List material = getBy(con, f);
		Material resultado = null;
		if (material.isEmpty()) {
			return null;
		} else {
			resultado = (Material) material.get(0);
		}
		return resultado;
	}
	
	/**
	 * Obtiene la lista de materiales que cumplan con las condiciones 
	 * establecidas en el filtro <code>f</code>.
	 * @param con La conexi&oacute;n a la base de datos.
	 * @param f El filtro con las condiciones de b&uacute;squeda.
	 * @return La lista de materiales que cumplan con las condiciones del filtro,
	 * nunca <code>null</code>.
	 * @throws ECACException Si ocurre alg&uacute;n error con la base de datos.
	 */
	public static List getBy(Connection con, FiltroMaterial f)
			throws ECACException {
		List<Material> resultados = new LinkedList<Material>();
		PreparedStatement ps = null;
		ResultSet rs = null;
		String qry = createQuery(f);
		try {			
			ps = con.prepareStatement(qry + " ORDER BY cveMaterial ");
			rs = ps.executeQuery();
			while (rs.next()) {
				Material mat = buildMaterial(rs);
				resultados.add(mat);
			}
		} catch (SQLException sqle) {
			log.error("el query de la busqueda queda:" + qry);
			throw new ECACException(
					sqle,
					ECACException.DB_ERROR_CODE,
					"[e-CAC:BD-02] - No se ha"
							+ " podido obtener el material con los parametros de "
							+ "busqueda proporcionados");
		} finally {
			try {
				if (rs != null) rs.close();
				ps.close();
			} catch (SQLException e) {
				// TODO Bloque catch generado automáticamente
				e.printStackTrace();
			}
			
		}
		return resultados;
	}
	
	/**
	 * Crea la sentencia SQL correspondiente a las condiciones establecidas
	 * por el filtro <code>f</code>. Para las propiedades 
	 * @param f El filtro con las condiciones de b&uacute;squeda.
	 * @return La cadena con la sentencia SQL con la cual se realizar&aacute;
	 * la b&uacute;squeda de materiales (incluyendo <code>COMMON_QUERY</code>
	 * @see #COMMON_QUERY
	 */
	private static String createQuery(FiltroMaterial f) {
		List<String> condiciones = new LinkedList<String>();

		if (!StringUtils.isEmpty(f.getDenominacion())) {
			condiciones.add(" denominacion LIKE '%" + f.getDenominacion()
					+ "%'");
		}

		String condicion = SQLUtils.createMaxMinCond("cveMaterial", f
				.getMaterialMinimo(), f.getMaterialMaximo());

		// obtuvimos una condicion valida... se agrega
		if (!condicion.equals("")) {
			condiciones.add(condicion);
		}

		if (!StringUtils.isEmpty(f.getCveMarca())
				&& !StringUtils.equals(f.getCveMarca(),
						FiltroMaterial.ID_FILTRO_TODOS)) {
			condiciones.add("mat.cveMarca = '" + f.getCveMarca() + "'");
		}

		if (!StringUtils.isEmpty(f.getCveTipoProducto())
				&& !StringUtils.equals(f.getCveTipoProducto(),
						FiltroMaterial.ID_FILTRO_TODOS)) {
			condiciones.add("mat.cveTipoProducto = '" + f.getCveTipoProducto()
					+ "'");
		}

		if (!StringUtils.isEmpty(f.getCveTipoDeMaterial())
				&& !StringUtils.equals(f.getCveTipoDeMaterial(),
						FiltroMaterial.ID_FILTRO_TODOS)) {
			condiciones.add("mat.cveTipoMaterial = '"
					+ f.getCveTipoDeMaterial() + "'");
		}

		// partes del filtro para el cual se incluye LIKE 
		if (!StringUtils.isEmpty(f.getModelo())) {
			condiciones.add("UPPER(modelo) LIKE '%"
					+ f.getModelo().toUpperCase() + "%'");
		}

		if (!StringUtils.isEmpty(f.getDescripcion())) {
			condiciones.add("UPPER(mat.descripcion) LIKE '%"
					+ f.getDescripcion().toUpperCase() + "%'");
		}

		if (!StringUtils.isEmpty(f.getTipoRotacion())
				&& !StringUtils.equals(f.getTipoRotacion(),
						FiltroMaterial.ID_FILTRO_TODOS)) {
			condiciones.add("mat.TipoRotacion = '" + f.getTipoRotacion() + "'");
		}

		StringBuffer query = getCommonQuery();		
			query.append(SQLUtils.createConditions(condiciones));
			
		return query.toString();
	}
	
	/**
	 * Construye un material a partir de cada uno de los renglones del 
	 * <code>ResultSet</code> obtenido de ejecutar <code>COMMON_QUERY</code>
	 * @param rs El <code>ResultSet</code> posicionado correctamente.
	 * @return El material construido con los valores en la base de datos.
	 * @throws SQLException Si ocurre alg&uacute;n error con la base de datos. 
	 */
	protected static Material buildMaterial(ResultSet rs) throws SQLException {
		Material mat = new Material();

		// carga de datos primordiales del material
		mat.setActivo(Integer.valueOf(1));
		mat.setCveMaterial(rs.getString("cveMaterial"));
		mat.setDenominacion(rs.getString("denominacion"));
		mat.setModelo(rs.getString("modelo"));
		mat.setDescripcion(rs.getString("descMat"));
		mat.setRequiereSerie(rs.getInt("requiereSerie"));
		mat.setRequiereAlmacen(rs.getInt("requiereAlmacen"));

		// carga de los datos de la marca
		Marca marca = new Marca();
		marca.setClave(rs.getString("cveMarca"));
		marca.setActivo(Integer.valueOf(((Number) rs.getObject("marActivo"))
				.intValue()));
		marca.setDescripcion(rs.getString("marDesc"));
		marca.setCveMarcaM2K(rs.getString("cveMarcaM2K"));
		mat.setMarca(marca);

		GenericCatalogBean tProducto = new GenericCatalogBean();
		tProducto.setClave(rs.getString("cveTipoProducto"));
		tProducto.setDescripcion(rs.getString("tProdDesc"));
		tProducto.setActivo(Integer.valueOf(((Number) rs.getObject("tProdActivo"))
				.intValue()));
		mat.setTipoProducto(tProducto);

		// 
		GenericCatalogBean tMaterial = new GenericCatalogBean();
		tMaterial.setClave(rs.getString("cveTipoMaterial"));
		tMaterial.setDescripcion(rs.getString("tMatDesc"));
		tMaterial.setActivo(Integer.valueOf(((Number) rs.getObject("tMatActivo"))
				.intValue()));
		mat.setTipoMaterial(tMaterial);
		return mat;
	}
	
	public static StringBuffer getCommonQuery ()
	{
	StringBuffer sb = new StringBuffer("SELECT cveMaterial, denominacion, cveMarcaM2K, requiereSerie, ");
	sb.append("requiereAlmacen, modelo, mat.descripcion AS descMat, ");
	sb.append("mat.cveMarca AS cveMarca, mar.descripcion AS marDesc, mar.activo AS marActivo, ");
	sb.append("mat.cveTipoProducto AS cveTipoProducto, tProd.descripcion AS tProdDesc, tProd.activo AS tProdActivo, ");
	sb.append("mat.cveTipoMaterial AS cveTipoMaterial, tMat.descripcion AS tMatDesc, tMat.activo AS tMatActivo ");
	sb.append("FROM "); 
	sb.append("catSMaterial mat, catsMarca mar, ");
	sb.append("catsTipoProducto tProd, catSTipoMaterial tMat ");
	sb.append("WHERE  mat.cveMarca = mar.cveMarca (+) ");
	sb.append("AND mat.cveTipoProducto = tProd.cveTipoProducto (+) ");
	sb.append("AND mat.cveTipoMaterial = tMat.cveTipoMaterial (+) ");
	return sb;
	}
	
}
