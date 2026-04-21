package shinde;

public class demo {
	
static java getjava()
{
 java r= new java();
 r.total=23;
 r.pass=true;
 return r;
 
}
public static void main(String args[])
{
	java a =getjava();
	System.out.println(a.pass);
	System.out.println(a.total);
}
}