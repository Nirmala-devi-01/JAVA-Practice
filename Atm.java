import java.util.Scanner;
public class Atm{
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
int acno=123456;
int pin=4036;
int balance=100000;
System.out.println("Enter valid Account number:");
int accno=sc.nextInt();
if(accno==acno){
System.out.println("Enter pin:");
int pinno=sc.nextInt();
if(pinno==pin){
System.out.println("Successfully login to your account");
System.out.println("*** ATM Menu ***");
System.out.println("1.Check Balance");
System.out.println("2.Deposit ");
System.out.println("3.Withdrawal");
System.out.println("4.Done ");
System.out.println("Enter your choice:");
int choice =sc.nextInt();
int amount;
switch(choice){
case 1:
System.out.println("Your Bank Balance is:Rs"+balance);
break;
case 2:
System.out.println("Enter deposited money:");
amount=sc.nextInt();
balance=amount +balance;
System.out.println(" Amount Deposited successfully");
System.out.println("After deposited balance:"+balance);
break;
case 3:
System.out.println("Enter withdrawal amount:");
amount =sc.nextInt();
if(amount<=balance){
System.out.println("Amount Withdraw successfully");
balance =balance-amount;
System.out.println("Remaining balance"+balance);
}
else{
System.out.println("Sorry Insufficient amount");
}
break;
case 4:
System.out.println("Thank you");
break;
default:
System.out.println("Invalid choice");
}
}
else{
System.out.println("Wrong pin ");
System.out.println("Please enter correct pin");
}
}else{
System.out.println("Invalid account number");
System.out.println("Please  Enter correct Account number ");
}
}
}

