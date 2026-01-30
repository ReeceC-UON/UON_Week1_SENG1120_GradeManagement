import java.util.Scanner;

public class GradeManagement {
    public static void main(String[] args) {
        double minGrade = -1;
        double maxGrade = -1;
        double totalGrade = 0;
        Scanner userInput = new Scanner(System.in);

        try{  
            System.out.println("Enter number of students: ");
            String number = userInput.next();

            if (number.length() == 0){
                System.out.println("No spaces allowed.");
                return;
            }

            boolean validNumber = IsValidNumber(number);

             if(!validNumber){
                System.out.println("Number wasn't correct, ending.");
                return;
            }
            if (Double.parseDouble(number) > 30.0 || Double.parseDouble(number) <= 0.0) {
                System.out.println("Too large (or invalid) number for students.\nPlease enter a number only up to a maximum of 30.");
                return;
            }

            // Truncates any decimals if there
            double[] Students = new double[(int)Double.parseDouble(number)];

            // Grade is entered per student
            for(int i = 0; i < Students.length; i++){
                userInput.nextLine();
                System.out.println("Enter grade for student " + ((int)(i + 1)) + ": ");
                number = userInput.next();

                validNumber = IsValidNumber(number);

                if(!validNumber){
                    System.out.println("Grade wasn't correct, ending.");
                    return;
                }
                if (Double.parseDouble(number) > 100.0 || Double.parseDouble(number) < 0.0) {
                    System.out.println("Too large (or invalid) number for grade numbers.\nPlease enter a number only up to a maximum of 100.");
                    return;
                }
                
                double gradeNumber = Double.parseDouble(number);
                Students[(int)i] = gradeNumber;
                totalGrade += Double.parseDouble(number);

                if (gradeNumber < minGrade || minGrade == -1){
                    minGrade = gradeNumber;
                }
                
                if (gradeNumber > maxGrade || maxGrade == -1){
                    maxGrade = gradeNumber;
                }
            }

            System.out.printf("Minimum grade: %.2f%n Maximum grade: %.2f%n Average grade: %.2f%n Total grades: %.2f%n ", minGrade, maxGrade, (maxGrade / Students.length), totalGrade);
        }
        catch(Exception e){
            throw new ArithmeticException("Error occurred: " + e);
        }
        finally{
            userInput.close();
        }
    }

    // Iterates through input to find non-integer numbers
    public static boolean IsValidNumber(String UserInput){
            int decimalsFound = 0;

            for (int i = 0; i < UserInput.length(); i++){
                for (int l = 0; l <= 9; l++){
                    // If any character that isn't 0-9 OR more than 1 decimal is found in UserInput, end program.

                    if (decimalsFound > 1 || (UserInput.charAt(i) == '.' && i == UserInput.length())){
                        System.out.println("Too many decimal points used.");
                        return false;
                    }

                    if(UserInput.charAt(i) == Integer.toString(l).charAt(0) || UserInput.charAt(i) == '.'){
                        System.out.println("Valid character number is: " + UserInput.charAt(i));

                        if (UserInput.charAt(i) == '.'){
                            decimalsFound++;
                        }
                        break;
                    }
                    else if (l == 9){
                        System.out.println("Invalid character value found, please use whole integers/decimals.");
                        return false;
                    }
                }
            }
        return true;
    }
}