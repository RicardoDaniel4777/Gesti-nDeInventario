package dao;

import entity.Prenda;
import java.util.*;

public class PrendaDAO {
    private List<Prenda> prendas;
    private int contadorId;

    public PrendaDAO() {
        this.prendas = new ArrayList<>();
        this.contadorId = 1;
        cargarDatosIniciales();
    }

    private void cargarDatosIniciales() {
        registrar(new Prenda(0, "Camiseta Básica", "Camisetas", "M", "Blanco", 15.99, 50));
        registrar(new Prenda(0, "Pantalón Jean", "Pantalones", "32", "Azul", 45.50, 30));
        registrar(new Prenda(0, "Vestido Verano", "Vestidos", "S", "Rojo", 35.00, 20));
    }

    public boolean registrar(Prenda prenda) {
        try {
            prenda.setId(contadorId++);
            prendas.add(prenda);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean editar(Prenda prenda) {
        for (int i = 0; i < prendas.size(); i++) {
            if (prendas.get(i).getId() == prenda.getId()) {
                prendas.set(i, prenda);
                return true;
            }
        }
        return false;
    }

    public boolean eliminar(int id) {
        for (Prenda p : prendas) {
            if (p.getId() == id) {
                p.setActiva(false);
                return true;
            }
        }
        return false;
    }

    public List<Prenda> listarTodas() {
        List<Prenda> activas = new ArrayList<>();
        for (Prenda p : prendas) {
            if (p.isActiva()) {
                activas.add(p);
            }
        }
        return activas;
    }

    public List<Prenda> buscar(String criterio, String valor) {
        List<Prenda> resultados = new ArrayList<>();
        for (Prenda p : prendas) {
            if (!p.isActiva()) continue;
            
            boolean coincide = false;
            switch (criterio.toLowerCase()) {
                case "nombre":
                    coincide = p.getNombre().toLowerCase().contains(valor.toLowerCase());
                    break;
                case "categoria":
                    coincide = p.getCategoria().toLowerCase().contains(valor.toLowerCase());
                    break;
                case "talla":
                    coincide = p.getTalla().equalsIgnoreCase(valor);
                    break;
                case "color":
                    coincide = p.getColor().toLowerCase().contains(valor.toLowerCase());
                    break;
            }
            if (coincide) {
                resultados.add(p);
            }
        }
        return resultados;
    }

    public Prenda obtenerPorId(int id) {
        for (Prenda p : prendas) {
            if (p.getId() == id && p.isActiva()) {
                return p;
            }
        }
        return null;
    }

    public boolean tieneComprasAsociadas(int id) {
        // Simulación - en un sistema real consultaría la BD
        return false;
    }
}
