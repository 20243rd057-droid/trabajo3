
class main {
public static void main(String[] args){
    producto producto1 = new producto("Laptop", 1500.00, 10);
    producto producto2 = new producto("Smartphone", 800.00, 20);
    producto producto3 = new producto("Tablet", 500.00, 15);
    producto1.mostrarInformacion();


    System.out.println("---------------------------------------------");
    System.out.println("Valor del inventario: " + producto1.calcularValorInventario());
    System.out.println("¿Hay disponibilidad? " + producto1.hayDisponiblidad());
    System.out.println();


    System.out.println("---------------------------------------------");
    producto2.mostrarInformacion();
    System.out.println("Valor del inventario: " + producto2.calcularValorInventario());
    System.out.println("¿Hay disponibilidad? " + producto2.hayDisponiblidad());
    System.out.println();


    System.out.println("---------------------------------------------");
    producto3.mostrarInformacion();
    System.out.println("Valor del inventario: " + producto3.calcularValorInventario());
    System.out.println("¿Hay disponibilidad? " + producto3.hayDisponiblidad());
    System.out.println();
    producto3.mostrarInformacion();

    System.out.println("Valor total inventario: $" + producto3.calcularValorInventario());
    System.out.println("Hay disponibilidad " + producto3.hayDisponiblidad());
    System.out.println();

    // Aplicar descuentos
    System.out.println("\n=== APLICANDO DESCUENTOS ===\n");
    producto1.aplicarDescuento(15); // 15% de descuento
    producto2.aplicarDescuento(10); // 10% de descuento
    System.out.println();

    // Mostrar información después del descuento
    System.out.println("=== INFORMACIÓN DESPUÉS DEL DESCUENTO ===\n");

    producto1.mostrarInformacion();
    System.out.println("Nuevo valor total inventario: $" + producto1.calcularValorInventario());
    System.out.println();

    producto2.mostrarInformacion();
    System.out.println("Nuevo valor total inventario: $" + producto2.calcularValorInventario());
    System.out.println();

    // Verificar disponibilidad con if
    System.out.println("\n=== VERIFICACIÓN DE DISPONIBILIDAD ===\n");

    if (producto1.hayDisponiblidad()) {
        System.out.println("✓ " + producto1.getNombre() + " está disponible en stock");
    } else {
        System.out.println("✗ " + producto1.getNombre() + " no está disponible");
    }

    if (producto2.hayDisponiblidad()) {
        System.out.println("✓ " + producto2.getNombre() + " está disponible en stock");
    } else {
        System.out.println("✗ " + producto2.getNombre() + " no está disponible");
    }

    if (producto3.hayDisponiblidad()) {
        System.out.println("✓ " + producto3.getNombre() + " está disponible en stock");
    } else {
        System.out.println("✗ " + producto3.getNombre() + " no está disponible");
    }

}
}