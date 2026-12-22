import java.util.Scanner;
public class Condition_statment {
    public static void main (String [] args){
    Scanner sc= new Scanner(System.in);
    System.out.println("Enter age to chech eligibility");
    int age = sc.nextInt();

    if (age >=18){
        System.out.println("you are eligible");
    }
    else {
        System.out.println("you are not eligible");
    }


//--------------------------------------------------------------------------------------------
        System.out.println("----------------------------mark checking-----------------------------------");
//--------------------------------------------------------------------------------------------

        System.out.println("Enter mark");
        int mark = sc.nextInt();

        if (mark >=35){
            System.out.println("you are PASS");
        }
        else {
            System.out.println("you are FAILD");
        }
//-------------------------------------------------------------------------------------------
        System.out.println("--------------------------grattr Number-------------------------------------");
//-------------------------------------------------------------------------------------------

        int a =29;
        int b = 90;
        if(a<b){
            System.out.println("b is gratte than a");
        }

//-------------------------------------------------------------------------------------------
        System.out.println("--------------------------grattr Number-------------------------------------");
//-------------------------------------------------------------------------------------------

        System.out.println("Enter mark ");
        int grad = sc.nextInt();

        if (grad <=0 && grad >=100)
        {
            if (grad  >=85 && grad <=100){
                System.out.println("you are A grad ");
            }
            else if (grad >=65 && grad <=85){
                System.out.println("you are B grad");
            }
            else if (grad >=40 && grad <=64){
                System.out.println("you are c grad");
            }
            else {
                System.out.println("fail");
            }
        }
        else {
            System.out.println("number is invilad");
        }
//-------------------------------------------------------------------------------------------
        System.out.println("--------------------------grattr Number-------------------------------------");
//-------------------------------------------------------------------------------------------

        System.out.println("Enter mark ");
        int Consumption = sc.nextInt();

            if (Consumption >=0 && Consumption <=100){
                System.out.println("you are A grad ");
            }
            else if (Consumption>=101 && Consumption <=300){
                System.out.println("Low Consumption");
            }
            else if (Consumption >=301 && Consumption <=500){
                System.out.println("medium Consumption");
            }
            else if ( Consumption >500)  {
                System.out.println("high Consumption");
            }
            else {
                System.out.println("inviled ");
            }
//-------------------------------------------------------------------------------------------
        System.out.println("--------------------------Lon eligibility-------------------------------------");
//-------------------------------------------------------------------------------------------

        int Age = 25;
        double salary = 35000;

        if (Age >= 21)
        {
            if (salary >= 25000)
            {
                System.out.println("Loan Eligible");
            }
            else
            {
                System.out.println("Salary is insufficient");
            }
        }
        else
        {
            System.out.println("Age criteria not satisfied");
        }
//-------------------------------------------------------------------------------------------
        System.out.println("--------------------------dayfinder-------------------------------------");
//-------------------------------------------------------------------------------------------


        System.out.print("Enter day number (1-7): ");
        int day = sc.nextInt();

                switch (day) {

                    case 1:
                        System.out.println("Monday");
                        break;

                    case 2:
                        System.out.println("Tuesday");
                        break;

                    case 3:
                        System.out.println("Wednesday");
                        break;

                    case 4:
                        System.out.println("Thursday");
                        break;

                    case 5:
                        System.out.println("Friday");
                        break;

                    case 6:
                        System.out.println("Saturday");
                        break;

                    case 7:
                        System.out.println("Sunday");
                        break;

                    default:
                        System.out.println("Invalid Day");

                }


//-------------------------------------------------------------------------------------------
        System.out.println("--------------------------use operatot with switch-------------------------------------");
//-------------------------------------------------------------------------------------------


                System.out.print("Enter first number: ");
                double x = sc.nextDouble();

                System.out.print("Enter second number: ");
                double y = sc.nextDouble();

                System.out.println("1. Addition");
                System.out.println("2. Subtraction");
                System.out.println("3. Multiplication");
                System.out.println("4. Division");

                System.out.print("Choose operation: ");

                int choice = sc.nextInt();

                switch (choice)
                {

                    case 1:
                        System.out.println("Result: " + (a + b));
                        break;

                    case 2:
                        System.out.println("Result: " + (a - b));
                        break;

                    case 3:
                        System.out.println("Result: " + (a * b));
                        break;

                    case 4:

                        if (b != 0) {

                            System.out.println("Result: " + (a / b));

                        } else {

                            System.out.println("Cannot divide by zero");

                        }

                        break;

                    default:
                        System.out.println("Invalid Choice");

                }
                 sc.close();
//-------------------------------------------------------------------------------------------
        System.out.println("--------------------------Tarnary operator-------------------------------------");
//-------------------------------------------------------------------------------------------

        int number = 10;

        String result = (number % 2 == 0) ? "Even" : "Odd";
//        condition ? expression1 : expression2;

        System.out.println(result);


    }
}
