package firsttest;



class Test
{
	public static void main(String args[])
	{
	  int n = 10; // how many numbers to print

    int a = 0, b = 1;

    System.out.print(a + " " + b + " ");

    for (int i = 2; i < n; i++) {

        int c = a + b;   // next number

        System.out.print(c + " ");

        a = b;   // move forward
        b = c;
	}
	}}