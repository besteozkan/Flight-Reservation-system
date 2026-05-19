
import java.util.Scanner;
import java.io.*;

public class Account {
	 
	String name, surname, password, phone_Number;
	Scanner input = new Scanner(System.in);
	File file = new File("orderHistory.txt");

	public void SignUp() throws IOException
	{
	  FileWriter fWriter = new FileWriter(file, true);
	  BufferedWriter bWriter = new BufferedWriter(fWriter);
	  System.out.println("Enter your name: ");
	  name = input.nextLine();
	  // Passenger.name = name
	  
	  if (name.isEmpty())
	  {
		  System.out.println("Name cannot be empty. Please enter name. ");
		  return;
	  }   
	
	  
	  System.out.println("Enter your surname");
	  surname = input.nextLine();
	  
	  if (surname.isEmpty())
	  {
		  System.out.println("Surname cannot be empty. Please enter surname. ");
		  return;
	  }   
	  
	  System.out.println("Enter your password: ");
	  password = input.nextLine();
	  
	  if (password.isEmpty())
	  {
		  System.out.println("Password cannot be empty. Please enter password. ");
		  return;
	  }	  
	  
	  System.out.println("Enter your phone number: ");
      phone_Number = input.nextLine();
      
      if (phone_Number.isEmpty()) 
      {
          System.out.println("Phone number cannot be empty. Please enter phone number.");
          SignUp();
      }
      if (phone_Number.length() != 11)
      {
    	  System.out.println("Phone number has to be 11 digits!");
    	  SignUp();
      }
     
      bWriter.write(name + " " + surname + " " + password + " " + phone_Number);
      bWriter.newLine();
      
      bWriter.close();
      
      System.out.println("Sign-up successful! Welcome, " + name + " " + surname + ".");
	}

		
    public void LogIn() throws IOException
    {
    	FileReader fReader = new FileReader(file);
    	BufferedReader bReader = new BufferedReader(fReader);
    
		System.out.print("Enter your name and surname: "); 
        String inputName = input.nextLine();

        System.out.print("Enter your password: ");
        String inputPassword = input.nextLine();
        
        boolean isAuthenticated = false; 
        String line;
        
        while ((line = bReader.readLine()) != null)
        {
        	 String[] credentials = line.split(" ");
             if (credentials.length >= 4) 
             { 
                 String Sname = credentials[0].trim() + " " + credentials[1].trim(); 
                 String Spassword = credentials[2].trim();
                 
                 if (inputName.equals(Sname) && inputPassword.equals(Spassword)) 
                 {
                     isAuthenticated = true;
                     System.out.println("Log-in successful! Welcome back, " + Sname + ".");
                     break;
                 }}}
          bReader.close();
      
         if (!isAuthenticated) // THIS PART WILL BE TAKEN FROM TXT Files
          {
            System.out.println("Wrong name or password! Do you want to try again? (yes/no): ");
            String choice = input.nextLine().trim().toLowerCase();
  
                if (choice.equals("yes"))
                {
                	LogIn();
                } 
                else if (choice.equals("no"))
                {
                    System.out.println("Have a nice day");
                    System.exit(0);
                } 
                 else 
                {
                    System.out.println("Invalid option. Please enter 'yes' or 'no'.");
                }}}
             

	public void Payment() throws IOException
	{
		int totalPrice=Company.totalPrice;
		System.out.println("Total price:" + totalPrice + "TL.");
		int money = 0;
		
		while(true)
		{
		System.out.print("Please enter the money: ");
	    money = input.nextInt();
		input.nextLine();
		   
		  
		if (money >= totalPrice)
		{
			int change = money - totalPrice;
			System.out.println("Payment succesful! Your change is " + change);
			System.out.println("Thank you for choosing us. Have a nice flight!");
			break;
		}
		
		
			int remain = totalPrice - money;	
			
			System.out.println("Insufficent funds! You need "+ remain +" TL more.");
			System.out.println("1- Add Money // 2- Exit the program");
			System.out.print("Choose an option: ");
			
			int choose = input.nextInt();
			input.nextLine();
			
			System.out.println("----------------------------------------------------------------------------------");
			
			if (choose == 1)
			{
				while (money < totalPrice)
				{
		          System.out.println("Total Price:" + totalPrice + " TL  Your money:" + money + " TL Remain price:" + remain + "TL");
		          System.out.print("Enter the remain money: ");
		          int cashIn = input.nextInt();
		          input.nextLine();
		          money += cashIn;
		          remain = totalPrice - money;
		         
		          if (money >= totalPrice) 
		          {
	                    int change = money - totalPrice;
	                    System.out.println("Payment successful! Your change is " + change + " TL.");
	                    System.out.println("Thank you for choosing us. Have a nice flight!");
	                    return;
	                } 
		          else 
	               {
	                    System.out.println("Still insufficient funds. You need " + remain + " TL more.");
	               }
				}
			 }
			else if (choose == 2)
			  {
				  System.out.println("Payment cancelled. Have a nice day");
				  break;
			  } 
		    else
			  {
				  System.out.println("Invalid option. Please try again.");
			  }
		    }
		 int point = ((totalPrice / 100) * 15);
		 System.out.println("Congrulations you got " + point + "point from purchase");
	      }     
        }

