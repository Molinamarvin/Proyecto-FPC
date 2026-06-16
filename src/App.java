
import java.util.Scanner;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/*CLAVE 05 FUNDAMENTOS DE PROGRAMACION GT17 GRUPO 10
El sistema debe leer un archivo .txt el cual en su ejecución debera:
1.Mostrar el archivo original
2.Ordenar mediante quicksort en base al monto
3.Buscar clientes por codigo
4.Registrar nuevos consumos
5.Mostrar cliente con mayor consumo electrico
6.Mostrar consumo promedio por departamento
7.Mostrar total recaudadopor mes
8.Mostrar porcentaje de clientes por tipo de tarifa
9.Mostrar el mes con mayor consumo registrado
10.Mostrar los clientes con mayor monto a pagar 

Autores
Marvin Francisco Molina Martínez MM26010
Isaí Alexander Mejía Medrano MM26050
Osiris Valeria Portillo Torres PT25009
Jennifer Alexandra Rivera Rodríguez RR26033
*/

public class App {
    //DECLARACION DE CONSTANTES
    static final double TARIFA_RESIDENCIAL = 0.13;
    static final double TARIFA_COMERCIAL = 0.24;
    static final double TARIFA_INDUSTRIAL = 0.10;
    public static void main(String[] args) throws Exception {
        //INICIALIZACION DE VARIABLES
        Scanner sc = new Scanner(System.in);
        String [] codigoCliente = new String[300];
        String [] tarifa = new String[300];
        double [] kConsumo = new double[300];
        String [] mes = new String[300];
        int [] anio = new int[300];
        String [] departamento = new String[300];
        String [] municipio = new String[300];
        String nombreCompleto = ""; 
        String clientes [] = new String[300];
        double [] monto =  new double[300];
        String valorO;
        int opcion;
        int cantidad = LeerDatosArchivo(tarifa, mes, codigoCliente, anio, departamento,municipio, kConsumo, clientes, monto);
        double suma = 0;

        //Inicio del menú de selección y validación de dato ingresado
        do {
        System.out.println("\n--- SISTEMA DE CONTROL DE CONSUMO ELECTRICO ---");
        do{
        System.out.println("\n1. Mostrar archivo original\n2. Ordenar clientes por monto a pagar utilizando QuickSort Menor a Mayor\n3. Buscar cliente por numero\n4. Registrar nuevos consumos\n5. Mostrar el cliente con mayor consumo electrico\n6. Mostrar consumo promedio por departamento\n7. Mostrar total recaudado por mes\n8. Mostrar porcentaje de clientes por tipo de tarifa\n9. Mostrar el mes con mayor consumo registrado\n10. Mostrar los clientes con mayor monto a pagar\n11. Salir");
        
        System.out.println("Seleccione la opcion deseada:\n");
        valorO = sc.nextLine();
            try{
                opcion = Integer.parseInt(valorO);
            }catch(Exception e){
                opcion=12;
                System.out.println("---------Debe ingresar unicamente numeros--------");
                System.out.println("--------Intente nuevamente------------------------");
            }
        
            if (opcion<0){
                System.out.println("-------Debe ingresar unicamente numeros positivos--------");
            }
        }while(opcion<1 || opcion>11);

        LeerDatosArchivo(tarifa, mes, codigoCliente, anio, departamento, municipio,kConsumo, clientes, monto);
        //Switch para evaluar la acción a realizar
        switch (opcion) {
            case 1:
                cantidad = LeerDatosArchivo(tarifa, mes, codigoCliente, anio, departamento,municipio, kConsumo, clientes, monto); 
                LeerDatosArchivo(tarifa,mes, codigoCliente, anio, departamento,municipio, kConsumo, clientes, monto);
                ImprimirDatos(codigoCliente, clientes, departamento,municipio, tarifa, kConsumo, mes, anio, monto, cantidad);
            break;
            case 2:
                LeerDatosArchivo(tarifa, mes, codigoCliente, anio, departamento,municipio, kConsumo, clientes, monto);
                cantidad = LeerDatosArchivo(tarifa, mes, codigoCliente, anio, departamento,municipio, kConsumo, clientes, monto);
                QuickSort(tarifa, mes, codigoCliente, anio, departamento,municipio, kConsumo, clientes, monto, 0, cantidad-1);
                ImprimirDatos(codigoCliente, clientes, departamento,municipio, tarifa, kConsumo, mes, anio, monto, cantidad);

            break;

            case 3:
                cantidad = LeerDatosArchivo(tarifa, mes, codigoCliente, anio, departamento,municipio, kConsumo, clientes, monto);
                LeerDatosArchivo(tarifa, mes, codigoCliente, anio, departamento,municipio, kConsumo, clientes, monto);
                System.out.println("Ingrese el codigo de cliente a buscar:\n");
                String codigoB = sc.nextLine();
                
                
                int encontrar =Buscar(codigoB, codigoCliente, cantidad);
                if (encontrar!=-1){
                    System.out.println("-----Registro Encontrado------");
                    System.out.println("-------------------------------------------------------------------------------------------------------------------------------------------------------");
                    System.out.printf("%-10s %-35s %-15s %-25s %-15s %-25s %-15s %-10s %-15s%n","CODIGO", "NOMBRE", "DEPARTAMENTO", "MUNICIPIO", "TARIFA","KILOVATIOS CONSUMIDOS", "MES", "AÑO", "MONTO");
                    System.out.println("-------------------------------------------------------------------------------------------------------------------------------------------------------");
                    System.out.printf("%-10s %-35s %-15s %-25s %-15s %-25.2f %-15s %-10d $%-14.2f%n", codigoCliente[encontrar], clientes[encontrar], departamento[encontrar], municipio[encontrar], tarifa[encontrar], kConsumo[encontrar], mes[encontrar], anio[encontrar], monto[encontrar]);
                }else{
                    System.out.println("El registro no se encuentra guardado");
                }
            break;
            case 4:
                EntradaDatos(sc, tarifa, mes, codigoCliente, anio, departamento, municipio, kConsumo, nombreCompleto, clientes, cantidad, monto);
                GuardarOrden(sc, codigoCliente, clientes, departamento,municipio, tarifa, kConsumo, mes, anio, monto, cantidad);
                LeerDatosArchivo(tarifa, mes, codigoCliente, anio, departamento, municipio, kConsumo, clientes, monto);
                break;

            case 5:
                LeerDatosArchivo(tarifa, mes, codigoCliente, anio, departamento, municipio, kConsumo, clientes, monto);
                int indice=ClienteMayor(monto, cantidad);
                System.out.println("El cliente con mayor monto a pagar es:");
                System.out.println("-------------------------------------------------------------------------------------------------------------------------------------------------------");
                System.out.printf("%-10s %-35s %-15s %-25s %-15s %-25s %-15s %-10s %-15s%n","CODIGO", "NOMBRE", "DEPARTAMENTO", "MUNICIPIO", "TARIFA","KILOVATIOS CONSUMIDOS", "MES", "AÑO", "MONTO");
                System.out.println("-------------------------------------------------------------------------------------------------------------------------------------------------------");
                System.out.printf("%-10s %-35s %-15s %-25s %-15s %-25.2f %-15s %-10d $%-14.2f%n", codigoCliente[indice], clientes[indice], departamento[indice], municipio[indice], tarifa[indice], kConsumo[indice], mes[indice], anio[indice], monto[indice]);
                
                break;

            case 6:
                LeerDatosArchivo(tarifa, mes, codigoCliente, anio, departamento,municipio, kConsumo, clientes, monto);
                PromedioDepartamento(cantidad, departamento, monto, suma);
                break;

            case 7:
                LeerDatosArchivo(tarifa, mes, codigoCliente, anio, departamento,municipio, kConsumo, clientes, monto);
                TotalRecaudado(cantidad, departamento, monto);
                break;
            
            case 8:
                LeerDatosArchivo(tarifa, mes, codigoCliente, anio, departamento,municipio, kConsumo, clientes, monto);
                PorcentajeTarifas(tarifa, cantidad);
                break;

            case 9:
                LeerDatosArchivo(tarifa, mes, codigoCliente, anio, departamento,municipio, kConsumo, clientes, monto);
                MayorMes(cantidad, mes, monto);
                break;
            
            case 10:
                LeerDatosArchivo(tarifa, mes, codigoCliente, anio, departamento, municipio, kConsumo, clientes, monto);
                ClientesMayorMonto(codigoCliente, clientes, departamento,municipio, tarifa, kConsumo, mes, anio, monto, cantidad);
                break;
            
            case 11:
                System.out.println("Gracias por utilizar el sistema de control de consumo eléctrico.");
                break;
            default:
                System.out.println("Opcion seleccionada no valida.Intente nuevamente");
                break;
        }
        if (opcion == 11) {
            System.out.println("Saliendo del programa...");
            break;
        }
        boolean continuar = Salida(sc);
        if (!continuar) {
            System.out.println("Gracias por usar el sistema de consumo electrico");
            System.out.println("Saliendo del programa...");
            break;
        }
        
    }while(opcion!=11);
        sc.close();
    }

