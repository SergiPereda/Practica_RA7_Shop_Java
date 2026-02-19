package main;

import java.util.ArrayList;
import java.util.Scanner;
import model.Product;
import model.Sale;
import model.Amount;
import model.Client;
import model.Employee;

public class Shop {

    private double cash = 100.00;
    private ArrayList<Product> inventory;
    private static Employee employee;
    private int numberProducts;
    private ArrayList<Sale> sales;

    final static double TAX_RATE = 1.04;

    public Shop() {
        inventory = new ArrayList<>();
        sales = new ArrayList<>();

    }

    public static void initSession() {

        boolean success = false;
        do {
            Scanner scanner = new Scanner(System.in);
            System.out.println("----------------");
            System.out.println("---- LOG IN ----");
            System.out.println("----------------");
            System.out.println("Nombre empleado: ");
            String name = scanner.nextLine();
            System.out.println("Num. Empleado: ");
            int user = scanner.nextInt();
            scanner.nextLine();
            System.out.println("Contraseña: ");
            String password = scanner.nextLine();

            Employee employee = new Employee(user, password, name);
            success = employee.login(user, password);//3. adaptar nuevo login
            //4. probar            
            if (success) {
                System.out.println("Bienvenido, " + name + "!");
            } else {
                System.out.println("Credenciales incorrectas. Vuelve a intentarlo: ");
            }

        } while (!success);

    }

