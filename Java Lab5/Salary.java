interface Salary
{
    void earnings(double basic);
    void deductions(double basic);
    void bonus(double basic);
}
class ManagerSalary implements Salary
{
    public void earnings(double basic)
    {
        double earn = basic + (0.80 * basic) + (0.15 * basic);
        System.out.println("Earnings - " + earn);
    }
    public void deductions(double basic)
    {
        double ded = 0.12 * basic;
        System.out.println("Deduction - " + ded);
    }
    // bonus() intentionally not implemented
    public void bonus(double basic) { }
}
class Substaff extends ManagerSalary
{
    @Override
    public void bonus(double basic)
    {
        double b = 0.50 * basic;
        System.out.println("Bonus - " + b);
    }
}

public class SalaryDemo
{
    public static void main(String[] args)
    {
        double basic = 50000;

        Substaff s = new Substaff();
        s.earnings(basic);
        s.deductions(basic);
        s.bonus(basic);
    }
}