    public static void GuardarOrden(Scanner sc, String [] codigoCliente, String [] clientes, String [] departamento,String[] municipio, String [] tarifa, double [] kConsumo, String [] mes, int [] anio, double [] monto, int cantidad){

        //Método para preguntar al usuario si desea guardar las acciones realizadas en el archivo
        System.out.println("Desea guardar la accion realizada? Escriba 'S' para guardar o cualquier otra letra para no guardar:");
        String respuesta = sc.nextLine().toUpperCase();
        if (respuesta.equals("S")) {
            EscribirDatos(codigoCliente, clientes, departamento, municipio, tarifa, kConsumo, mes, anio, monto, cantidad);
            System.out.println("--------El archivo ha sido actualizado----------------");
        }

    }

    public static boolean Salida(Scanner sc){
        //Método booleano para verificar si el usuario desea salir del programa 
        System.out.println("\n¿Desea realizar otra operación? Escriba 'S' para continuar o cualquier otra letra para salir:");
        String respuesta = sc.nextLine().trim().toUpperCase();
        return respuesta.equals("S");
    }

    public static boolean EsNombre(String nombreCompleto){
        //Método enfocado a dividir el nombre ingresado y validar que cumpla las restricciones de nombre
        String noValido="0123456789.*[!@#$%^&*()_+\\\\-=\\\\[\\\\]{};':\\\"\\\\\\\\|,.<>/?].*";
        String [] nombre = nombreCompleto.split(" ");
        if(nombre.length==1){
            return false;
        }
        for( int i=0; i < nombre.length; i++ ){
            String s[]=nombre[i].split("");  
            for( int j=0; j < s.length; j++ ){          
            if(noValido.contains(s[j])){
                //En caso un nombre o apellido ingresado por el usuario contenga lo restringido en la variable noValido retornará ¨falso¨
                return false;
            }
        }
            } 
        return true;
    }

