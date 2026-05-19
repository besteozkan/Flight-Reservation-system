import java.util.Random;
import java.util.Scanner;

public class Company {
	 static int totalPrice;
	 static int getSelection;
	 static int selection;

	 static Scanner input =new Scanner(System.in);
	
	 
	    public static void drawAirplaneWithSeats(String[][] airplane) {
	        for (String[] row : airplane) {
	            for (String seat : row) {
	                System.out.print(seat + " ");
	            }
	            System.out.println();
	        }
	    }
	
	    protected static int companySelection() {
			while(true) {
			if(Passenger.company.equals("THY")||Passenger.company.equals("thy")){
				selection=1;
				return selection;
			}
			else if(Passenger.company.equals("Pegasus")|| Passenger.company.equals("pegasus")){
				selection=2;
				return selection;
			}
			else if(Passenger.company.equals("AtlasJet")||Passenger.company.equals("Atlas Jet")|| Passenger.company.equals("atlasjet") || Passenger.company.equals("atlas jet"))
            {
				selection=3;
				return selection;
			}
			
			}
		
	    }
			
	
		
		
	
	 protected static int seatClass() {
		
		 System.out.println("Welcome to the seat class selection!");
		 System.out.println("Please make a choice: ");
		 System.out.println("1-Business Class\n2-Comfort Class\n3-Economy Class");
		 getSelection=input.nextInt();
		 while(getSelection < 1 || getSelection > 3) {
			    System.out.println("You entered an invalid option!");
			    System.out.println("Please enter a valid choice: ");
			    getSelection=input.nextInt();
			}
			System.out.println("You entered a valid option");
		return getSelection;
		 
	 }
	 
	
	    protected static void guideSeatSelection(int seatClassChoice) {
	        switch (seatClassChoice) {
	            case 1:
	                System.out.println("For Business Class, available seats are from 1A to 3F.");
	                break;
	            case 2:
	                System.out.println("For Comfort Class, available seats are from 4A to 8F.");
	                break;
	            case 3:
	                System.out.println("For Economy Class, available seats are from 9A to 16F.");
	                break;
	            default:
	                System.out.println("Invalid seat class choice.");
	        }
	    }
	 
	 
	 
