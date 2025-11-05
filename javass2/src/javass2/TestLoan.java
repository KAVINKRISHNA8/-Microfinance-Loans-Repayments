package javass2;


import java.util.*;
public class TestLoan {
public static void main(String[] args) { Scanner sc = new Scanner(System.in);
List<Customer> customers = new ArrayList<Customer>();
List<LoanProduct> products = new ArrayList<LoanProduct>(); List<Loan> loans = new ArrayList<Loan>();

int ch;

Customer c1 = new Customer("acc1", "Karthikeyan", "Coimbatore", "7806821770"); customers.add(c1);

LoanProduct lp1 = new LoanProduct("LP771", "Home Loan", 12.0, 24);
products.add(lp1);


Loan l1 = new Loan("L001", c1, lp1, 500000); loans.add(l1);

c1.addLoan(l1);



while(true)
{
System.out.println("1.Add customer 2.Add product 3.Approve loan 4.Disburse 5.Schedule 6.Repay 7.View 8.Add penalty 9.Exit");

System.out.print("Enter choice:"); ch = sc.nextInt();



switch (ch) { case 1:
{
String cusid = "CNRB78" + (customers.size() + 1); sc.nextLine();
System.out.print("name: "); String name = sc.nextLine(); System.out.print("address: "); String address = sc.nextLine(); System.out.print("phone: "); String phone = sc.nextLine();

customers.add(new Customer(cusid, name, address, phone)); System.out.println("customer added");
break;
}

case 2:
{
System.out.print("product id:"); sc.nextLine();
String proid = sc.nextLine(); System.out.print("name: "); String proname = sc.nextLine(); System.out.print("interest: "); double rate = sc.nextDouble(); System.out.print("tenure: ");
int tenure = sc.nextInt();
products.add(new LoanProduct(proid, proname, rate, tenure)); System.out.println("Product added");
break;
}
case 3:
{
if (customers.isEmpty() || products.isEmpty()) { System.out.println("there is no customer"); break;
}
for (int i = 0; i < customers.size(); i++) System.out.println((i+1) +":"+ customers.get(i).getName());
System.out.print("Select customer:"); int cusno = sc.nextInt();

for (int i = 0; i < products.size(); i++)
System.out.println((i+1) + ":" + products.get(i).getProductName()); System.out.print("Select product:");
int prono = sc.nextInt();

System.out.print("amount:"); double money = sc.nextDouble();

Loan loan = new Loan("CNRBL" + (loans.size() + 1), customers.get(cusno - 1), products.get(prono - 1), money);
if (loan.approveLoan())
{
loans.add(loan);
customers.get(cusno - 1).addLoan(loan);
}
break;}

case 4:
{
for (Loan l : loans)
if (l.getStatus().equals("Approved"))
{
l.disburseLoan();
}
break;
}

case 5:
{
for (int i = 0; i < loans.size(); i++)
System.out.println((i+1) + ":" + loans.get(i).getLoanId()); System.out.print("Select:");
int sno = sc.nextInt();
loans.get(sno-1).generateSchedule(); break;
}
case 6:
{
for (int i = 0; i < loans.size(); i++)
{
if (loans.get(i).getStatus().equals("Active")) System.out.println((i+1) + ". " + loans.get(i).getLoanId());}
System.out.print("select:");
int lno = sc.nextInt(); System.out.print("amount: "); double pay = sc.nextDouble();
loans.get(lno - 1).recordRepayment(pay); break;
}
case 7:
{
if (customers.isEmpty()) { System.out.println("no customers");}

System.out.println("Customers:");
for (int i = 0; i < customers.size(); i++)
{
System.out.println((i + 1) + ". " + customers.get(i).getName());}

System.out.print("Selectcustomer: "); int csel = sc.nextInt();

Customer cust = customers.get(csel-1); if (cust.getLoans().isEmpty()) {
System.out.println("No loans for" + cust.getName()); break;
}


System.out.println("Loans:");

for (int i = 0; i < cust.getLoans().size(); i++) System.out.println((i + 1) + ". " + cust.getLoans().get(i).getLoanId());

System.out.print("Select loan:"); int lsel = sc.nextInt();

Loan ln = cust.getLoans().get(lsel - 1); if (ln.getSchedule() != null)
System.out.println("Remaining: Rs." + ln.getSchedule().getRemainingBalance()); else
System.out.println("No schedule generated yet!");


break;
}

case 8:
{
if (loans.isEmpty()) { System.out.println("No loans available!"); break;
}
System.out.println("Loans:");
for (int i = 0; i < loans.size(); i++) { Loan l = loans.get(i);
System.out.println((i + 1) + ":" + l.getLoanId() + "  " + l.getCustomer().getName());
}

System.out.print("Select loan to apply penalty: "); int lsel = sc.nextInt();


Loan loan = loans.get(lsel - 1);

System.out.println("1.Late payment 2.Partial payment"); System.out.print("Choose type:");
int type = sc.nextInt();


System.out.print("Enter penalty amount: "); double amount = sc.nextDouble();


System.out.print("Enter reason:"); String reason = sc.nextLine();

Penalty p;
if (type == 1)
p = new LatePaymentPenalty(amount, reason); 
else
p = new PartialPaymentPenalty(amount, reason); 
p.applyPenalty();

if (loan.getSchedule() != null) loan.getSchedule().updatebalance(amount);
System.out.println("Penalty added to loan" + loan.getLoanId()); break;
}



case 9:
System.out.println("Exit"); return;

default:
System.out.println("Invalid!");
}
}
}
}