    public static void EntradaDatos(Scanner sc, String [] tarifa, String [] mes, String [] codigoCliente, int []anio, String [] departamento, String[] municipio, double [] kConsumo, String nombreCompleto, String clientes [], int cantidad, double[] monto){
        //Método enfocado a registrar los datos de un nuevo consumo
            int valor, tarifas, municipioOpcion;
            double valorD;
            String valorS, res;
            boolean existe;

            do {
                //Validación de nombre completo mediante método EsNombre
                System.out.print("Ingrese nombre completo del cliente: \n");
                nombreCompleto = sc.nextLine();

                if(!EsNombre(nombreCompleto)){
                    System.out.println("\n----------El nombre debe estar compuesto unicamente por letras-------------");
                }


            }while (!EsNombre(nombreCompleto)); 
                
                    
                if (nombreCompleto.trim().isEmpty()) { //trim(): elimina espacios en blanco al inicio y final de la cadena.
                System.out.println("El nombre no puede estar vacío. Intente nuevamente.");
            } 
                else if (nombreCompleto.matches("\\d+")) { //verifica si ingreso solo números
                System.out.println("El nombre no puede conformarse solo por números. Intente nuevamente.");
            } //!nombreCompleto.chars().allMatch(Character::isLetter) && !nombreCompleto.matches("\\d+")
                else if (!EsNombre(nombreCompleto)) {
                System.out.println("El nombre no puede contener otros caracteres. Intente nuevamente.");
            }    
                else if (nombreCompleto.length() <= 2) {
                System.out.println("El nombre debe tener al menos 3 caracteres. Intente nuevamente.");
            } 
                else if (nombreCompleto.length() > 50) {
                System.out.println("El nombre no puede tener más de 50 caracteres. Intente nuevamente.");
            } 
                else {
                clientes[cantidad] = nombreCompleto; // Almacena el nombre completo en el arreglo clientes
                System.out.println("El nombre completo ingresado es: " + clientes[cantidad]); // Mensaje de éxito
                }

            do {
            System.out.println("Ingrese el codigo del cliente compuesto por 3 digitos (positivos)");
            valorS= sc.nextLine();
            //Ingreso y valicación de codigo correlativo de cliente mientras sea 3 digitos y no exista un registro con el mismo codigo

            existe = Buscar(valorS, codigoCliente, cantidad) != -1;
            if(existe){
                System.out.println("\nEl codigo " + valorS + " ya existe");
                System.out.println("----------Ingrese nuevamente---------");
            }
            
            }while(valorS.length() != 3 || !valorS.matches("\\d{3}")|| existe);
            codigoCliente[cantidad] = valorS;//asignación de valor en vector 

            do{
            System.out.println("Ingrese la tarifa del cliente codigo:" + codigoCliente[cantidad] + "\n1. Residencial \n2. Comercial \n3. Industrial");
            res= sc.nextLine();
            try {
                //Mediante try se valida que el usuario no ingrese otro elemento y de error al convertir a entero
                    tarifas = Integer.parseInt(res);
                } catch (Exception e) {
                    tarifas=4;
                    System.out.println("---------Debe ingresar unicamente numeros--------");
                    System.out.println("--------Intente nuevamente------------------------");
                    
                }
            switch (tarifas) {
                case 1:
                    tarifa[cantidad] = "Residencial";
                    break;
                case 2:
                    tarifa[cantidad] = "Comercial";
                    break;
                case 3:
                    tarifa[cantidad] = "Industrial";
                    break;
                default:
                    System.out.println("Opción no válida. Ingrese nuevamente.");
                    break;
            }
            }while(tarifas<=0 || tarifas>3);

            do {
                System.out.println("Ingrese el mes del consumo del cliente codigo:" + codigoCliente[cantidad] + "\n1. Enero \n2. Febrero \n3. Marzo \n4. Abril \n5. Mayo \n6. Junio \n7. Julio \n8. Agosto \n9. Septiembre \n10. Octubre \n11. Noviembre \n12. Diciembre");
                res = sc.nextLine();
                try {
                    valor = Integer.parseInt(res);
                } catch (Exception e) {
                    valor=14;
                    System.out.println("---------Debe ingresar unicamente numeros--------");
                    System.out.println("--------Intente nuevamente------------------------");
                    
                }
                switch (valor) {
                case 1:
                    mes[cantidad] = "Enero";
                    break;
                case 2:
                    mes[cantidad] = "Febrero";
                    break;
                case 3:
                    mes[cantidad] = "Marzo";
                    break;
                case 4:
                    mes[cantidad] = "Abril";
                    break;
                case 5:
                    mes[cantidad] = "Mayo";
                    break;
                case 6:
                    mes[cantidad] = "Junio";
                    break;
                case 7:
                    mes[cantidad] = "Julio";
                    break;
                case 8:
                    mes[cantidad] = "Agosto"  ;
                    break;
                case 9:
                    mes[cantidad] = "Septiembre";
                    break;
                case 10:
                    mes[cantidad] = "Octubre";
                    break;
                case 11:
                    mes[cantidad] = "Noviembre";
                    break;
                case 12:
                    mes[cantidad] = "Diciembre";
                    break;
                default:
                    System.out.println("---------------------Opción no válida. Ingrese nuevamente.--------\n");
                    break;
            }
            }while(valor<=0 || valor>=13);

            do {
                System.out.println("Ingrese el año del consumo del cliente codigo:" + codigoCliente[cantidad]);
                res = sc.nextLine();
                try {
                    valor = Integer.parseInt(res);
                } catch (Exception e) {
                    valor=0;
                    System.out.println("---------Debe ingresar unicamente numeros--------");
                    System.out.println("--------Intente nuevamente------------------------");
                    
                }

                if (valor<0){
                    System.out.println("El año ingresado debe ser mayor a 0");
                }

                if(valor<2000){
                    valor=0;
                    System.out.println("--------------Tiene que ingresar un año valido a partir de los 2000------------");
                    System.out.println("--------------Intente nuevamente------------------------");
                }

                if(valor>2026){
                    valor=0;
                    System.out.println("-------------El año ingresado no puede exceder al año vigente----------------");
                    System.out.println("-------------Intente nuevamente------------------------");
                }
            }while(valor<=0);
            anio[cantidad] = valor;

            do {
                System.out.println("\nIngrese el departamento del cliente codigo:" + codigoCliente[cantidad] + "\n1 = Ahuachapán\n2 = Santa Ana\n3 = Sonsonate\n4 = La Libertad\n5 = Chalatenango\n6 = San Salvador\n7 = Cuscatlán\n8 = La Paz\n9 = Cabañas\n10 = San Vicente\n11 = Usulután\n12 = San Miguel\n13 = Morazán\n14 = La Unión\n");
                res = sc.nextLine();
                try {
                    valor = Integer.parseInt(res);
                } catch (Exception e) {
                    valor=15;
                    System.out.println("---------Debe ingresar unicamente numeros--------");
                    System.out.println("--------Intente nuevamente------------------------");
                    
                }

                switch (valor) {
                case 1:
                    departamento[cantidad] = "Ahuachapán";
                    break;
                case 2:
                    departamento[cantidad] = "Santa Ana";
                    break;
                case 3:
                    departamento[cantidad] = "Sonsonate";
                    break;
                case 4:
                    departamento[cantidad] = "La Libertad";
                    break;
                case 5:
                    departamento[cantidad] = "Chalatenango";
                    break;
                case 6:
                    departamento[cantidad] = "San Salvador";
                    break;
                case 7:
                    departamento[cantidad] = "Cuscatlán";
                    break;
                case 8:
                    departamento[cantidad] = "La Paz";
                    break;
                case 9:
                    departamento[cantidad] = "Cabañas";
                    break;
                case 10:
                    departamento[cantidad] = "San Vicente";
                    break;
                case 11:
                    departamento[cantidad] = "Usulután";
                    break;
                case 12:
                    departamento[cantidad] = "San Miguel";
                    break;
                case 13:
                    departamento[cantidad] = "Morazán";
                    break;
                case 14:
                    departamento[cantidad] = "La Unión";
                    break;
                default:
                    System.out.println("Opción no válida. Ingrese nuevamente.");
                    break;
                }
            }while(valor<=0 || valor>14);
            
            do {
                System.out.println("\nIngrese el municipio del cliente codigo:" + codigoCliente[cantidad]);

                switch (departamento[cantidad]) {
                    case "Ahuachapán":
                        System.out.println("1. Ahuachapán Norte\n2. Ahuachapán Centro\n3. Ahuachapán Sur");
                        break;
                    case "Santa Ana":
                        System.out.println("1. Santa Ana Norte\n2. Santa Ana Centro\n3. Santa Ana Este\n4. Santa Ana Oeste");
                        break;
                    case "Sonsonate":
                        System.out.println("1. Sonsonate Norte\n2. Sonsonate Centro\n3. Sonsonate Este\n4. Sonsonate Oeste");
                        break;
                    case "La Libertad":
                        System.out.println("1. La Libertad Norte\n2. La Libertad Centro\n3. La Libertad Oeste\n4. La Libertad Este\n5. La Libertad Costa\n6. La Libertad Sur");
                        break;
                    case "Chalatenango":
                        System.out.println("1. Chalatenango Norte\n2. Chalatenango Centro\n3. Chalatenango Sur");
                        break;
                    case "San Salvador":
                        System.out.println("1. San Salvador Norte\n2. San Salvador Oeste\n3. San Salvador Este\n4. San Salvador Centro\n5. San Salvador Sur");
                        break;
                    case "Cuscatlán":
                        System.out.println("1. Cuscatlán Norte\n2. Cuscatlán Sur");
                        break;
                    case "La Paz":
                        System.out.println("1. La Paz Oeste\n2. La Paz Centro\n3. La Paz Este");
                        break;
                    case "Cabañas":
                        System.out.println("1. Cabañas Este\n2. Cabañas Oeste");
                        break;
                    case "San Vicente":
                        System.out.println("1. San Vicente Norte\n2. San Vicente Sur");
                        break;
                    case "Usulután":
                        System.out.println("1. Usulután Norte\n2. Usulután Este\n3. Usulután Oeste");
                        break;
                    case "San Miguel":
                        System.out.println("1. San Miguel Norte\n2. San Miguel Centro\n3. San Miguel Oeste");
                        break;
                    case "Morazán":
                        System.out.println("1. Morazán Norte\n2. Morazán Sur");
                        break;
                    case "La Unión":
                        System.out.println("1. La Unión Norte\n2. La Unión Sur");
                        break;
                }

                res = sc.nextLine();

                try {
                    municipioOpcion = Integer.parseInt(res);
                } catch (Exception e) {
                    municipioOpcion = 0;
                    System.out.println("------------Debe ingresar únicamente números.---------------");
                }

                switch (departamento[cantidad]) {
                    case "Ahuachapán":
                        switch (municipioOpcion) {
                            case 1: 
                            municipio[cantidad] = "Ahuachapán Norte"; 
                            break;
                            case 2: 
                            municipio[cantidad] = "Ahuachapán Centro"; 
                            break;
                            case 3: 
                            municipio[cantidad] = "Ahuachapán Sur"; 
                            break;
                            default: 
                            municipio[cantidad] = ""; 
                            break;
                        }
                        break;

                    case "Santa Ana":
                        switch (municipioOpcion) {
                            case 1: 
                            municipio[cantidad] = "Santa Ana Norte"; 
                            break;
                            case 2: 
                            municipio[cantidad] = "Santa Ana Centro"; 
                            break;
                            case 3: 
                            municipio[cantidad] = "Santa Ana Este"; 
                            break;
                            case 4: 
                            municipio[cantidad] = "Santa Ana Oeste"; 
                            break;
                            default: 
                            municipio[cantidad] = ""; 
                            break;
                        }
                        break;

                    case "Sonsonate":
                        switch (municipioOpcion) {
                            case 1: 
                            municipio[cantidad] = "Sonsonate Norte"; 
                            break;
                            case 2: 
                            municipio[cantidad] = "Sonsonate Centro"; 
                            break;
                            case 3:
                            municipio[cantidad] = "Sonsonate Este"; 
                            break;
                            case 4: 
                            municipio[cantidad] = "Sonsonate Oeste"; 
                            break;
                            default: 
                            municipio[cantidad] = ""; 
                            break;
                        }
                        break;

                    case "La Libertad":
                        switch (municipioOpcion) {
                            case 1: 
                            municipio[cantidad] = "La Libertad Norte"; 
                            break;
                            case 2: 
                            municipio[cantidad] = "La Libertad Centro"; 
                            break;
                            case 3: 
                            municipio[cantidad] = "La Libertad Oeste"; 
                            break;
                            case 4: 
                            municipio[cantidad] = "La Libertad Este"; 
                            break;
                            case 5: 
                            municipio[cantidad] = "La Libertad Costa"; 
                            break;
                            case 6: 
                            municipio[cantidad] = "La Libertad Sur"; 
                            break;
                            default: 
                            municipio[cantidad] = ""; 
                            break;
                        }
                        break;

                    case "Chalatenango":
                        switch (municipioOpcion) {
                            case 1: 
                            municipio[cantidad] = "Chalatenango Norte"; 
                            break;
                            case 2: 
                            municipio[cantidad] = "Chalatenango Centro"; 
                            break;
                            case 3: 
                            municipio[cantidad] = "Chalatenango Sur"; 
                            break;
                            default: 
                            municipio[cantidad] = ""; 
                            break;
                        }
                        break;

                    case "San Salvador":
                        switch (municipioOpcion) {
                            case 1: 
                            municipio[cantidad] = "San Salvador Norte"; 
                            break;
                            case 2: 
                            municipio[cantidad] = "San Salvador Oeste"; 
                            break;
                            case 3: 
                            municipio[cantidad] = "San Salvador Este"; 
                            break;
                            case 4: 
                            municipio[cantidad] = "San Salvador Centro"; 
                            break;
                            case 5: 
                            municipio[cantidad] = "San Salvador Sur"; 
                            break;
                            default: 
                            municipio[cantidad] = ""; break;
                        }
                        break;

                    case "Cuscatlán":
                        switch (municipioOpcion) {
                            case 1: 
                            municipio[cantidad] = "Cuscatlán Norte"; 
                            break;
                            case 2: 
                            municipio[cantidad] = "Cuscatlán Sur"; 
                            break;
                            default: 
                            municipio[cantidad] = ""; 
                            break;
                        }
                        break;

                    case "La Paz":
                        switch (municipioOpcion) {
                            case 1: 
                            municipio[cantidad] = "La Paz Oeste"; 
                            break;
                            case 2: 
                            municipio[cantidad] = "La Paz Centro"; 
                            break;
                            case 3: 
                            municipio[cantidad] = "La Paz Este"; 
                            break;
                            default: 
                            municipio[cantidad] = ""; 
                            break;
                        }
                        break;

                    case "Cabañas":
                        switch (municipioOpcion) {
                            case 1: 
                            municipio[cantidad] = "Cabañas Este"; 
                            break;
                            case 2: 
                            municipio[cantidad] = "Cabañas Oeste"; 
                            break;
                            default: 
                            municipio[cantidad] = ""; 
                            break;
                        }
                        break;

                    case "San Vicente":
                        switch (municipioOpcion) {
                            case 1: 
                            municipio[cantidad] = "San Vicente Norte"; 
                            break;
                            case 2: 
                            municipio[cantidad] = "San Vicente Sur"; 
                            break;
                            default: 
                            municipio[cantidad] = ""; 
                            break;
                        }
                        break;

                    case "Usulután":
                        switch (municipioOpcion) {
                            case 1: 
                            municipio[cantidad] = "Usulután Norte"; 
                            break;
                            case 2: 
                            municipio[cantidad] = "Usulután Este"; 
                            break;
                            case 3: 
                            municipio[cantidad] = "Usulután Oeste"; 
                            break;
                            default: 
                            municipio[cantidad] = ""; 
                            break;
                        }
                        break;

                    case "San Miguel":
                        switch (municipioOpcion) {
                            case 1: 
                            municipio[cantidad] = "San Miguel Norte"; 
                            break;
                            case 2: 
                            municipio[cantidad] = "San Miguel Centro"; 
                            break;
                            case 3: 
                            municipio[cantidad] = "San Miguel Oeste"; 
                            break;
                            default: 
                            municipio[cantidad] = ""; 
                            break;
                        }
                        break;

                    case "Morazán":
                        switch (municipioOpcion) {
                            case 1: 
                            municipio[cantidad] = "Morazán Norte"; 
                            break;
                            case 2: 
                            municipio[cantidad] = "Morazán Sur"; 
                            break;
                            default: 
                            municipio[cantidad] = ""; 
                            break;
                        }
                        break;

                    case "La Unión":
                        switch (municipioOpcion) {
                            case 1: 
                            municipio[cantidad] = "La Unión Norte"; 
                            break;
                            case 2: 
                            municipio[cantidad] = "La Unión Sur"; 
                            break;
                            default: 
                            municipio[cantidad] = ""; 
                            break;
                        }
                        break;
                }

                if (municipio[cantidad].equals("")) {
                    System.out.println("Opción de municipio no válida. Intente nuevamente.");
                }

            } while (municipio[cantidad].equals(""));

            do {
            System.out.println("Ingrese el consumo en kilovatios del cliente codigo:"+ codigoCliente[cantidad]);
            res = sc.nextLine();
                try {
                    valorD = Double.parseDouble(res);
                } catch (Exception e) {
                    valorD=0;
                    System.out.println("--------Intente nuevamente------------------------");
                    
                }
                if (valorD<0){
                    System.out.println("Debe ingresar unicamente numeros positivos");
                }
            }while(valorD<=0);
            kConsumo[cantidad]= valorD;

            System.out.println("El monto a pagar por el cliente sera de: $" + String.format("%.2f",CalcularMonto(tarifas, valorD)));
            monto[cantidad]= CalcularMonto(tarifas, valorD);
    }