	    protected static boolean isValidSeat(int row, int col, int seatClassChoice) {
	        if (seatClassChoice == 1) {
	            return row >= 5 && row <= 7 && col >= 3 && col <= 13;
	        } else if (seatClassChoice == 2) { 
	            return row >= 8 && row <= 12 && col >= 3 && col <= 13;
	        } else {
	            return row >= 13 && row <= 20 && col >= 3 && col <= 13;
	        }
	    }
	 
	
		 protected  static void seatSelection() {
			 int companyChoice = companySelection(); 
		     int seatClassChoice = seatClass();      
		     
		     
		        guideSeatSelection(seatClassChoice);
		     
		  
		        String[][] airplane = {
		     	         {" ", " ", " ", " ", " ", " ", " ", " ", " ", " ", " ", " ", " ", " ", " "},
		     	         {" ", " ", " ", " ", " ", "", "","/", "", "-", "","-", " \\", " ", " ", " "},
		     	         {" ", " ", " ", " ", " ","","/", " ", " ", " ", "", " ", "\\", " ", " "},
		     	         {" ", " ", " ", " ", "  /", " ", " ", " ", " ", "", "", "","\\", " ", " "},
		     	         {" ", " ", " ", " A", "B", "C", " ", " ", " ", " ", " ", "D", "E", "F", " ", " "},
		     	         {"1", " ", " |", "O", "O", "O", " |", " ", " ", " ", "|", "O", "O", "O", "|"},
		     	         {"2", " ", " |", "O", "O", "O", " |", " ", " ", " ", "|", "O", "O", "O", "|"},
		     	         {"3", " ", " |", "O", "O", "O", " |", " ", " ", " ", "|", "O", "O", "O", "|"},
		     	         {" ", " ", " ", "--", "--", "--",                       "--", "--", "--", "--", "--", " ", ""},
		     	         {"4", " ", " |", "O", "O", "O", " |", "--", "--",     "|", "O", "O", "O", "|"},
		     	         {"5", " ", " |", "O", "O", "O", " |", " ", " ", " ", "|", "O", "O", "O", "|"},
		     	         {"6", " ", " |", "O", "O", "O", " |", " ", " ", " ", "|", "O", "O", "O", "|"},
		     	         {"7", " ", " |", "O", "O", "O", " |", " ", " ", " ", "|", "O", "O", "O", "|"},
		     	         {"8", " ", " |", "O", "O", "O", " |", " ", " ", " ", "|", "O", "O", "O", "|"},
		     	         {" ", " ", " ", "--", "--", "--",                       "--", "--", "--", "--", "--", " ", " "},
		     	         {"9", "  ", "|", "O", "O", "O", " |", " ", " ", " ", "|", "O", "O", "O", "|"},
		     	         {"10", " ", "|", "O", "O", "O", " |", " ", " ", " ", "|", "O", "O", "O", "|"},
		     	         {"11", " ", "|", "O", "O", "O", " |", " ", " ", " ", "|", "O", "O", "O", "|"},
		     	         {"12", " ", "|", "O", "O", "O", " |", " ", " ", " ", "|", "O", "O", "O", "|"},
		     	         {"13", " ", "|", "O", "O", "O", " |", " ", " ", " ", "|", "O", "O", "O", "|"},
		     	         {"14", " ", "|", "O", "O", "O", " |", " ", " ", " ", "|", "O", "O", "O", "|"},
		     	         {"15", " ", "|", "O", "O", "O", " |", " ", " ", " ", "|", "O", "O", "O", "|"},
		     	         {"16", " ", "|", "O", "O", "O", " |", " ", " ", " ", "|", "O", "O", "O", "|"},
		     	         {" ", " ", " ", "--", "--", "--", "--", "--", "--", "--", "--", "--", " ", " ", " "},
		     	         {" ", " ", " ", "  ", " \\", " ", "", " ", " ", "   ", "/", "", " ", " ", " "},
		     	         {" ", " ", " ", " ", " ", "", "\\", " ", " ", " ", " ", " /", "", " ", " "},
		     	         {" ", " ", " ", " ", " ", "", "", "\\","","-","","-"," /", "", "", ""}
		     	     };
		     

		        int filledSeats = 0;
		        Random random =new Random();
		        while (filledSeats < 5) {
		            int row = random.nextInt(16) + 5; 
		            int col = random.nextInt(6);
		            int[] colIndices = {3, 4, 5, 11, 12, 13};
		            int selectedCol = colIndices[col];

		            if (airplane[row][selectedCol].equals("O")) {
		                airplane[row][selectedCol] = "X";
		                filledSeats++;
		            }
		        }
		    
		        drawAirplaneWithSeats(airplane);

		    
		        while (true) {
		            System.out.println("Please select a seat (row and column): ");
		            System.out.print("Row (valid rows for your class): ");
		            int minRow = 0, maxRow = 0;
		        
		         
		            switch (seatClassChoice) {
		                case 1:
		                    minRow = 5; maxRow = 7; 
		                    break;
		                case 2:
		                    minRow = 8; maxRow = 12; 
		                    break;
		                case 3:
		                    minRow = 13; maxRow = 20; 
		                    break;
		            }

		            System.out.println("Valid row numbers: " + (minRow - 4) + " to " + (maxRow -4));
		            int row=0;
		            if(minRow==5 && maxRow==7) {
		             row = input.nextInt()+4 ;
		            }
		            if(minRow==8 && maxRow==12) {
		             row = input.nextInt()+5 ;
		            }
		            if(minRow==13 && maxRow==20) {
		             row = input.nextInt()+6 ;	
		            }

		            if (row < minRow || row > maxRow) {
		                System.out.println("Invalid row! Please select a valid seat within your class range.");
		                continue;
		            }
		            

		         
		            System.out.print("Column (A-F): ");
		            String col = input.next().toUpperCase();
		            int colIndex = -1;

		            
		            switch (col) {
		                case "A": colIndex = 3; break;
		                case "B": colIndex = 4; break;
		                case "C": colIndex = 5; break;
		                case "D": colIndex = 11; break;
		                case "E": colIndex = 12; break;
		                case "F": colIndex = 13; break;
		                default:
		                    System.out.println("Invalid column choice.");
		                    continue;
		            }

		         
		            if (airplane[row][colIndex].equals("X")) {
		                System.out.println("This seat is already taken. Please select another one.");
		            } else {
		                airplane[row][colIndex] = "X";
		                System.out.println("You have successfully selected seat " + (row -4) + col);
		                break;
		            }
	        }
	            drawAirplaneWithSeats(airplane);  
		 }


	        
	 
	 
	    protected static class THY{
		 protected static void THYBusinessMeal() {
			    System.out.println("Welcome to THY Business Class!");
			    System.out.println("The meal menu is priced at a fixed rate of 30,000 TL and is included in the flight price.\n");
			    totalPrice=totalPrice+30000;

			    System.out.println("Please choose a fixed menu:");
			    System.out.println("1- Menu 1: Grilled Veal Chop, Lobster Tail, Caviar, Truffle Mash, Lemon Sorbet, Vintage Red Wine");
			    System.out.println("2- Menu 2: Black Cod, Oysters Rockefeller, Wild Mushrooms, Crème Brûlée, Champagne");
			    System.out.println("3- Menu 3: Rack of Lamb, Foie Gras, Roasted Garlic Mashed Potatoes, Mango Sorbet, French Champagne");
			    System.out.println("4- Menu 4: Seared Tuna, King Crab Legs, Saffron Risotto, Pistachio Baklava, Rose Wine");
			    System.out.println("Please enter the menu number (1-4): ");

			    String menuChoice = input.next();
			    while (!(menuChoice.equals("1") || menuChoice.equals("2") || menuChoice.equals("3") || menuChoice.equals("4"))) {
			        System.out.println("You entered an invalid option! Please enter a valid choice (1-4): ");
			        menuChoice = input.next();
			    }

			    System.out.println("\nYou have selected:");
			    switch (menuChoice) {
			        case "1":
			            System.out.println("Menu 1:");
			            System.out.println("Main Course: Grilled Veal Chop (with lobster tail and a side of truffle mashed potatoes)");
			            System.out.println("Appetizer: Caviar (served with smoked salmon and traditional accompaniments)");
			            System.out.println("Soup: Lemon Sorbet (light and refreshing)");
			            System.out.println("Beverage: Vintage Red Wine (exquisite and full-bodied)");
			            break;
			        case "2":
			            System.out.println("Menu 2:");
			            System.out.println("Main Course: Black Cod (served with a side of wild mushrooms and beurre blanc sauce)");
			            System.out.println("Appetizer: Oysters Rockefeller (with a delicate herb-butter sauce)");
			            System.out.println("Dessert: Crème Brûlée (rich and silky with a caramelized sugar top)");
			            System.out.println("Beverage: Champagne (sparkling and elegant)");
			            break;
			        case "3":
			            System.out.println("Menu 3:");
			            System.out.println("Main Course: Rack of Lamb (perfectly roasted and served with roasted garlic mashed potatoes)");
			            System.out.println("Appetizer: Foie Gras (smooth and delicate, served with fig chutney)");
			            System.out.println("Dessert: Mango Sorbet (light and tropical)");
			            System.out.println("Beverage: French Champagne (elegant and refined)");
			            break;
			        case "4":
			            System.out.println("Menu 4:");
			            System.out.println("Main Course: Seared Tuna (accompanied by king crab legs and saffron risotto)");
			            System.out.println("Appetizer: King Crab Legs (succulent and tender, served with lemon and garlic butter sauce)");
			            System.out.println("Dessert: Pistachio Baklava (rich and nutty with a sweet syrup coating)");
			            System.out.println("Beverage: Rose Wine (refreshing and aromatic)");
			            break;
			    }

			    System.out.println("\nYour order has been successfully completed!");
			    System.out.println("Have a good flight!");
			}

