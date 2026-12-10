import java.util.*;
class controlStatement {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        boolean isSeniorCitizen = false;
        boolean isAnAdult = true;

        // If-else
        int age = 21;
        if(age >= 18) System.out.println("Eligible to Vote");
        else System.out.println("You are Minor");

        System.out.println();

        // Nested if-else
        if(isSeniorCitizen){
            System.out.println("Hello Senior Citizen");
        }
        else{
            if(isAnAdult){
                System.out.println("Hello adult");
            }else{
                System.out.println("Hello Child!");
            }
        }

        System.out.println();

        //if else-if else ladder
        int score = 85;
        if (score >= 90) {
            System.out.println("Grade: A");
        } else if (score >= 75) {
            System.out.println("Grade: B");
        } else if (score >= 60) {
            System.out.println("Grade: C");
        } else {
            System.out.println("Grade: D");
        }

        System.out.println("Enter the  Day in number : ");
        int day = input.nextInt();
        switch(day){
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
                System.out.println("enter proper number");
        }

    }
}
