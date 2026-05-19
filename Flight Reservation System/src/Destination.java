import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

  public class Destination {
    Scanner scanner = new Scanner(System.in);

    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
    DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");
    LocalDateTime currentDateTime = LocalDateTime.now(); 
    String currentDate = currentDateTime.toLocalDate().toString();
    String currentTime = currentDateTime.toLocalTime().toString();
    
    
    LocalDateTime timePlus15;
    LocalDateTime timeMinus15;
    LocalDateTime time;

	private LocalDateTime userDateTime;

    protected void showDestination() {
    	LocalDateTime timePlus15 = userDateTime.plusMinutes(15);
        LocalDateTime timeMinus15 = userDateTime.minusMinutes(15);
        
    	 String time = userDateTime.toLocalTime().toString();
    	 System.out.println("Enter the destination\n");
         String city=scanner.nextLine().trim().toLowerCase();
         Passenger.destination=city;
         System.out.println("Enter the company");
         String company=scanner.nextLine().trim().toLowerCase();
         Passenger.company=company;
         

         if(city.equals("İstanbul-İzmir")|| city.equals("İzmir")||city.equals("izmir")|| city.equals("istanbul-izmir"))
         {
             while(true)
             {
                 if(Passenger.company.equals("Pegasus")|| Passenger.company.equals("pegasus"))
                 {
                 	Passenger.time=timePlus15.format(timeFormatter); 
                 	break;
                 }
                 else if(Passenger.company.equals("AtlasJet")||Passenger.company.equals("Atlas Jet")|| Passenger.company.equals("atlasjet") || Passenger.company.equals("atlas jet"))
                 {
                 	Passenger.time=timeMinus15.format(timeFormatter);

                 	break;
                 }
                 else if(Passenger.company.equals("THY")||Passenger.company.equals("thy"))
                 {
                 	Passenger.time=time;

                 	break;
                 }
                 else
                 	System.out.println("İnvalid choose please try again");
             }	
         }
         else if(city.equals("İstanbul-Bodrum")|| city.equals("Bodrum")||city.equals("bodrum")|| city.equals("istanbul-bodrum"))
         {
         	while(true)
             {
                 if(Passenger.company.equals("Pegasus")|| Passenger.company.equals("pegasus"))
                 {
                 	
                 	Passenger.time=timeMinus15.format(timeFormatter);

                 	break;
                 }
                 else if(Passenger.company.equals("AtlasJet")||Passenger.company.equals("Atlas Jet")|| Passenger.company.equals("atlasjet") || Passenger.company.equals("atlas jet"))
                 {
                 	Passenger.time=time;
                 	
                 	break;
                 }
                 else if(Passenger.company.equals("THY")|| Passenger.company.equals("thy"))
                 {
                 	Passenger.time=timePlus15.format(timeFormatter);

                 	break;
                 }
                 else
                 	System.out.println("İnvalid choose please try again");
             }	
         }
         
         else if (city.equals("İstanbul-Ankara")|| city.equals("Ankara")||city.equals("ankara")|| city.equals("istanbul-ankara"))
         {
         	while(true)
             {
                 if(Passenger.company.equals("Pegasus")||Passenger.company.equals("pegasus") )
                 {
                 	Passenger.time=time;
                 	break;
                 }
                 else if(Passenger.company.equals("AtlasJet")||Passenger.company.equals("Atlas Jet")|| Passenger.company.equals("atlasjet") || Passenger.company.equals("atlas jet"))
                 {
                 	Passenger.time=timePlus15.format(timeFormatter);
                 	
                 	break;
                 }
                 else if(Passenger.company.equals("THY")||Passenger.company.equals("thy"))
                 {
                 	Passenger.time=timeMinus15.format(timeFormatter);                       
                 	break;
                 }
                 else
                 	System.out.println("İnvalid choose please try again");
             }	
         }
         else
         	System.out.println("İnvalid choose choose again ");
         
    }

    protected void showDate() {
    	  


          System.out.println("Current Date: " + currentDate);
          System.out.println("Current Time: " + currentTime);

          System.out.println("Please enter the date and time of your travel (yyyy-MM-dd HH:mm format): ");
          while (true) {
              String input = scanner.nextLine();
                  userDateTime = LocalDateTime.parse(input, formatter); 
                 
                  if (userDateTime.isAfter(currentDateTime)) {
                      System.out.println("You have entered a valid date, your reservation date and time: " + userDateTime.format(formatter));


                      String date = userDateTime.toLocalDate().toString();
                      
                      
                      
                      Passenger.date=date;
                      
                      
                      LocalDateTime timePlus15 = userDateTime.plusMinutes(15);
                      LocalDateTime timeMinus15 = userDateTime.minusMinutes(15);
                      
                      System.out.println("\n|Companies/Destinations    | İstanbul-İzmir | İstanbul-Bodrum | İstanbul-Ankara |");
                      System.out.println("|-----------------------   |--------------- |-----------------|-----------------|");
                      System.out.printf("| Pegasus                  | %s          | %s           | %s           |\n",
                              timePlus15.format(timeFormatter), timeMinus15.format(timeFormatter), userDateTime.format(timeFormatter));
                      System.out.printf("| Atlas Jet                | %s          | %s           | %s           |\n",
                              timeMinus15.format(timeFormatter), userDateTime.format(timeFormatter), timePlus15.format(timeFormatter));
                      System.out.printf("| THY                      | %s          | %s           | %s           |\n",
                              userDateTime.format(timeFormatter), timePlus15.format(timeFormatter), timeMinus15.format(timeFormatter));
                      break;
                  }
                  else 
                	  System.out.println("Please enter a valid date!");
                	 
     
          }
    }

    protected void showTicketInfo() {
        System.out.println("Name: " + Passenger.name +
                "\nSurname: " + Passenger.surname +
                "\nPersonal ID: " + Passenger.TC +
                "\nReservation Company Name: " + Passenger.company +
                "\nReservation Date: " + Passenger.date +
                "\nReservation Time: " + Passenger.time +
                "\nReservation Destination: " + Passenger.destination +
                "\nReservation Seat: " + Passenger.seat);
    }
  } 