	     protected static void THYComfortMeal() {
	        System.out.println("Welcome to THY Comfort Class!");
	        System.out.println("The meal menu is priced at a fixed rate of 25,000 TL and is included in the flight price.\n");
	        totalPrice=totalPrice+25000;
	        System.out.println("Please choose a fixed menu:");
	        System.out.println("1- Menu 1: Herb-Crusted Salmon, Caesar Salad, Mushroom Soup, Tiramisu, Lemonade");
	        System.out.println("2- Menu 2: Grilled Lamb Chops, Greek Salad, Tomato Basil Soup, Cheesecake, Iced Tea");
	        System.out.println("3- Menu 3: Vegan Lasagna, Quinoa Salad, Pumpkin Soup, Sorbet, Mineral Water");
	        System.out.println("Please enter the menu number (1-3): ");

	        String menuChoice = input.next();
	        while (!(menuChoice.equals("1") || menuChoice.equals("2") || menuChoice.equals("3"))) {
	            System.out.println("You entered an invalid option! Please enter a valid choice (1-3): ");
	            menuChoice = input.next();
	        }

	        System.out.println("\nYou have selected:");
	        switch (menuChoice) {
	            case "1":
	                System.out.println("Menu 1:");
	                System.out.println("Main Course: Herb-Crusted Salmon (served with steamed vegetables)");
	                System.out.println("Appetizer: Caesar Salad (classic salad with croutons and Parmesan)");
	                System.out.println("Soup: Mushroom Soup (creamy and flavorful)");
	                System.out.println("Dessert: Tiramisu (a traditional Italian dessert)");
	                System.out.println("Beverage: Lemonade (fresh and refreshing)");
	                break;
	            case "2":
	                System.out.println("Menu 2:");
	                System.out.println("Main Course: Grilled Lamb Chops (served with roasted potatoes)");
	                System.out.println("Appetizer: Greek Salad (with feta cheese, olives, and fresh vegetables)");
	                System.out.println("Soup: Tomato Basil Soup (classic and hearty)");
	                System.out.println("Dessert: Cheesecake (rich and creamy)");
	                System.out.println("Beverage: Iced Tea (black or green tea with a hint of lemon)");
	                break;
	            case "3":
	                System.out.println("Menu 3:");
	                System.out.println("Main Course: Vegan Lasagna (layers of pasta with vegetables and vegan cheese)");
	                System.out.println("Appetizer: Quinoa Salad (with fresh herbs and citrus dressing)");
	                System.out.println("Soup: Pumpkin Soup (smooth and slightly sweet)");
	                System.out.println("Dessert: Sorbet (light and fruity)");
	                System.out.println("Beverage: Mineral Water (still or sparkling)");
	                break;
	        }

	        System.out.println("\nYour order has been successfully completed!");
	        System.out.println("Have a good flight!");
	    }
	
