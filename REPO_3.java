import java.util.Scanner; // - Need sya ilagay since we are using Scanner class

public class REPO_3 {
    public static void main(String[] args) {
        System.out.println("\n\n***************BASIC INPUT****************\n");

       Scanner input = new Scanner(System.in); /* "input" sys yung object na pwede mong gamitin para basahin 
           yung tine-type ng user sa console. System.in = keyboard input. */
        
        System.out.print("Enter your first name: "); 
          String FirstName = input.nextLine(); /*nextLine() reads a whole LINE of text (kahit may space, buo babasahin,
          ex. "Juan Dela Cruz" — di siya titigil sa unang space) */
        System.out.print("Enter your middle name: ");
          String MiddleName = input.nextLine();
        System.out.print("Enter your last name: ");
          String LastName = input.nextLine();
        System.out.print("Enter your age: ");
          int Age = input.nextInt();  /* nextInt() reads ONLY a number (integer). Kapag string ang binigay 
           ng user dito, magththrow ng error (InputMismatchException).
           ALSO: this does NOT consume the "Enter" key press (yung \n). */
        System.out.print("Enter your grade: "); 
          double Grade = input.nextDouble(); /* Same logic as nextInt() pero for decimal numbers (ex. 90.5) */
        System.out.print("Enter your section: ");
          char section = input.next().charAt(0); /* next() reads one "word" / token lang (hanggang sa unang space).
        charAt(0) gets the FIRST character lang ng string na binalik ni next().
        Kaya kahit mag-type ang user ng "ABC", "A" lang makukuha since index 0 = 'A'. Nag istart lagi magbilang si index from 0*/
        System.out.print("Are you passed?: ");
          boolean passed = input.nextBoolean(); /*Reads either "true" or "false" (as text) at icoconvert as boolean.
        IMPORTANT: kailangan literal na itype ng user yung "true" or "false",
        hindi "yes" or "no",magiging error pag yun nilagay mo. */

            System.out.print("Your name is " + FirstName + " " + MiddleName + " " + LastName + "\n" +
                             "Your age is " + Age + "\n" +
                             "Your grade is " + Grade + "\n" +
                             "Your section is " + section + "\n" +
                             "You passed? " + passed + "\n");

                System.out.println("\n****************printf***************\n");

            /* "format string" — naglalaman ng text + format specifiers (mga placeholder na papalitan ng value)
                arguments — yung mga actual value na ipapalit sa placeholders (in order). Basically para
                syang database
            %s	String (or literally anything — auto-converts to String) - %s → "Juan"
            %d	Integer (int, long) — hindi pwede sa double	- %d → 20
            %f	Floating point (double, float) - %f → 90.500000
            %c	Single character - %c → 'A'
            %b	Boolean - %b → true
            %n	Newline — platform-independent (adjusts sa Windows/Linux/Mac line endings)	
            %%	Literal percent sign	%% → %   
            */

        System.out.printf("Your name is %s %s %s\nYour age is %d\nYour grade is %.2f\nYour section is %c\nYou passed? %b\n", 
                FirstName, MiddleName, LastName, Age, Grade, section, passed + "\n");

                System.out.println("\n***************BASIC CALC INPUT****************\n");

        System.out.print("Enter first number: ");
            double num1 = input.nextDouble();
        System.out.print("Enter second number: ");
            double num2 = input.nextDouble();
        
                System.out.print("SUM: " + (num1 + num2) + "\n" +
                                 "DIFFERENCE: " + (num1 - num2) + "\n" +
                                 "PRODUCT: " + (num1 * num2) + "\n" +
                                 "QUOTIENT: " + (num1 / num2) + "\n" +
                                 "REMAINDER: " + (num1 % num2) + "\n");
           
        
    }
}