import java.io.IOException;
import java.util.Scanner;

public class Main {
	
	

	public static void main(String[] args) throws IOException {
	Scanner input=new Scanner(System.in);
     Account account = new Account();
	 Destination destination=new Destination();
     
	  String accountChoose = null;

      // Sign up
      System.out.println("Welcome to the Flight Reservation System!");
      System.out.println("If you have a account choose Log In");
      System.out.println("If you haven't account choose Sign Up");
      System.out.print("Enter your choice: ");
      accountChoose= input.nextLine();
      
      if (accountChoose.equalsIgnoreCase("Log In"))
      {
      	System.out.println("\nPlease log in to proceed.");
      	account.LogIn();
      }
      else if (accountChoose.equalsIgnoreCase("Sign Up"))
      {
      	
			account.SignUp();
      }
      else
      {
      	System.out.println("Invalid choose");
      	System.exit(0);
      }
	 
	 destination.showDate();
     destination.showDestination();
     
     
     Company.seatSelection();
     System.out.println();
     System.out.println("Seat Selection is completed successfully!");
     while(true) {	 
     if(Company.selection==1) {
    	 if(Company.getSelection==1) {
    		 Company.THY.THYBusinessMeal();
    		 break;
       }
    	 if(Company.getSelection==2) {
    		 Company.THY.THYComfortMeal();
    		 break;
    	 }
    	 if(Company.getSelection==3) {
    		 Company.THY.THYEconomyMeal();
    		 break;
    	 }
     }
     
     if(Company.selection==2) {
    	 if(Company.getSelection==1) {
    		 Company.Pegasus.PegasusBusinessMeal();
    		 break;
    	 }
    	 if(Company.getSelection==2) {
    		 Company.Pegasus.PegasusComfortMeal();
    		 break;
    	 }
    	 if(Company.getSelection==3) {
    		 Company.Pegasus.PegasusEconomyMeal();
    		 break;
    	 }
     }
     
     if(Company.selection==3) {
    	 if(Company.getSelection==1) {
    		 Company.AtlasJet.AtlasJetBusinessMeal();
    		 break;
    	 }
    	 if(Company.getSelection==2) {
    		 Company.AtlasJet.AtlasJetComfortMeal();
    		 break;
    	 }
    	 if(Company.getSelection==3) {
    		 Company.AtlasJet.AtlasJetEconomyMeal();
    		 break;
    	 }
    	 	 
     }
     
     
	}
     account.Payment();
}
	 

}