	     protected static void THYEconomyMeal() {
	         System.out.println("Welcome to THY Economy Class!");
	         System.out.println("The meal menu is priced at a fixed rate of 20,000 TL and is included in the flight price.\n");
	         totalPrice=totalPrice+20000;
	         System.out.println("Please choose a fixed menu:");
	         System.out.println("1- Menu 1: Chicken Sandwich, Mixed Greens Salad, Brownie, Water");
	         System.out.println("2- Menu 2: Vegetarian Wrap, Fresh Fruit, Cookie, Juice");
	         System.out.println("Please enter the menu number (1-2): ");

	         String menuChoice = input.next();
	         while (!(menuChoice.equals("1") || menuChoice.equals("2"))) {
	             System.out.println("You entered an invalid option! Please enter a valid choice (1-2): ");
	             menuChoice = input.next();
	         }

	         System.out.println("\nYou have selected:");
	         switch (menuChoice) {
	             case "1":
	                 System.out.println("Menu 1:");
	                 System.out.println("Main Course: Chicken Sandwich (served with a small side of chips)");
	                 System.out.println("Appetizer: Mixed Greens Salad (light vinaigrette dressing)");
	                 System.out.println("Dessert: Brownie (rich chocolate flavor)");
	                 System.out.println("Beverage: Water (still or sparkling)");
	                 break;
	             case "2":
	                 System.out.println("Menu 2:");
	                 System.out.println("Main Course: Vegetarian Wrap (filled with grilled vegetables and hummus)");
	                 System.out.println("Appetizer: Fresh Fruit (a selection of seasonal fruits)");
	                 System.out.println("Dessert: Cookie (soft and chewy)");
	                 System.out.println("Beverage: Juice (orange or apple)");
	                 break;
	         }

	         System.out.println("\nYour order has been successfully completed!");
	         System.out.println("Have a good flight!");
	     }
	 }


		 
	 
