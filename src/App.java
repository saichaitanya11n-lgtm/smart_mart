import dao.ProductDAO;
import model.Product;
import dao.OrderDAO;
import service.SalesService;
import dao.CustomerDAO;
import model.Customer;
import util.Menu;




import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        CustomerDAO customerDAO = new CustomerDAO();
        ProductDAO productDAO = new ProductDAO();
OrderDAO orderDAO = new OrderDAO();
SalesService salesService = new SalesService();

        int choice;

        do {

            Menu.showMainMenu();
            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    int customerChoice;

                    do {

                        System.out.println("\n===== CUSTOMER MANAGEMENT =====");
                        System.out.println("1. Add Customer");
                        System.out.println("2. View All Customers");
                        System.out.println("3. Search Customer");
                        System.out.println("4. Update Customer");
                        System.out.println("5. Delete Customer");
                        System.out.println("6. Back");
                        System.out.print("Enter Choice: ");

                        customerChoice = sc.nextInt();
                        sc.nextLine();

                        switch (customerChoice) {

                            case 1:

                                Customer c = new Customer();

                                System.out.print("Enter Name: ");
                                c.setCustomerName(sc.nextLine());

                                System.out.print("Enter Phone: ");
                                c.setPhone(sc.nextLine());

                                System.out.print("Enter Email: ");
                                c.setEmail(sc.nextLine());

                                System.out.print("Enter City: ");
                                c.setCity(sc.nextLine());

                                customerDAO.addCustomer(c);

                                break;

                            case 2:

                                customerDAO.viewCustomers();

                                break;

                            case 3:

                                System.out.print("Enter Customer ID: ");
                                int id = sc.nextInt();

                                customerDAO.searchCustomer(id);

                                break;

                            case 4:

                                Customer update = new Customer();

                                System.out.print("Customer ID: ");
                                update.setCustomerId(sc.nextInt());
                                sc.nextLine();

                                System.out.print("New Name: ");
                                update.setCustomerName(sc.nextLine());

                                System.out.print("New Phone: ");
                                update.setPhone(sc.nextLine());

                                System.out.print("New Email: ");
                                update.setEmail(sc.nextLine());

                                System.out.print("New City: ");
                                update.setCity(sc.nextLine());

                                customerDAO.updateCustomer(update);

                                break;

                            case 5:

                                System.out.print("Enter Customer ID: ");
                                int deleteId = sc.nextInt();

                                customerDAO.deleteCustomer(deleteId);

                                break;

                            case 6:

                                System.out.println("Returning to Main Menu...");
                                break;

                            default:

                                System.out.println("Invalid Choice");

                        }

                    } while (customerChoice != 6);

                    break;

case 2:

    int productChoice;

    do {

        System.out.println("\n===== PRODUCT MANAGEMENT =====");
        System.out.println("1. Add Product");
        System.out.println("2. View All Products");
        System.out.println("3. Search Product");
        System.out.println("4. Update Product");
        System.out.println("5. Delete Product");
        System.out.println("6. Back");
        System.out.print("Enter Choice: ");

        productChoice = sc.nextInt();
        sc.nextLine();

        switch (productChoice) {

            case 1:

                Product p = new Product();

                System.out.print("Product Name: ");
                p.setProductName(sc.nextLine());

                System.out.print("Category: ");
                p.setCategory(sc.nextLine());

                System.out.print("Price: ");
                p.setPrice(sc.nextDouble());

                System.out.print("Stock: ");
                p.setStock(sc.nextInt());

                productDAO.addProduct(p);

                break;

            case 2:

                productDAO.viewProducts();

                break;

            case 3:

                System.out.print("Enter Product ID: ");
                int pid = sc.nextInt();

                productDAO.searchProduct(pid);

                break;

            case 4:

                Product update = new Product();

                System.out.print("Product ID: ");
                update.setProductId(sc.nextInt());
                sc.nextLine();

                System.out.print("New Product Name: ");
                update.setProductName(sc.nextLine());

                System.out.print("New Category: ");
                update.setCategory(sc.nextLine());

                System.out.print("New Price: ");
                update.setPrice(sc.nextDouble());

                System.out.print("New Stock: ");
                update.setStock(sc.nextInt());

                productDAO.updateProduct(update);

                break;

            case 5:

                System.out.print("Enter Product ID: ");
                int deleteId = sc.nextInt();

                productDAO.deleteProduct(deleteId);

                break;

            case 6:

                System.out.println("Returning to Main Menu...");

                break;

            default:

                System.out.println("Invalid Choice");

        }

    } while(productChoice != 6);

    break;

               case 3:

    int orderChoice;

    do {

        System.out.println("\n===== ORDER MANAGEMENT =====");
        System.out.println("1. Create Order");
        System.out.println("2. Add Product to Order");
        System.out.println("3. Calculate Bill");
        System.out.println("4. Print Invoice");
        System.out.println("5. Back");
        System.out.print("Enter Choice: ");

        orderChoice = sc.nextInt();

        switch (orderChoice) {

            case 1:

                System.out.print("Enter Customer ID: ");
                int customerId = sc.nextInt();

                int orderId = orderDAO.createOrder(customerId);

                System.out.println("Order ID Generated: " + orderId);

                break;

            case 2:

                System.out.print("Enter Order ID: ");
                int oid = sc.nextInt();

                System.out.print("Enter Product ID: ");
                int pid = sc.nextInt();

                System.out.print("Enter Quantity: ");
                int qty = sc.nextInt();

                orderDAO.addProductToOrder(oid, pid, qty);

                break;

            case 3:

                System.out.print("Enter Order ID: ");
                int billId = sc.nextInt();

                orderDAO.calculateBill(billId);

                break;

            case 4:

                System.out.print("Enter Order ID: ");
                int invoiceId = sc.nextInt();

                orderDAO.printInvoice(invoiceId);

                break;

            case 5:

                System.out.println("Returning to Main Menu...");

                break;

            default:

                System.out.println("Invalid Choice.");

        }

    } while (orderChoice != 5);

    break;

             case 4:

    int reportChoice;

    do {

        System.out.println("\n========== REPORTS ==========");
        System.out.println("1. Total Sales");
        System.out.println("2. Best Selling Product");
        System.out.println("3. Customer Purchase Report");
        System.out.println("4. Customers Without Orders");
        System.out.println("5. Top Customers");
        System.out.println("6. Back");
        System.out.print("Enter Choice: ");

        reportChoice = sc.nextInt();

        switch (reportChoice) {

            case 1:
                salesService.totalSales();
                break;

            case 2:
                salesService.bestSellingProduct();
                break;

            case 3:
                salesService.customerPurchaseReport();
                break;

            case 4:
                salesService.customersWithoutOrders();
                break;

            case 5:
                salesService.topCustomers();
                break;

            case 6:
                System.out.println("Returning...");
                break;

            default:
                System.out.println("Invalid Choice.");

        }

    } while (reportChoice != 6);

    break;

                case 5:

                    System.out.println("Thank You!");

                    break;

                default:

                    System.out.println("Invalid Choice");

            }

        } while (choice != 5);

        sc.close();
    }
}