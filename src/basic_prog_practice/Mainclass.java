package basic_prog_practice;

abstract class Product
{
    public int product(int x, int y) { return x * y; }
}
class Multiplication extends Product
{
}
class MainClass2 extends Product 
{
    public static void main(String args[])
    {
        Multiplication ob = new Multiplication ();
        int p = ob.product(20, 10);
        System.out.println("Product: " + p);
    }

}


