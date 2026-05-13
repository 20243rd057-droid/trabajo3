public class producto {
    private String nombre;
    private double precio;
    private int stock;
    private double descuento;
    public producto(String nombre, double precio, int stock) {
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }
    public void mostrarInformacion() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Precio: " + precio);
        System.out.println("Stock: " + stock);
    }
    public double calcularValorInventario() {
        return precio * stock;
    }
    public void aplicarDescuento(double porcentaje) {
        double   descuento = precio * (porcentaje / 100);
        precio = precio - descuento ;
        System.out.println("Descuento de " + porcentaje + "% aplicado. Nuevo precio: " + precio);
    }
    public boolean hayDisponiblidad(){
        return stock > 0;
    }
    public String getNombre(){
        return nombre;
    }
    public double getPrecio(){
        return precio;
    }
    public int getStock(){
        return stock;
    }


}