	           protected static class Pegasus{
		        protected static void PegasusBusinessMeal() {
			    System.out.println("Welcome to Pegasus Business Class!");
			    System.out.println("The meal menu is priced at a fixed rate of 25,000 TL and is included in the flight price.\n");
			    totalPrice=totalPrice+25000;
			    System.out.println("Please choose a fixed menu:");
			    System.out.println("1- Menu 1: Grilled Lobster Tail, Truffle Mashed Potatoes, Lobster Bisque, Chocolate Mousse,Champagne");
			    System.out.println("2- Menu 2: Filet Mignon, Grilled Asparagus, French Onion Soup, Tiramisu, Red Wine");
			    System.out.println("3- Menu 3: Pan-Seared Sea Bass, Saffron Risotto, Cream of Mushroom Soup, Vanilla Panna Cotta,Sparkling Water");
			    System.out.println("4- Menu 4: Wagyu Beef Steak, Grilled Vegetables, Foie Gras Soup, Raspberry Sorbet, Champagne");
			    System.out.println("Please enter the menu number (1-4): ");

			    String menuChoice = input.next();
			    while (!menuChoice.equals("1") && !menuChoice.equals("2") && !menuChoice.equals("3") && !menuChoice.equals("4")) {
			        System.out.println("You entered an invalid option! Please enter a valid choice (1-4): ");
			        menuChoice = input.next();
			    }

			    System.out.println("\nYou have selected:");
			    switch (menuChoice) {
			        case "1":
			            System.out.println("Menu 1:");
			            System.out.println("Main Course: Grilled Lobster Tail (served with truffle mashed potatoes)");
			            System.out.println("Soup: Lobster Bisque (creamy and flavorful)");
			            System.out.println("Dessert: Chocolate Mousse (rich and decadent)");
			            System.out.println("Beverage: Champagne (sparkling and premium)");
			            break;
			        case "2":
			            System.out.println("Menu 2:");
			            System.out.println("Main Course: Filet Mignon (tender and perfectly cooked, with grilled asparagus)");
			            System.out.println("Soup: French Onion Soup (classic and rich in flavor)");
			            System.out.println("Dessert: Tiramisu (light and creamy)");
			            System.out.println("Beverage: Red Wine (full-bodied and smooth)");
			            break;
			        case "3":
			            System.out.println("Menu 3:");
			            System.out.println("Main Course: Pan-Seared Sea Bass (served with saffron risotto)");
			            System.out.println("Soup: Cream of Mushroom Soup (rich and creamy)");
			            System.out.println("Dessert: Vanilla Panna Cotta (smooth and delicate)");
			            System.out.println("Beverage: Sparkling Water (refreshing and crisp)");
			            break;
			        case "4":
			            System.out.println("Menu 4:");
			            System.out.println("Main Course: Wagyu Beef Steak (succulent and marbled, served with grilled vegetables)");
			            System.out.println("Soup: Foie Gras Soup (luxuriously rich and creamy)");
			            System.out.println("Dessert: Raspberry Sorbet (refreshing and tangy)");
			            System.out.println("Beverage: Champagne (sparkling and premium)");
			            break;
			    }
			}

