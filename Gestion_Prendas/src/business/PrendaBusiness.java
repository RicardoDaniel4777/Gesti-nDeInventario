package business;


import dao.PrendaDAO;
import entity.Prenda;
import java.util.List;

public class PrendaBusiness {
    private PrendaDAO prendaDAO;

    public PrendaBusiness() {
        this.prendaDAO = new PrendaDAO();
    }

    public String registrarPrenda(String nombre, String categoria, String talla, 
                                  String color, String precioStr, String stockStr) {
        // Validar campos obligatorios
        if (nombre == null || nombre.trim().isEmpty()) {
            return "El nombre es obligatorio";
        }
        if (categoria == null || categoria.trim().isEmpty()) {
            return "La categoría es obligatoria";
        }
        if (talla == null || talla.trim().isEmpty()) {
            return "La talla es obligatoria";
        }
        if (color == null || color.trim().isEmpty()) {
            return "El color es obligatorio";
        }

        // Validar precio
        double precio;
        try {
            precio = Double.parseDouble(precioStr);
            if (precio <= 0) {
                return "El precio debe ser mayor a cero";
            }
        } catch (NumberFormatException e) {
            return "El precio debe ser un valor numérico válido";
        }

        // Validar stock
        int stock;
        try {
            stock = Integer.parseInt(stockStr);
            if (stock <= 0) {
                return "El stock debe ser mayor a cero";
            }
        } catch (NumberFormatException e) {
            return "El stock debe ser un valor numérico válido";
        }

        // Registrar prenda
        Prenda prenda = new Prenda(0, nombre, categoria, talla, color, precio, stock);
        if (prendaDAO.registrar(prenda)) {
            return "OK";
        } else {
            return "Error al registrar la prenda";
        }
    }

    public String editarPrenda(int id, String nombre, String categoria, String talla,
                              String color, String precioStr, int stock) {
        // Validaciones similares al registro
        if (nombre == null || nombre.trim().isEmpty()) {
            return "El nombre es obligatorio";
        }

        double precio;
        try {
            precio = Double.parseDouble(precioStr);
            if (precio <= 0) {
                return "El precio debe ser mayor a cero";
            }
        } catch (NumberFormatException e) {
            return "El precio debe ser un valor numérico válido";
        }

        Prenda prenda = prendaDAO.obtenerPorId(id);
        if (prenda == null) {
            return "Prenda no encontrada";
        }

        prenda.setNombre(nombre);
        prenda.setCategoria(categoria);
        prenda.setTalla(talla);
        prenda.setColor(color);
        prenda.setPrecio(precio);
        prenda.setStock(stock);

        if (prendaDAO.editar(prenda)) {
            return "OK";
        } else {
            return "Error al actualizar la prenda";
        }
    }

    public String eliminarPrenda(int id) {
        if (prendaDAO.tieneComprasAsociadas(id)) {
            return "No se puede eliminar una prenda con compras asociadas";
        }

        if (prendaDAO.eliminar(id)) {
            return "OK";
        } else {
            return "Error al eliminar la prenda";
        }
    }

    public List<Prenda> listarPrendas() {
        return prendaDAO.listarTodas();
    }

    public List<Prenda> buscarPrendas(String criterio, String valor) {
        if (valor == null || valor.trim().isEmpty()) {
            return listarPrendas();
        }
        return prendaDAO.buscar(criterio, valor);
    }

    public Prenda obtenerPrenda(int id) {
        return prendaDAO.obtenerPorId(id);
    }
}