import java.util.ArrayList;
import java.util.List;

// 1. INTERFAZ
interface Descontable {
    void aplicarDescuento(double porcentaje);
}

// 2. CLASE ABSTRACTA BASE
abstract class Producto implements Descontable {
    protected String nombre;
    protected double precio;
    protected int stock;

    public Producto(String nombre, double precio, int stock) {
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    public double calcularValorInventario() {
        return this.precio * this.stock;
    }

    @Override
    public void aplicarDescuento(double porcentaje) {
        if (porcentaje > 0 && porcentaje <= 100) {
            this.precio -= this.precio * (porcentaje / 100);
        }
    }

    public abstract void mostrarDetalle();
}

// 3. SUBCLASE ELECTRÓNICO
class Electronico extends Producto {
    private int mesesGarantia;

    public Electronico(String nombre, double precio, int stock, int mesesGarantia) {
        super(nombre, precio, stock);
        this.mesesGarantia = mesesGarantia;
    }

    @Override
    public void mostrarDetalle() {
        System.out.println("[Electrónico] " + nombre + " | Precio: $" + String.format("%.2f", precio) +
                           " | Stock: " + stock + " | Garantía: " + mesesGarantia + " meses");
    }
}

// 4. SUBCLASE ALIMENTO
class Alimento extends Producto {
    private String fechaCaducidad;

    public Alimento(String nombre, double precio, int stock, String fechaCaducidad) {
        super(nombre, precio, stock);
        this.fechaCaducidad = fechaCaducidad;
    }

    @Override
    public void mostrarDetalle() {
        System.out.println("[Alimento]    " + nombre + " | Precio: $" + String.format("%.2f", precio) +
                           " | Stock: " + stock + " | Caduca: " + fechaCaducidad);
    }
}

// 5. SUBCLASE ROPA
class Ropa extends Producto {
    private String talla;

    public Ropa(String nombre, double precio, int stock, String talla) {
        super(nombre, precio, stock);
        this.talla = talla;
    }

    @Override
    public void mostrarDetalle() {
        System.out.println("[Ropa]        " + nombre + " | Precio: $" + String.format("%.2f", precio) +
                           " | Stock: " + stock + " | Talla: " + talla);
    }
}

// 6. CLASE PRINCIPAL (Debe llamarse Main en OnlineGDB)
public class Main {
    public static void main(String[] args) {
        List<Producto> inventario = new ArrayList<>();

        inventario.add(new Electronico("Laptop Dell", 15000.00, 5, 12));
        inventario.add(new Alimento("Leche Deslactosada", 28.50, 50, "2026-12-15"));
        inventario.add(new Ropa("Chamarra Invierno", 850.00, 15, "L"));

        System.out.println("=== INVENTARIO INICIAL ===");
        double valorTotal = 0;

        for (Producto prod : inventario) {
            prod.mostrarDetalle();
            valorTotal += prod.calcularValorInventario();
        }
        System.out.println("Valor total del inventario: $" + String.format("%.2f", valorTotal));

        System.out.println("\n=== APLICANDO 10% DE DESCUENTO A TODOS ===");
        for (Producto prod : inventario) {
            prod.aplicarDescuento(10);
            prod.mostrarDetalle();
        }
    }
}
