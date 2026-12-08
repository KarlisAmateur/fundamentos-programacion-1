package bot;

/* ============================================================
  LogicaBot.java  ->  LA LOGICA DE TU BOT (ESTE SI ES TUYO)

  Por ahora es un ECO: responde exactamente lo mismo que le
  escribas. Sirve para comprobar que tu bot ya quedo conectado
  y respondiendo en Telegram.

  Mas adelante, este metodo responder() es donde va la logica
  de tu integradora: pedirle los datos a tu API con ClienteApi
  y armar la respuesta.

============================================================*/

public class LogicaBot {

    // ClienteApi ya viene listo para cuando tu API exista:
    // con el vas a pedir datos (get) y a crear (post).
    private final ClienteApi api = new ClienteApi();

    static String[] nombresProductos = new String[30];
    static double[] preciosProductos = new double[30];
    static int[] existenciasProductos = new int[30];

    static int numPaso = 0;
    static int i = 0;
    static int indiceVenta = -1;

    public String responder(String mensaje) {
        if (mensaje == null) {
            return "";
        }

        if (mensaje.equalsIgnoreCase("menu") || mensaje.equalsIgnoreCase("hola")) {
            numPaso = 1;
            indiceVenta = -1;
            return menu();
        }

        if (numPaso == 0) {
            return "Escribe Hola/Menu para comenzar";
        }

        if (mensaje.equalsIgnoreCase("cancelar")) {
            numPaso = 1;
            indiceVenta = -1;
            return "\nSe detuvo la actividad\n" + menu();
        }

        if (numPaso == 1) {
            return verificarMenu(mensaje);
        } else if (numPaso == 2) {
            return agregarNombre(mensaje);
        } else if (numPaso == 3) {
            return agregarPrecio(mensaje);
        } else if (numPaso == 4) {
            return agregarExistencia(mensaje);
        } else if (numPaso == 5) {
            numPaso = 1;
            return buscarProducto(mensaje) + "\n\n" + menu();
        } else if (numPaso == 6) {
            return seleccionarProductoVenta(mensaje);
        } else if (numPaso == 7) {
            return venderProducto(mensaje);
        }

        return "Palabra o caracter incorrecto, intenta de nuevo";
    }

    public static String menu() {
        return "\n-MENÚ FUNCIONES-\n 1) Agregar producto\n 2) Mostrar inventario\n 3) Buscar producto\n 4) Vender\n 5) Reporte\n 6) Salir\n NOTA: Cancelar termina la actividad que estas haciendo y regresa al menu\n Selecciona una opcion:";
    }

    public static String verificarMenu(String opcion) {
        if (opcion.equalsIgnoreCase("1") || opcion.equalsIgnoreCase("agregar producto")) {
            if (i >= 30) {
                return "Inventario lleno. Ya no caben mas productos.\n\n" + menu();
            }
            numPaso = 2;
            return "Introduzca el nombre del nuevo producto:";
        } else if (opcion.equalsIgnoreCase("2") || opcion.equalsIgnoreCase("mostrar inventario")) {
            return "-INVENTARIO-\n" + mostrarInventario() + "\n\n" + menu();
        } else if (opcion.equalsIgnoreCase("3") || opcion.equalsIgnoreCase("buscar producto")) {
            if (i == 0) {
                return "El inventario esta vacio\n\n" + menu();
            }
            numPaso = 5;
            return "¿Cual es el producto a buscar?";
        } else if (opcion.equalsIgnoreCase("4") || opcion.equalsIgnoreCase("vender")) {
            if (i == 0) {
                return "El inventario esta vacio\n\n" + menu();
            }
            numPaso = 6;
            return "¿Cual es el producto que desea vender?";
        } else if (opcion.equalsIgnoreCase("5") || opcion.equalsIgnoreCase("reporte")) {
            return "-REPORTE-\n" + reporteInventario() + "\n\n" + menu();
        } else if (opcion.equalsIgnoreCase("6") || opcion.equalsIgnoreCase("salir")) {
            numPaso = 0;
            indiceVenta = -1;
            return "¡Hasta luego! Ya no respondere a las opciones hasta que escribas Hola o Menu.";
        }
        return "Opcion no valida. Escribe un numero del 1 al 6 o Menu.";
    }

    public static String agregarNombre(String nombre) {
        System.out.println(nombre);
        if (nombre.equals("") || nombre.length()==1) {
            return "El nombre no puede estar vacio. Introduzca el nombre del nuevo producto:";
        }
        nombresProductos[i] = nombre;
        numPaso = 3;
        return "Introduzca el precio de " + nombresProductos[i] + " (mayor a 0):";
    }

