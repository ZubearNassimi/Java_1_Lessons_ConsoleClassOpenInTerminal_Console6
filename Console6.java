package Lessons.ConsoleClassOpenInTerminal.Console6;
import java.io.*;
class Console6
{

    static Console myConsole=System.console();
    public static void main(String[] args)
    {

        if (myConsole == null)
        {
            System.out.println("No console: non-interactive mode!");
            System.exit(0);
        }

        System.out.print("Enter your username: ");
        String username = myConsole.readLine();
        System.out.print("Enter your password: ");
        char[] password = myConsole.readPassword();
        System.out.println(password[0]);		//enter a b c
        System.out.println(password[1]);
        System.out.println(password[2]);
        String passport = myConsole.readLine("Enter your %d (th) passport number: ", 2);
        System.out.println ("Password = " + password); //displays ash number
        System.out.println ("Passport = " + passport);
    }
}