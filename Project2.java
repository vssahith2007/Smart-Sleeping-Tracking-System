package Hackathon;
import java.util.*;
import java.io.*;

class UserException extends Exception
{
	UserException(String msg)
	{
		super(msg);
	}
}

class User {
    int age;
    String name;
    double bedtime;
	 double sleeptime;
	double wakeup_time;
	double no_of_disturbances;
    double[]  no_of_minutes;

   User(int age, String name,double bedtime, double sleeptime, double wakeup_time, int no_of_disturbances,double[] no_of_minutes) {
        this.age = age;
        this.name = name;
        this.bedtime=bedtime;
		this.sleeptime=sleeptime;
		this.wakeup_time=wakeup_time;
		this.no_of_disturbances=no_of_disturbances;
		this.no_of_minutes =no_of_minutes;
    }

   public  double cal_effective_time(double sum)
	{
      return ((sleeptime-wakeup_time)*60-sum);
	}
  
	
	 void display() {
	        System.out.println(age + "    " + name+"    "+bedtime+"    "+sleeptime+"    "+wakeup_time+"    "
	 +no_of_disturbances);
	    }
   
    }


public class Project2
{
	
	static
	{
		System.out.println("===================================================================================");
		System.out.println("                          😴 SLEEP TRACKING SYSTEM 😴                              ");
		System.out.println("===================================================================================");
	}
    public static void main(String[] args) throws UserException
    {
        Scanner sc = new Scanner(System.in);
        User[] patient = new User[5];
        int count = 0;

        while (true)
        {
            System.out.println();
            System.out.println("\nCHOOSE THE PATHWAY ➡");
            System.out.println("👉 (1)Add patient");
            System.out.println("👉 (2)Display patients");
            System.out.println("👉 (3)Save to Report");
            System.out.println("👉 (4)Calculate effective sleeping time");
            System.out.println("👉 (5)Analysing and Suggestions");
            System.out.println("👉 (6)Exit");
            System.out.print("Enter choice(1/2/3/4/5/6): ");

            int choice;
            try
            {
               choice = sc.nextInt();
            } catch (InputMismatchException e)
            {
                System.out.println("Invalid input!");
                sc.next();
                continue;
            }
               try
                 {
            switch (choice) 
            {

                case 1:
                   {
                        System.out.print("Enter Age: ");
                        int age = sc.nextInt();
                        if(age<0 )
                        	throw new UserException("You are not born yet!");
                        if(age>100)
                        	throw new UserException("You lived a long life!");
                        sc.nextLine();

                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();
                        
                        System.out.println("Set goal for sleep duration  "
                        		+ "(No of hrs)");
     					double goal=sc.nextDouble();
     					
                         System.out.println("Time to bed");
     					double bedtime=sc.nextDouble();
     					System.out.println("Actual sleep time");
     					double sleeptime=sc.nextDouble();
     					System.out.println("Wake up time");
     					double wakeup_time=sc.nextDouble();
     					System.out.println("Number of disturbances:");
     					int q=sc.nextInt();
     					double sum=0;
     					System.out.println("Enter minutes for each disturbance");
     					double[] arr=new double[q];
     					for(int i=0;i<q;i++)
     						{arr[i]=sc.nextDouble();
     						sum+=arr[i];
     						}
     					patient[count++]=new User(age,name,bedtime,sleeptime,wakeup_time,q,arr);
     		       System.out.println("Patient added successfully!");
                     
                    break;
                   }

                case 2:
                    if (count == 0)
                    {
                        System.out.println("No patients found.");
                    } else 
                    {
                        System.out.println("Age    Name   Bedtime    Sleeptime   Wakeup_Time  No of Disturbances ");
                        for (int i = 0; i < count; i++)
                        {
                            patient[i].display();
                          
                        }
                       
                    }
                    
                    break;

                case 3:
                    FileWriter fw = new FileWriter("C://Sample/reportt.txt,true"); 
                        for (int i = 0; i <count; i++) 
                        {
                        	fw.write("Age         || Name:      || BedTime:       ||Sleep Time:     ||Wakeup Time: ");
                            fw.write(patient[i].age + "," + patient[i].name +","+patient[i].bedtime+","+patient[i].sleeptime+","+patient[i].wakeup_time+","+patient[i].no_of_disturbances);
                        }
                        System.out.println("Data saved to file!");
                       fw.close();
                    break;

                case 4:
                	if(count>=patient.length)
					{
						System.out.println("Array size is full");
						break;
					}
					System.out.println("Enter name");
					String n=sc.nextLine();
					sc.nextLine();
					System.out.println("Enter age");
					int m=sc.nextInt();
					if(m<0 )
                    	throw new UserException("You are not born yet!");
                    if(m>100)
                    	throw new UserException("You lived a long life!");
					System.out.println("Time to bed");
					double bedtime=sc.nextDouble();
					System.out.println("Actual sleep time");
					double sleeptime=sc.nextDouble();
					System.out.println("Wake up time");
					double wakeup_time=sc.nextDouble();
					System.out.println("Number of disturbances:");
					int q=sc.nextInt();
					int sum=0;
					System.out.println("Enter minutes for each disturbance");
					double[] arr=new double[q];
					for(int i=0;i<q;i++)
						{arr[i]=sc.nextDouble();
						sum+=arr[i];
						}
						for(int i=0;i<=1;i++) {
					patient[i]=new User(m,n,bedtime,sleeptime,wakeup_time,q,arr);
					double efftime=patient[i].cal_effective_time(sum);
					System.out.println("Effective Sleep Time(in min): "+patient[i].cal_effective_time(sum));}
					break;         

                case 5:
                	System.out.println("Ideal minimum sleep according to age factor:"
                			+ "         Age(1-4): Min Sleep=12 hr\n"
                			+ "         Age(4-10): Min Sleep=10hr\n"
                			+ "Age(10-18): Min Sleep=8 hr\n"
                			+ "Age(19-40): Min Sleep=6 hr\n"
                			+ "Age(41-100): Min Sleep=5 hr\n");
                			
                	
                	           System.out.println("Analysis and Suggestions:");
                	           System.out.println("Difference between minimum sleep and effective sleep more than 7:"
                	           		+ "User requires severe monitoring,proper sleep and diet to have an healthy future!!");
                	           System.out.println("Difference between minimum sleep and effective sleep more than 5:"
                	        		   +" User is detoriating his/her health neglecting the consequences of lack of sleep");
                	           System.out.println("Difference between minimum sleep and effective sleep more than 3:"
                	        		   +" User has to keep his sleep record in track");
                	           System.out.println("Difference between minimum sleep and effective sleep more than 1:"
                	           		+ "           User must take care of his sleep routine");
                	           
                	        	
                	           break;
                    
                    
                    
                case 6:
                    System.out.println("Exiting...");
                    break;

                default:
              
                   System.out.println("Invalid choice!");
                   }
                   }
                   catch(Exception e)
                   {
                	   System.out.println("Error: "+e.getMessage());
                       sc.nextLine();
                   }
               finally
               {
            	   System.out.println("Code executed,process stopped!");
               }
        }
    }
}

        
    