    public static String agregarPrecio(String precio) {
        double precioDecimal;
        try {
            precioDecimal = Double.parseDouble(precio);
        } catch (NumberFormatException e) {
            return "Precio no valido. Introduzca el precio de " + nombresProductos[i] + " (mayor a 0):";
        }

        if (precioDecimal <= 0) {
            return "El precio debe de ser mayor a 0. Intentelo de nuevo:";
        }

        preciosProductos[i] = precioDecimal;
        numPaso = 4;
        return "Introduzca la existencia de " + nombresProductos[i] + " (igual o mayor a 0):";
    }

    public static String agregarExistencia(String existencia) {
        int existenciaEntero;
        try {
            existenciaEntero = Integer.parseInt(existencia);
        } catch (NumberFormatException e) {
            return "Existencia no valida. Introduzca la existencia de " + nombresProductos[i] + " (igual o mayor a 0):";
        }

        if (existenciaEntero < 0) {
            return "La existencia debe ser mayor o igual a 0. Intentelo de nuevo:";
        }

        existenciasProductos[i] = existenciaEntero;
        String mensajeGuardado = "Producto guardado: " + nombresProductos[i]+" | Precio: $"+preciosProductos[i]+" | Existencia: " + existenciasProductos[i];
        i++;
        numPaso = 1;
        return mensajeGuardado + "\n\n" + menu();
    }

    public static String mostrarInventario() {
        if (i == 0) {
            return "El inventario esta vacio";
        }

        String lista = "";
        for (int posicion = 0; posicion < i; posicion++) {
            lista = lista+(posicion+1)+") "+nombresProductos[posicion]+" | $" + preciosProductos[posicion]+" | Existencia: " + existenciasProductos[posicion] + "\n";
        }
        return lista;
    }


    public static String buscarProducto(String productoBuscado) {
        for (int j = 0; j < i; j++) {
            if (nombresProductos[j].equalsIgnoreCase(productoBuscado)) {
                return "Producto encontrado:\n"+(j + 1) + ") " + nombresProductos[j]+" | Precio: $" + preciosProductos[j]+" | Existencia: " + existenciasProductos[j];
            }
        }
        return "Este producto no esta en el inventario";
    }

    public static String seleccionarProductoVenta(String productoBuscado) {
        for (int j = 0; j < i; j++) {
            if (nombresProductos[j].equalsIgnoreCase(productoBuscado)) {
                indiceVenta = j;
                numPaso = 7;
                return "¿Cuantas piezas de " + nombresProductos[j] + " se van a vender?";
            }
        }
        numPaso = 1;
        return "El producto no existe en el inventario\n\n" + menu();
    }

    public static String venderProducto(String cantidadTexto) {
        int cantidad;
        try {
            cantidad = Integer.parseInt(cantidadTexto);
        } catch (NumberFormatException e) {
            return "Cantidad no valida. Escribe un numero entero:";
        }

        if (cantidad <= 0) {
            return "La cantidad a vender debe ser mayor a 0. Intenta de nuevo:";
        }

        int disponibles = existenciasProductos[indiceVenta];
        String nombreProd = nombresProductos[indiceVenta];

        if (cantidad > disponibles) {
            numPaso = 1;
            indiceVenta = -1;
            return "No alcanza la existencia. Solo quedan " + disponibles + " piezas de " + nombreProd + ". No se realizo la venta.\n\n" + menu();
        }

        existenciasProductos[indiceVenta] = disponibles - cantidad;
        int restantes = existenciasProductos[indiceVenta];
        numPaso = 1;
        indiceVenta = -1;
        return "Venta realizada. Quedan " + restantes + " piezas de " + nombreProd + ".\n\n" + menu();
    }

    public static String reporteInventario() {
        if (i == 0) {
            return "El inventario esta vacio";
        }

        double valorTotal = 0;
        int posMasCaro = 0;

        for (int j = 0; j < i; j++) {
            valorTotal = valorTotal + (preciosProductos[j] * existenciasProductos[j]);
            if (preciosProductos[j] > preciosProductos[posMasCaro]) {
                posMasCaro = j;
            }
        }

        return "Valor total del inventario: $" + valorTotal
                + "\nProducto mas caro: " + nombresProductos[posMasCaro]
                + " ($" + preciosProductos[posMasCaro] + ")";
    }
}