    public static int LeerDatosArchivo(String [] tarifa, String [] mes, String [] codigoCliente, int []anio, String [] departamento, String[] municipio, double [] kConsumo, String [] clientes, double [] monto){
        int indice = 0;
        FileReader fr = null;
        //Método de lectura de archivo y asignacion en vectores paralelos

        try{
            File f= new File("DatosDePrueba.txt");
            fr = new FileReader(f);
            BufferedReader bf = new BufferedReader(fr);
            try {
                String linea = bf.readLine();
                linea = bf.readLine();
                linea = bf.readLine();
                linea = bf.readLine();
                while (linea != null){
                    String [] lineaTotal = linea.split("\t\t");
                    codigoCliente[indice] = lineaTotal[0];
                    clientes[indice] = lineaTotal[1];
                    departamento[indice] = lineaTotal[2];
                    municipio[indice] = lineaTotal[3];
                    tarifa[indice] = lineaTotal[4];
                    kConsumo[indice] = Double.parseDouble(lineaTotal[5]);
                    mes[indice] = lineaTotal[6];
                    anio[indice] = Integer.parseInt(lineaTotal[7]);
                    monto[indice] = Double.parseDouble(lineaTotal[8]);
                    indice++;
                    linea = bf.readLine();
                }
            } catch (IOException ex){
                ex.printStackTrace();
                System.out.println("-----No se pudo leer el archivo-----------");
            }
        } catch (FileNotFoundException ex){
            System.out.println("----------------------------Archivo no encontrado------------------------------------");
        } finally {
            try {
                if (fr != null) {
                    fr.close();
                }
            } catch (IOException ex){
                System.out.println("Error al cerrar el archivo");
            }
        }
    return indice;
    }

