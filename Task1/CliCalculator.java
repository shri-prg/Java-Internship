import java.util.Scanner;

public class CliCalculator{
    public static void main(String [] args)
    {   
        Scanner sc = new Scanner(System.in);
        
            while(true)
            {
                try {
                    System.out.println("Do you want to perform a calculation? (yes/no): ");
                    String choice = sc.next();
                    if (choice.equalsIgnoreCase("no")) {
                        System.out.println("Exiting the calculator. Goodbye!");
                        break;
                    } else if (!choice.equalsIgnoreCase("yes")) 
                    {
                        System.out.println("Invalid choice. Please enter 'yes' or 'no'.");
                        continue;
                    }
                } catch (Exception e) {
                    System.out.println("Invalid input. Please enter 'yes' or 'no'.");
                    sc.next(); // Clear the invalid input
                    continue;
                }
                try {
                        System.out.println("Enter first number: ");
                        double num1 = sc.nextDouble();
                        System.out.println("Enter second number: ");
                        double num2 = sc.nextDouble();
                        System.out.println("Enter an operator (+, -, *, /): ");
                        char operator = sc.next().charAt(0);
                        double result;
                        switch (operator) 
                        {
                            case '+':
                                result = num1 + num2;
                                System.out.println(num1 + " + " + num2 + " = " + result);
                        
                                break;
                            case '-':
                                result = num1 - num2;
                                System.out.println(num1 + " - " + num2 + " = " + result);
                        
                                break;  
                            case '*':
                                result = num1 * num2;
                                System.out.println(num1 + " * " + num2 + " = " + result);
                        
                                break;
                            case '/':
                                if (num2 != 0) 
                                {
                                    result = num1 / num2;
                                    System.out.println(num1 + " / " + num2 + " = " + result);
                                } 
                                else 
                                {
                                    System.out.println("Error: Division by zero is not allowed.");
                                }
                            
                                break;
                            
                            default:
                                System.out.println("Invalid operator. Please use one of +, -, *, /.");
                                break;
                        }
                    }catch (Exception e) 
                    {
                                System.out.println("Invalid input. Please enter numeric values for numbers and a valid operator.");
                    }
            }
        sc.close();    
    }
    
}