		 protected static void PegasusComfortMeal() {
			    System.out.println("Welcome to Pegasus Comfort Class!");
			    System.out.println("The meal menu is priced at a fixed rate of 20,000 TL and is included in the flight price.\n");
			    totalPrice=totalPrice+20000;
			    System.out.println("Please choose a fixed menu:");
			    System.out.println("1- Menu 1: Grilled Chicken Wrap, Mixed Nuts, Chocolate Muffin, Soft Drink (Coca-Cola or Sprite)");
			    System.out.println("2- Menu 2: Pasta with Tomato Sauce, Crackers with Cheese, Fruit Cup (seasonal), Tea");
			    System.out.println("3- Menu 3: Vegetarian Meal (grilled vegetables with rice), Soft Drink (Fanta or Sprite), Fruit Cup");
			    System.out.println("Please enter the menu number (1-3): ");

			    String menuChoice = input.next();
			    while (!menuChoice.equals("1") && !menuChoice.equals("2") && !menuChoice.equals("3")) {
			        System.out.println("You entered an invalid option! Please enter a valid choice (1-3): ");
			        menuChoice = input.next();
			    }

			    System.out.println("\nYou have selected:");
			    switch (menuChoice) {
			        case "1":
			            System.out.println("Menu 1:");
			            System.out.println("Main Course: Grilled Chicken Wrap (served with a light salad)");
			            System.out.println("Snack: Mixed Nuts (salted or unsalted)");
			            System.out.println("Dessert: Chocolate Muffin (rich and moist)");
			            System.out.println("Beverage: Soft Drink (Coca-Cola or Sprite)");
			            break;
			        case "2":
			            System.out.println("Menu 2:");
			            System.out.println("Main Course: Pasta with Tomato Sauce (classic and flavorful)");
			            System.out.println("Snack: Crackers with Cheese (savory and satisfying)");
			            System.out.println("Dessert: Fruit Cup (fresh seasonal fruits)");
			            System.out.println("Beverage: Tea (freshly brewed)");
			            break;
			        case "3":
			            System.out.println("Menu 3:");
			            System.out.println("Main Course: Vegetarian Meal (grilled vegetables with rice or couscous)");
			            System.out.println("Snack: Soft Drink (Fanta or Sprite)");
			            System.out.println("Dessert: Fruit Cup (fresh and healthy)");
			            break;
			    }
			}

		 protected static void PegasusEconomyMeal() {
			    System.out.println("Welcome to Pegasus Economy Class!");
			    System.out.println("The meal menu is priced at a fixed rate of 15,000 TL and is included in the flight price.\n");
			    totalPrice=totalPrice+15000;
			    System.out.println("Please choose a fixed menu:");
			    System.out.println("1- Menu 1: Chicken Sandwich, Mini Pretzels, Cookie (chocolate chip), Soft Drink (Coca-Cola or Sprite)");
			    System.out.println("2- Menu 2: Vegetable Pasta with Tomato Sauce, Chocolate Bar, Pudding Cup (vanilla), Tea");
			    System.out.println("Please enter the menu number (1-2): ");

			    String menuChoice = input.next();
			    while (!menuChoice.equals("1") && !menuChoice.equals("2")) {
			        System.out.println("You entered an invalid option! Please enter a valid choice (1-2): ");
			        menuChoice = input.next();
			    }

			    System.out.println("\nYou have selected:");
			    switch (menuChoice) {
			        case "1":
			            System.out.println("Menu 1:");
			            System.out.println("Main Course: Chicken Sandwich");
			            System.out.println("Snack: Mini Pretzels");
			            System.out.println("Dessert: Cookie (chocolate chip or oatmeal)");
			            System.out.println("Beverage: Soft Drink (Coca-Cola or Sprite)");
			            break;
			        case "2":
			            System.out.println("Menu 2:");
			            System.out.println("Main Course: Vegetable Pasta (with light tomato sauce)");
			            System.out.println("Snack: Chocolate Bar");
			            System.out.println("Dessert: Pudding Cup (vanilla or chocolate)");
			            System.out.println("Beverage: Tea");
			            break;
			    }

			    System.out.println("Your order has been completed successfully!");
			    System.out.println("Have a pleasant flight!");
			}

	 }
	 
	 
	 