    public static void ImprimirDatos(String [] codigoCliente, String [] clientes, String [] departamento, String[] municipio, String [] tarifa, double [] kConsumo, String [] mes, int [] anio, double [] monto, int cantidad){
        int i=0;
        // Imprimir el encabezado con anchos fijos
        System.out.println("-------------------------------------------------------------------------------------------------------------------------------------------------------");
        System.out.printf("%-10s %-35s %-15s %-25s %-15s %-25s %-15s %-10s %-15s%n","CODIGO", "NOMBRE", "DEPARTAMENTO", "MUNICIPIO", "TARIFA","KILOVATIOS CONSUMIDOS", "MES", "AÑO", "MONTO");
        System.out.println("-------------------------------------------------------------------------------------------------------------------------------------------------------");
        
        // Imprimir cada fila respetando los mismos anchos del encabezado
        while(codigoCliente[i]!=null){
            
            System.out.printf("%-10s %-35s %-15s %-25s %-15s %-25.2f %-15s %-10d $%-14.2f%n", codigoCliente[i], clientes[i], departamento[i], municipio[i], tarifa[i], kConsumo[i], mes[i], anio[i], monto[i]);
            i++;
        }
    }


    public static void EscribirDatos(String [] codigoCliente, String [] clientes, String [] departamento, String [] municipio, String [] tarifa, double [] kConsumo, String [] mes, int [] anio, double [] monto, int cantidad){
        cantidad++;
        FileWriter fw = null;
        //Método enfocado a escribir datos de vectores en el archivo
        try{
            File f = new File("DatosDePrueba.txt");
            fw = new FileWriter(f);
            BufferedWriter bw = new BufferedWriter(fw);

            bw.write("-------------------------------------------------------------------------------------------------------------------------------------------------------");
            bw.newLine();
            bw.write("CODIGO\t\tNOMBRE\t\tDEPARTAMENTO\t\tMUNICIPIO\t\tTIPO DE TARIFA\t\tKILOVATIOS CONSUMIDOS\t\tMES\t\tAÑO\t\tMONTO A PAGAR");
            bw.newLine();
            bw.write("-------------------------------------------------------------------------------------------------------------------------------------------------------");
            bw.newLine();

            for (int i = 0; i < cantidad; i++){
                bw.write(codigoCliente[i] + "\t\t" + clientes[i] + "\t\t" + departamento[i] + "\t\t" + municipio[i] + "\t\t" + tarifa[i] + "\t\t" + kConsumo[i] + "\t\t" + mes[i] + "\t\t" + anio[i] + "\t\t" + String.format("%.2f", monto[i]));
                bw.newLine();
            }
            bw.close();
        } catch (IOException ex){
            System.out.println("Error al escribir en el archivo");
        } finally {
            try {
                if (fw != null) {
                    fw.close();
                }
            } catch (IOException ex){
            }
        }
    }

