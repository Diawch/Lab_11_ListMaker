import java.util.Scanner;

public class SafeInput
{
    /**
     * @param pipe a Scanner opened to read from System.in
     * @param prompt prompt for the user
     * @return a String response that is not zero length
     */
    public static String getNonZeroLenString(Scanner pipe, String prompt)
    {
        String retString = "";

        do
        {
            System.out.print("\n" + prompt + ": ");
            retString = pipe.nextLine();

        } while (retString.length() == 0);

        return retString;
    }

    /**
     * Get any integer
     */
    public static int getInt(Scanner pipe, String prompt)
    {
        int retInt = 0;
        String trash = "";
        boolean done = false;

        do
        {
            System.out.print("\n" + prompt + ": ");

            if (pipe.hasNextInt())
            {
                retInt = pipe.nextInt();
                pipe.nextLine(); // newline fix
                done = true;
            }
            else
            {
                trash = pipe.nextLine();
                System.out.println("You must enter a whole number, not: " + trash);
            }

        } while (!done);

        return retInt;
    }
    /**
     * Get any valid double.
     */
    public static double getDouble(Scanner pipe, String prompt)
    {
        double retDouble = 0;
        String trash = "";
        boolean done = false;

        do
        {
            System.out.print("\n" + prompt + ": ");

            if (pipe.hasNextDouble())
            {
                retDouble = pipe.nextDouble();
                pipe.nextLine(); // newline fix
                done = true;
            }
            else
            {
                trash = pipe.nextLine();
                System.out.println("You must enter a valid decimal number, not: " + trash);
            }

        } while (!done);

        return retDouble;
    }
    /**
     * Get any integer within a specified inclusive range
     */
    public static int getRangedInt(Scanner pipe, String prompt, int low, int high)
    {
        int retInt = 0;
        boolean done = false;
        String trash = "";

        do
        {
            System.out.print("\n" + prompt + " [" + low + " - " + high + "]: ");

            if (pipe.hasNextInt())
            {
                retInt = pipe.nextInt();
                pipe.nextLine(); // newline fix

                if (retInt >= low && retInt <= high)
                {
                    done = true;
                }
                else
                {
                    System.out.println("You must enter a value between " + low + " and " + high + ".");
                }
            }
            else
            {
                trash = pipe.nextLine();
                System.out.println("You must enter a whole number, not: " + trash);
            }

        } while (!done);

        return retInt;
    }
    /**
     * Get any double values within a range
     */
    public static double getRangedDouble(Scanner pipe, String prompt, double low, double high)
    {
        double retDouble = 0;
        boolean done = false;
        String trash = "";

        do
        {
            System.out.print("\n" + prompt + " [" + low + " - " + high + "]: ");

            if (pipe.hasNextDouble())
            {
                retDouble = pipe.nextDouble();
                pipe.nextLine();

                if (retDouble >= low && retDouble <= high)
                {
                    done = true;
                }
                else
                {
                    System.out.println("You must enter a value between " + low + " and " + high + ".");
                }
            }
            else
            {
                trash = pipe.nextLine();
                System.out.println("You must enter a valid decimal number, not: " + trash);
            }

        } while (!done);

        return retDouble;
    }
    /**
     * Get a Yes or Non
     */
    public static boolean getYNConfirm(Scanner pipe, String prompt)
    {
        String response = "";
        boolean retBool = false;
        boolean done = false;

        do
        {
            System.out.print("\n" + prompt + " [Y/N]: ");
            response = pipe.nextLine();

            if (response.equalsIgnoreCase("Y"))
            {
                retBool = true;
                done = true;
            }
            else if (response.equalsIgnoreCase("N"))
            {
                retBool = false;
                done = true;
            }
            else
            {
                System.out.println("You must answer Y or N.");
            }

        } while (!done);

        return retBool;
    }
    /**
     * Get a String matching a RegEx pattern.
     */
    public static String getRegExString(Scanner pipe, String prompt, String regEx)
    {
        String response = "";
        boolean done = false;

        do
        {
            System.out.print("\n" + prompt + ": ");
            response = pipe.nextLine();

            if (response.matches(regEx))
            {
                done = true;
            }
            else
            {
                System.out.println("Input does not match the required format.");
            }

        } while (!done);

        return response;
    }
    /**
     * Creating a Message Centered Header
     */
        public static void prettyHeader(String msg)
        {
            // Top line
            for(int i = 0; i < 60; i++)
            {
                System.out.print("*");
            }
            System.out.println();

            // Middle line
            int spaces = 60 - 6 - msg.length(); // 6 stars total (3 on each side)
            int leftSpaces = spaces / 2;
            int rightSpaces = spaces - leftSpaces;

            System.out.print("***");

            for(int i = 0; i < leftSpaces; i++)
            {
                System.out.print(" ");
            }

            System.out.print(msg);

            for(int i = 0; i < rightSpaces; i++)
            {
                System.out.print(" ");
            }

            System.out.println("***");

            // Bottom line
            for(int i = 0; i < 60; i++)
            {
                System.out.print("*");
            }
            System.out.println();
        }


}