	          protected static class AtlasJet{
		       protected static void AtlasJetBusinessMeal() {
			    System.out.println("Welcome to AtlasJet Business Class!");
			    System.out.println("The meal menu is priced at a fixed rate of 20,000 TL and is included in the flight price.\n");
			    totalPrice=totalPrice+20000;
			    System.out.println("Please choose a fixed menu:");
			    System.out.println("1- Menu 1: Grilled Chicken (served with rice or seasonal vegetables), Cheese Selection, Tomato Soup, Baklava, Freshly Squeezed Orange Juice");
			    System.out.println("2- Menu 2: Grilled Fish (with roasted potatoes and herbs), Mixed Nuts, Chicken Soup, Chocolate Brownie, Soft Drinks (Coca-Cola or Sprite)");
			    System.out.println("3- Menu 3: Beef Steak (served with a creamy mushroom sauce and mashed potatoes), Olive Mix, Tomato Soup, Fruit Tart, Turkish Tea");
			    System.out.println("4- Menu 4: Vegetarian Pasta (with a rich tomato-basil sauce), Mixed Nuts, Chicken Soup, Cream Pudding (chocolate), Coffee (espresso or cappuccino)");

			    System.out.println("Please enter the menu number (1-4): ");
			    String menuChoice = input.next();
			    while (!menuChoice.equals("1") && !menuChoice.equals("2") && !menuChoice.equals("3") && !menuChoice.equals("4")) {
			        System.out.println("You entered an invalid option! Please enter a valid choice (1-4): ");
			        menuChoice = input.next();
			    }

			    System.out.println("\nYou have selected:");
			    switch (menuChoice) {
			        case "1":
			            System.out.println("Menu 1:");
			            System.out.println("Main Course: Grilled Chicken (served with rice or seasonal vegetables)");
			            System.out.println("Appetizer: Cheese Selection (local and imported varieties)");
			            System.out.println("Soup: Tomato Soup (with croutons)");
			            System.out.println("Dessert: Baklava (traditional Turkish sweet)");
			            System.out.println("Beverage: Freshly Squeezed Orange Juice");
			            break;
			        case "2":
			            System.out.println("Menu 2:");
			            System.out.println("Main Course: Grilled Fish (with roasted potatoes and herbs)");
			            System.out.println("Appetizer: Mixed Nuts (almonds, pistachios, and walnuts)");
			            System.out.println("Soup: Chicken Soup (light and comforting)");
			            System.out.println("Dessert: Chocolate Brownie (rich and moist)");
			            System.out.println("Beverage: Soft Drinks (Coca-Cola or Sprite)");
			            break;
			        case "3":
			            System.out.println("Menu 3:");
			            System.out.println("Main Course: Beef Steak (served with a creamy mushroom sauce and mashed potatoes)");
			            System.out.println("Appetizer: Olive Mix (green and black olives with herbs)");
			            System.out.println("Soup: Tomato Soup (with croutons)");
			            System.out.println("Dessert: Fruit Tart (light and refreshing)");
			            System.out.println("Beverage: Turkish Tea");
			            break;
			        case "4":
			            System.out.println("Menu 4:");
			            System.out.println("Main Course: Vegetarian Pasta (with a rich tomato-basil sauce)");
			            System.out.println("Appetizer: Mixed Nuts (almonds, pistachios, and walnuts)");
			            System.out.println("Soup: Chicken Soup (light and comforting)");
			            System.out.println("Dessert: Cream Pudding (chocolate or vanilla)");
			            System.out.println("Beverage: Coffee (espresso or cappuccino)");
			            break;
			    }

			    System.out.println("Your order has been completed successfully!");
			    System.out.println("Have a good flight!");
			}