    public static double CalcularMonto(int tipoTarifa, double kwhConsumidos) {
        //Método enfocado a calcular los montos a pagar por el cliente
        double precioKwh = 0.0;

        switch (tipoTarifa) {
            case 1:
                precioKwh = TARIFA_RESIDENCIAL; // Tarifa Residencial
                break;
            case 2:
                precioKwh = TARIFA_COMERCIAL; // Tarifa Comercial
                break;
            case 3:
                precioKwh = TARIFA_COMERCIAL; // Tarifa Industrial
                break;
            default:
                precioKwh = 0.0;
                break;
        }

        return kwhConsumidos * precioKwh;
    }

    public static void QuickSort(String [] tarifa, String [] mes, String [] codigoCliente, int [] anio, String [] departamento, String [] municipio, double [] kConsumo, String [] clientes, double [] monto, int idxPrimero, int idxUltimo){
    int i, j, central;
    //inicializacion de variables temporales para gestionar cambios de posición
    String tarifaTemp, mesTemp, codigoTemp, departamentoTemp, municipioTemp, clienteTemp;
    int anioTemp;
    double consumoTemp, montoTemp, pivote;
    //Método de ordenamiento mediante quicksort

    central = (idxPrimero + idxUltimo)/2;
    pivote = monto [central];
    i = idxPrimero;
    j= idxUltimo;

    do{
        while(monto[i] < pivote){
            i++;
        }
        while(monto[j]> pivote){
            j--;
        }
        if (i<=j){
            //asignación de datos en variables subindice i en variables temporales
            tarifaTemp = tarifa[i];
            mesTemp = mes [i];
            codigoTemp = codigoCliente [i];
            departamentoTemp = departamento[i];
            municipioTemp = municipio[i];
            clienteTemp = clientes[i];
            anioTemp = anio[i];
            consumoTemp = kConsumo[i];
            montoTemp = monto[i];

            //Cambio de datos subindice j reescribiendo el original a partir de menor y mayor
            tarifa[i] = tarifa[j];
            mes[i] = mes[j];
            codigoCliente[i]= codigoCliente[j];
            departamento[i]=departamento[j];
            municipio[i] = municipio[j];
            clientes[i]= clientes[j];
            anio[i]=anio[j];
            kConsumo[i]= kConsumo[j];
            monto[i]=monto[j];

            //Reasignación de datos en variables temporales en vectores subindice j
            tarifa[j] = tarifaTemp;
            mes[j] = mesTemp;
            codigoCliente[j]= codigoTemp;
            departamento[j]=departamentoTemp;
            municipio[j]= municipioTemp;
            clientes[j]= clienteTemp;
            anio[j]=anioTemp;
            kConsumo[j]= consumoTemp;
            monto[j]=montoTemp;
            i++;
            j--;
        }
    }while(i <= j);

    if (idxPrimero<j){
        //Recursividad para volver a evaluar
        QuickSort(tarifa, mes, codigoCliente, anio, departamento,municipio, kConsumo, clientes, monto, idxPrimero, j);
    }
    if (i<idxUltimo){
        QuickSort(tarifa, mes, codigoCliente, anio, departamento,municipio, kConsumo, clientes, monto, i, idxUltimo);
    }
    }