    public static void main(String[] args) {
        Shop shop = new Shop();

        shop.loadInventory();

        Scanner scanner = new Scanner(System.in);
        
        initSession();
        //Pedir credenciales empleado
        //Crear el empleado
        //if(e.login(){
        int opcion = 0;
        boolean exit = false;
        
        do {
            System.out.println("\n");
            System.out.println("===========================");
            System.out.println("Menu principal miTienda.com");
            System.out.println("===========================");
            System.out.println("1) Contar caja");
            System.out.println("2) A\u00f1adir producto");
            System.out.println("3) Eliminar producto");
            System.out.println("4) A\u00f1adir stock");
            System.out.println("5) Marcar producto proxima caducidad");
            System.out.println("6) Ver inventario");
            System.out.println("7) Venta");
            System.out.println("8) Ver ventas");
            System.out.println("10) Salir programa");
            System.out.print("Seleccione una opcion: ");
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    shop.showCash();
                    break;

                case 2:
                    shop.addProduct();
                    break;

                case 3:
                    shop.deleteProduct();
                    break;

                case 4:
                    shop.addStock();
                    break;

                case 5:
                    shop.setExpired();
                    break;

                case 6:
                    shop.showInventory();
                    break;

                case 7:
                    shop.sale();
                    break;

                case 8:
                    shop.showSales();
                    break;

                case 10: //Exit issue fixed
                    exit = true;
                    break;
            }
        } while (!exit);
    }

    /**
     * load initial inventory to shop
     */
    public void loadInventory() {
        inventory.add(new Product( "Manzana", new Amount(10), new Amount(10.00), true, 10));
        inventory.add(new Product( "Pera", new Amount(20), new Amount(20.00), true, 20));
        inventory.add(new Product( "Hamburguesa", new Amount(30), new Amount(30.00), true, 30));
        inventory.add(new Product( "Fresa", new Amount(5), new Amount(5.00), true, 20));
    }

    /**
     * show current total cash
     */
    private void showCash() {
        System.out.println("Dinero actual: " + cash); //Show cash fixed
    }

    /**
     * add a new product to inventory getting data from console
     */
    public void addProduct() {
//        if (isInventoryFull()) {
//            System.out.println("No se pueden a\u00f1adir mas productos");
//            return;
//        }
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nombre del producto a añadir: ");
        String name = scanner.nextLine();
        System.out.print("Precio mayorista: ");
        double wholesalerPrice = scanner.nextDouble();
        System.out.print("Precio publico: ");
        double publicPrice = scanner.nextDouble();
        System.out.print("Stock: ");
        int stock = scanner.nextInt();
        scanner.nextLine();

//        for (Product product : inventory) {
//            if (product.getName().equalsIgnoreCase(name)) {
//                System.out.println("El producto " + name + " ya existe.");
//                return;
//            }
//        }
        //Llama la método findProduct que buscará en el inventario si el nombre del producto especificado existe
        Product product = findProduct(name);
        //Si el producto no existe...
        if (product == null) {
            //Se añade el producto con sus datos e imprime mensaje.S
            inventory.add(new Product(name, new Amount(publicPrice), new Amount(wholesalerPrice), true, stock));
            System.out.println("Producto añadido.");
            //Y si ya existe...    
        } else {
            //No añade nada e imprime mensaje.
            System.out.println("El producto " + name + " ya existe.");
            return;
        }
    }

    /**
     * delete a product from inventory
     */
    public void deleteProduct() {
        if (inventory.isEmpty()) {
            System.out.println("El inventario está vacio.");
            return;
        }

        Scanner scanner = new Scanner(System.in);
        System.out.println("Nombre del producto a eliminar: ");
        String p = scanner.nextLine();

        Product product = findProduct(p);

        if (product != null) {
            inventory.remove(product);
            System.out.println("Producto eliminado.");
        } else {
            System.out.println("Este producto no existe en el inventario.");
        }

    }

    /**
     * add stock for a specific product
     */
    public void addStock() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Seleccione un nombre de producto: ");
        String name = scanner.next();
        Product product = findProduct(name);

        if (product != null) {
            // ask for stock
            System.out.print("Seleccione la cantidad a a\u00f1adir: ");
            int stock = scanner.nextInt();
            // update stock product fixed
            product.setStock(product.getStock() + stock);
            System.out.println("El stock del producto " + name + " ha sido actualizado a " + product.getStock());

        } else {
            System.out.println("No se ha encontrado el producto con nombre " + name);
        }
    }

    /**
     * set a product as expired
     */
    private void setExpired() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Seleccione un nombre de producto: ");
        String name = scanner.next();

        Product product = findProduct(name);

        if (product != null) {
            System.out.println("El stock del producto " + name + " ha sido actualizado a " + product.getPublicPrice());

        }
    }

    /**
     * show all inventory
     */
    public void showInventory() {
        System.out.println("Contenido actual de la tienda:");
        for (Product product : inventory) {
            if (product != null) {
                System.out.println(product);
            }
        }
    }

    /**
     * make a sale of products to a client
     */
    public void sale() {
        // ask for client name
        Scanner sc = new Scanner(System.in);
        System.out.println("Realizar venta, escribir nombre cliente:");
        String clientName = sc.nextLine();

        // sale product until input name is not 0
        double totalAmount = 0.0;
        String name = "";
        ArrayList<Product> card = new ArrayList<>();
        while (!name.equals("0")) {
            System.out.println("Introduce el nombre del producto, escribir 0 para terminar:");
            name = sc.nextLine();

            if (name.equals("0")) {
                break;
            }
            Product product = findProduct(name);
            boolean productAvailable = false;

            if (product != null && product.isAvailable()) {
                productAvailable = true;
                totalAmount += product.getPublicPrice().getValue();
                product.setStock(product.getStock() - 1);
                // if no more stock, set as not available to sale
                if (product.getStock() == 0) {
                    product.setAvailable(false);
                }
                System.out.println("Producto a\u00f1adido con Ã©xito");
                // añadir el product al card
                inventory.add(product);
                card.add(product);
            }

            if (!productAvailable) {
                System.out.println("Producto no encontrado o sin stock");
            }
        }

        // show cost total
        totalAmount = totalAmount * TAX_RATE;
        cash += totalAmount;
        // añadir la venta a la lista de ventas shop.sale
        sales.add(new Sale(new Client(clientName), card, new Amount(totalAmount)));

        System.out.println("Venta realizada con exito, total: " + totalAmount);

        //cliente, producto, cantidad -Z y crear objeto sale.
        //guardar el objeto sale en el array sales.
    }

    /**
     * show all sales
     */
    private void showSales() {
        System.out.println("Lista de ventas:");
        for (Sale sale : sales) {
            if (sale != null) {
                System.out.println(sale);
            }
        }
    }

    /**
     * add a product to inventory
     *
     * @param product
     */
//    public void addProduct(Product product) {
//        if (isInventoryFull()) {
//            System.out.println("No se pueden a\u00f1adir mas productos, se ha alcanzado el maximo de " + inventory.length);
//            return;
//        }
//        inventory[numberProducts] = product;
//        numberProducts++;
//    }
    /**
     * check if inventory is full or not
     *
     * @return true if inventory is full
     */
//    public boolean isInventoryFull() {
//        if (numberProducts == 10) {
//            return true;
//        } else {
//            return false;
//        }
//    }
    /**
     * find product by name
     *
     * @param name
     * @return product found by name
     */
    public Product findProduct(String name) {
        for (int i = 0; i < inventory.size(); i++) {
            if (inventory.get(i).getName().equals(name)) {
                return inventory.get(i);
            }
        }
        return null;
    }

}
