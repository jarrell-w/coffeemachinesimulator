import java.util.Scanner;

public class CoffeeMachine {
    public static void main(String[] args) {
        //logic for storing the coffee machine's resources'
        Action.mainMenu();


    }
    public static class Action {
        String action;
        public Action(String action) {
            this.action = action;
            switch (action) {
                case "buy" -> {
                    if(Inventory.coffeesMade >= 10) {
                        System.out.println("I need cleaning!");
                        return;
                    }
                    buy();
                }
                case "fill" -> fill();
                case "take" -> take();
                case "remaining" -> Inventory.printInventory();
                case "clean" -> clean();
                default -> System.out.println("Invalid choice");
            }


        }
        public void buy() {
            System.out.println("What do you want to buy? 1 - espresso, 2 - latte, 3 - cappuccino:, back - to main menu");
            Scanner scanner = new Scanner(System.in);
            String choice = scanner.nextLine();
            switch (choice) {
                case "1" -> Inventory.updateInventoryEspresso();
                case "2" -> Inventory.updateInventoryLatte();
                case "3" -> Inventory.updateInventoryCappucino();
                case "back" -> {
                    System.out.println("Write action (buy, fill, take, clean, remaining, exit):");
                    break;
                }
            }
        }
        public void fill() {
            Scanner scanner = new Scanner(System.in);
            System.out.println("Write how many ml of water you want to add:");
            int water = scanner.nextInt();
            System.out.println("Write how many ml of milk you want to add:");
            int milk = scanner.nextInt();
            System.out.println("Write how many grams of coffee beans you want to add:");
            int coffeeBeans = scanner.nextInt();
            System.out.println("Write how many disposable cups you want to add:");
            int cups = scanner.nextInt();
            Inventory.waterAvailable += water;
            Inventory.milkAvailable += milk;
            Inventory.coffeeBeansAvailable += coffeeBeans;
            Inventory.coffeeCups += cups;
        }
        public void take() {
            System.out.println("I gave you $" + Inventory.money);
            Inventory.money = 0;
        }
        public void clean() {
            System.out.println("I have been cleaned!");
            Inventory.coffeesMade = 0;
        }
        public static void mainMenu() {
            System.out.println("Write action (buy, fill, take, clean, remaining, exit):");
            Scanner scanner = new Scanner(System.in);
            String actionChoice = scanner.nextLine();
            while (!actionChoice.equals("exit")) {
                Action action = new Action(actionChoice);
                actionChoice = scanner.nextLine();
            }

        }
    }
    public static class Inventory {
        static int waterAvailable = 400;
        static int milkAvailable = 540;
        static int coffeeBeansAvailable = 120;
        static int coffeeCups = 9;
        static int money = 550;
        static int coffeesMade = 0;

        public static void printInventory() {
            System.out.println("The coffee machine has:");
            System.out.println(waterAvailable + " ml of water");
            System.out.println(milkAvailable + " ml of milk");
            System.out.println(coffeeBeansAvailable + " g of coffee beans");
            System.out.println(coffeeCups + " disposable cups");
            System.out.println("$" + money + " of money");
        }
        public static void updateInventoryEspresso() {
            if(waterAvailable >= 250 && coffeeBeansAvailable >= 16 && coffeeCups >= 1) {
                waterAvailable -= 250;
                coffeeBeansAvailable -= 16;
                coffeeCups -= 1;
                coffeesMade++;
                money += 4;
                System.out.println("I have enough resources, making you a coffee!");
            } else if (waterAvailable < 250) {
                System.out.println("Sorry, not enough water!");
            } else if (coffeeBeansAvailable < 16) {
                System.out.println("Sorry, not enough coffee beans!");
            } else if (coffeeCups < 1) {
                System.out.println("Sorry, not enough coffee cups!");
            } else {
                return;
            }
        }
        public static void updateInventoryLatte() {
            if(waterAvailable >= 350 && milkAvailable >= 75 && coffeeBeansAvailable >= 20 && coffeeCups >= 1) {
                waterAvailable -= 350;
                milkAvailable -= 75;
                coffeeBeansAvailable -= 20;
                coffeeCups -= 1;
                coffeesMade++;
                money += 7;
                System.out.println("I have enough resources, making you a coffee!");
            } else if (waterAvailable < 350) {
                System.out.println("Sorry, not enough water!");
            } else if (milkAvailable < 75) {
                System.out.println("Sorry, not enough milk!");
            } else if (coffeeBeansAvailable < 20) {
                System.out.println("Sorry, not enough coffee beans!");
            } else if (coffeeCups < 1) {
                System.out.println("Sorry, not enough coffee cups!");
            } else {
                return;
            }

        }
        public static void updateInventoryCappucino() {
            if(waterAvailable >= 200 && coffeeBeansAvailable >= 12 && milkAvailable >= 100 && coffeeCups >= 1) {
                waterAvailable -= 200;
                milkAvailable -= 100;
                coffeeBeansAvailable -= 12;
                coffeeCups -= 1;
                coffeesMade++;
                money += 6;
                System.out.println("I have enough resources, making you a coffee!");

            } else if (waterAvailable < 200) {
                System.out.println("Sorry, not enough water!");
            } else if (milkAvailable < 100) {
                System.out.println("Sorry, not enough milk!");
            } else if (coffeeBeansAvailable < 12) {
                System.out.println("Sorry, not enough coffee beans!");
            } else if (coffeeCups < 1) {
                System.out.println("Sorry, not enough coffee cups!");
            } else {
                return;
            }


        }
    }
}