    public static int Buscar(String codigoB, String [] codigoCliente, int cantidad){
        //Método enfocado a encontrar indice de posición de un cliente
        //compareTo retornara 0 si el codigo ingresado por el cliente es el mismo que en codigoCliente recorrido por un for y el método devolverá el subindice i
        //en caso no ser 0 el método devolvera -1 indicando que el codigo no a sido asignado a ningun cliente
    int index = -1;
    for (int i = 0; i < cantidad; i++){
        if(codigoCliente[i].compareTo(codigoB)==0){
            return i;
        }
    }
    return index;
    }

    public static int ClienteMayor(double [] monto, int cantidad){
        //Método de busqueda de cliente mayor mediante la evaluacion con variable mayor y retornando el subindice
        if (cantidad == 0) {
            return -1;
        }
        double mayor = monto[0];
        int mMayor = 0;
        for (int i = 1; i < cantidad; i++) {
            if (monto[i] > mayor) {
                mayor = monto[i];
                mMayor = i;
            }
        }
        return mMayor;
    }

    public static void PromedioDepartamento(int cantidad, String []departamento, double [] monto, double suma){
        //Método enfocado a evaluar el promedio por departamento
        int contadorAhu=0, contadorSon=0,contadorLi=0, contadorSan=0, contadorCus=0, contadorPaz=0,contadorCa=0,contadorVi=0,contadorUsu=0, contadorMi=0,contadorMo=0,contadorUni=0,contadorSanta=0,contadorCha=0;
        double sumaA=0, sumaS=0, sumaSo=0, sumaLi=0, sumaSal=0, sumaCus=0, sumaPa=0, sumaCa=0, sumaVi=0, sumaUsu=0,sumaMi=0,sumaMo=0,sumaUni=0,sumaCha=0;
        double promAhu=0, promSon=0, promLi=0, promSan=0, promCus=0, promPaz=0,promCa=0, promVi=0, promUsu=0, promMi=0, promMo=0, promUni=0, promSanta=0, promCha=0;
        for (int i = 0; i < cantidad;i++){
            if (departamento [i].equals("Ahuachapán")){
                sumaA+= monto[i];
                contadorAhu++;
            }else if(departamento [i].equals("Santa Ana")){
                sumaS= monto[i];
                contadorSanta++;

            }else if(departamento [i].equals("Sonsonate")){
                sumaSo+= monto[i];
                contadorSon++;
            }else if(departamento [i].equals("La Libertad")){
                sumaLi+= monto[i];
                contadorLi++;

            }else if(departamento [i].equals("San Salvador")){
                sumaSal+= monto[i];
                contadorSan++;

            }else if(departamento [i].equals("Cuscatlán")){
                sumaCus+= monto[i];
                contadorCus++;

            }else if(departamento [i].equals("La Paz")){
                sumaPa+= monto[i];
                contadorPaz++;

            }else if(departamento [i].equals("Cabañas")){
                sumaCa+= monto[i];
                contadorCa++;

            }else if(departamento [i].equals("San Vicente")){
                sumaVi+= monto[i];
                contadorVi++;

            }else if(departamento [i].equals("Usulután")){
                sumaUsu+= monto[i];
                contadorUsu++;

            }else if(departamento [i].equals("San Miguel")){
                sumaMi+= monto[i];
                contadorMi++;

            }else if(departamento [i].equals("Morazán")){
                sumaMo+= monto[i];
                contadorMo++;

            }else if (departamento[i].equals("La Unión")){
                sumaUni+= monto[i];
                contadorUni++;
            }else if(departamento[i].equals("Chalatenango")){
                sumaCha+= monto[i];
                contadorCha++;
            }

            if(contadorCha > 0){
                promCha = sumaCha/contadorCha;
            }

            if(contadorAhu > 0){
                promAhu = sumaA/contadorAhu;
            }

            if(contadorSon > 0){
                promSon = sumaSo/contadorSon;
            }

            if(contadorLi > 0){
                promLi = sumaLi/contadorLi;
            }

            if(contadorSan > 0){
                promSan = sumaSal/contadorSan;
            }

            if(contadorCus > 0){
                promCus = sumaCus/contadorCus;
            }

            if(contadorPaz > 0){
                promPaz = sumaPa/contadorPaz;
            }

            if(contadorCa > 0){
                promCa = sumaCa/contadorCa;
            }

            if(contadorVi > 0){
                promVi = sumaVi/contadorVi;
            }

            if(contadorUsu > 0){
                promUsu = sumaUsu/contadorUsu;
            }

            if(contadorMi > 0){
                promMi = sumaMi/contadorMi;
            }

            if(contadorMo > 0){
                promMo = sumaMo/contadorMo;
            }

            if(contadorUni > 0){
                promUni = sumaUni/contadorUni;
            }

            if(contadorSanta > 0){
                promSanta = sumaS/contadorSanta;
            }
        
        }
        System.out.println("------PROMEDIO DE CONSUMO POR DEPARTAMENTO------------");
        System.out.printf("Ahuachapán: $%.2f%n", promAhu);
        System.out.printf("Sonsonate: $%.2f%n", promSon);
        System.out.printf("La Libertad: $%.2f%n", promLi);
        System.out.printf("San Salvador: $%.2f%n", promSan);
        System.out.printf("Cuscatlán: $%.2f%n", promCus);
        System.out.printf("La Paz: $%.2f%n", promPaz);
        System.out.printf("Cabañas: $%.2f%n", promCa);
        System.out.printf("La Unión: $%.2f%n", promUni);
        System.out.printf("Morazán: $%.2f%n", promMo);
        System.out.printf("San Miguel: $%.2f%n", promMi);
        System.out.printf("Santa Ana: $%.2f%n", promSanta);
        System.out.printf("Usulután: $%.2f%n", promUsu);
        System.out.printf("San Vicente: $%.2f%n", promVi);
        System.out.printf("Chalatenando: $%.2f%n", promCha);
    }