		 protected static void AtlasJetComfortMeal() {
			    System.out.println("Welcome to AtlasJet Comfort Class!");
			    System.out.println("The meal menu is priced at a fixed rate of 15,000 TL and is included in the flight price.\n");
			    totalPrice=totalPrice+15000;
			    System.out.println("Please choose a fixed menu:");
			    System.out.println("1- Menu 1: Grilled Salmon (with quinoa and steamed vegetables), Hummus and Pita Bread, Apple Pie, Fresh Orange Juice");
			    System.out.println("2- Menu 2: Spaghetti Bolognese, Caesar Salad, Chocolate Cake, Soft Drinks (Coca-Cola, Sprite, or Fanta)");
			    System.out.println("3- Menu 3: Chicken Caesar Wrap, Vegetable Spring Rolls, Rice Pudding, Fresh Lemonade");

			    System.out.println("Please enter the menu number (1-3): ");
			    String menuChoice = input.next();
			    while (!menuChoice.equals("1") && !menuChoice.equals("2") && !menuChoice.equals("3")) {
			        System.out.println("You entered an invalid option! Please enter a valid choice (1-3): ");
			        menuChoice = input.next();
			    }

			    System.out.println("\nYou have selected:");
			    switch (menuChoice) {
			        case "1":
			            System.out.println("Menu 1:");
			            System.out.println("Main Course: Grilled Salmon (with quinoa and steamed vegetables)");
			            System.out.println("Snack: Hummus and Pita Bread");
			            System.out.println("Dessert: Apple Pie");
			            System.out.println("Beverage: Fresh Orange Juice");
			            break;
			        case "2":
			            System.out.println("Menu 2:");
			            System.out.println("Main Course: Spaghetti Bolognese");
			            System.out.println("Snack: Caesar Salad");
			            System.out.println("Dessert: Chocolate Cake");
			            System.out.println("Beverage: Soft Drinks (Coca-Cola, Sprite, or Fanta)");
			            break;
			        case "3":
			            System.out.println("Menu 3:");
			            System.out.println("Main Course: Chicken Caesar Wrap");
			            System.out.println("Snack: Vegetable Spring Rolls");
			            System.out.println("Dessert: Rice Pudding");
			            System.out.println("Beverage: Fresh Lemonade");
			            break;
			    }

			    System.out.println("Your order has been completed successfully!");
			    System.out.println("Have a wonderful flight with AtlasJet!");
			}

		 protected static void AtlasJetEconomyMeal() {
			    System.out.println("Welcome to AtlasJet Economy Class!");
			    System.out.println("The meal menu is priced at a fixed rate of 10,000 TL and is included in the flight price.\n");
			    totalPrice=totalPrice+10000;
			    System.out.println("Please choose a fixed menu:");
			    System.out.println("1- Menu 1: Chicken with Rice (served with steamed vegetables), Baklava, Fresh Orange Juice");
			    System.out.println("2- Menu 2: Pasta with Tomato Sauce, Yogurt with Honey, Soft Drinks (Coca-Cola or Sprite)");

			    System.out.println("Please enter the menu number (1-2): ");
			    String menuChoice = input.next();
			    while (!menuChoice.equals("1") && !menuChoice.equals("2")) {
			        System.out.println("You entered an invalid option! Please enter a valid choice (1-2): ");
			        menuChoice = input.next();
			    }

			    System.out.println("\nYou have selected:");
			    switch (menuChoice) {
			        case "1":
			            System.out.println("Menu 1:");
			            System.out.println("Main Course: Chicken with Rice (served with steamed vegetables)");
			            System.out.println("Dessert: Baklava");
			            System.out.println("Beverage: Fresh Orange Juice");
			            break;
			        case "2":
			            System.out.println("Menu 2:");
			            System.out.println("Main Course: Pasta with Tomato Sauce");
			            System.out.println("Dessert: Yogurt with Honey");
			            System.out.println("Beverage: Soft Drinks (Coca-Cola or Sprite)");
			            break;
			    }

			    System.out.println("Your order has been completed successfully!");
			    System.out.println("Thank you for choosing AtlasJet. Have a great flight!");
			}

}
	 
}