    public static void MayorMes(int cantidad, String[] mes, double[] monto) {
        //Método para encontrar el mes con mayor monto recaudado

        double[] totalMes = new double[12];
        String[] nombresMeses = {"Enero", "Febrero", "Marzo", "Abril","Mayo", "Junio", "Julio", "Agosto","Septiembre", "Octubre", "Noviembre", "Diciembre"};
        double mayor = totalMes[0];
        String mesMayor = nombresMeses[0];

        for (int i = 0; i < cantidad; i++) {

            for (int j = 0; j < nombresMeses.length; j++) {
                if (mes[i].equals(nombresMeses[j])) {
                    totalMes[j] += monto[i];
                }
            }
        }

        for (int i = 1; i < totalMes.length; i++) {
            if (totalMes[i] > mayor) {
                mayor = totalMes[i];
                mesMayor = nombresMeses[i];
            }
        }   

        System.out.println("\n-------Mes mayor recaudado-----------");
        System.out.println("Mes con mayor recaudación: " + mesMayor);
        System.out.println("Monto acumulado: $" + mayor);
    }

    

    public static void TotalRecaudado( int cantidad,String []departamento, double [] monto){
        //Método que verifica y suma los montos recaudados 
        double sumaA=0, sumaS=0, sumaSo=0, sumaLi=0, sumaSal=0, sumaCus=0, sumaPa=0, sumaCa=0, sumaVi=0, sumaUsu=0,sumaMi=0,sumaMo=0,sumaUni=0,sumaCha=0;
        for(int i =0 ; i<cantidad;i++){
            if (departamento [i].equals("Ahuachapán")){
                sumaA+= monto[i];
            }else if(departamento [i].equals("Santa Ana")){
                sumaS= monto[i];
            }else if(departamento [i].equals("Sonsonate")){
                sumaSo+= monto[i];
            }else if(departamento [i].equals("La Libertad")){
                sumaLi+= monto[i];
            }else if(departamento [i].equals("San Salvador")){
                sumaSal+= monto[i];
            }else if(departamento [i].equals("Cuscatlán")){
                sumaCus+= monto[i];
            }else if(departamento [i].equals("La Paz")){
                sumaPa+= monto[i];
            }else if(departamento [i].equals("Cabañas")){
                sumaCa+= monto[i];
            }else if(departamento [i].equals("San Vicente")){
                sumaVi+= monto[i];
            }else if(departamento [i].equals("Usulután")){
                sumaUsu+= monto[i];
            }else if(departamento [i].equals("San Miguel")){
                sumaMi+= monto[i];
            }else if(departamento [i].equals("Morazán")){
                sumaMo+= monto[i];
            }else if (departamento[i].equals("La Unión")){
                sumaUni+= monto[i];
            }else if(departamento[i].equals("Chalatenango")){
                sumaCha+= monto[i];
            }
        }
        System.out.println("--------TOTAL RECAUDADO POR DEPARTAMENTO---------");
        System.out.printf("Ahuachapán: $%.2f%n", sumaA);
        System.out.printf("Sonsonate: $%.2f%n", sumaSo);
        System.out.printf("La Libertad: $%.2f%n", sumaLi);
        System.out.printf("San Salvador: $%.2f%n", sumaSal);
        System.out.printf("Cuscatlán: $%.2f%n", sumaCus);
        System.out.printf("La Paz: $%.2f%n", sumaPa);
        System.out.printf("Cabañas: $%.2f%n", sumaCa);
        System.out.printf("La Unión: $%.2f%n", sumaUni);
        System.out.printf("Morazán: $%.2f%n", sumaMo);
        System.out.printf("San Miguel: $%.2f%n", sumaMi);
        System.out.printf("Santa Ana: $%.2f%n", sumaS);
        System.out.printf("Usulután: $%.2f%n", sumaUsu);
        System.out.printf("San Vicente: $%.2f%n", sumaVi);
        System.out.printf("Chalatenando: $%.2f%n", sumaCha);
    }

    public static void PorcentajeTarifas(String[] tarifa, int cantidad) {
        //Método que presenta los porcentajes por tipos de tarifa
        int residencial = 0, comercial = 0, industrial = 0;
        double porcResidencial = 0, porcComercial=0, porcIndustrial = 0;

        for (int i = 0; i < cantidad; i++) {
            if (tarifa[i].equals("Residencial")) {
                residencial++;
            } else if (tarifa[i].equals("Comercial")) {
                comercial++;
            } else if (tarifa[i].equals("Industrial")) {
                industrial++;
            }
        }

        porcResidencial = residencial * 100 / cantidad;
        porcComercial = comercial * 100 / cantidad;
        porcIndustrial = industrial * 100 / cantidad;

        System.out.println("--------------------------------------------------");
        System.out.println("PORCENTAJE DE CLIENTES POR TIPO DE TARIFA");
        System.out.println("--------------------------------------------------");
        System.out.println("Residencial: " + porcResidencial + "% (" + residencial + " clientes)");
        System.out.println("Comercial: " + porcComercial + "% (" + comercial + " clientes)");
        System.out.println("Industrial: " + porcIndustrial + "% (" + industrial + " clientes)");
    }

    public static void ClientesMayorMonto(String[] codigoCliente, String[] clientes,String[] departamento,String [] municipio, String[] tarifa, double[] kConsumo,String[] mes, int[] anio, double[] monto, int cantidad) {
        //Método que verifica si mas de un cliente comparte el monto mayor a pagar
    double mayor = monto[0];

    for (int i = 1; i < cantidad; i++) {
        if (monto[i] > mayor) {
            mayor = monto[i];
        }
    }

    System.out.println("CLIENTES CON MAYOR MONTO A PAGAR");
    System.out.println("-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
    System.out.printf("%-10s %-35s %-15s %-25s %-15s %-25s %-15s %-10s %-15s%n","CODIGO", "NOMBRE", "DEPARTAMENTO", "MUNICIPIO", "TARIFA","KILOVATIOS CONSUMIDOS", "MES", "AÑO", "MONTO");
    System.out.println("------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");

    for (int i = 0; i < cantidad; i++) {
        if (monto[i] == mayor) {
            System.out.printf("%-10s %-35s %-15s %-25s %-15s %-25.2f %-15s %-10d $%-14.2f%n", codigoCliente[i], clientes[i], departamento[i],municipio[i], tarifa[i], kConsumo[i], mes[i], anio[i], monto[i]);
        }
    }
}
}

