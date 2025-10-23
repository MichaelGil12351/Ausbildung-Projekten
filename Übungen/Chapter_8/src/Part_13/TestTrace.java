
package Part_13;


class CallEg
{

  public void methodA() throws ArithmeticException
  {
    methodB();
             
  }

  public void methodB() throws ArithmeticException
  {
      methodC();
  }

  public void methodC() throws ArithmeticException
  {
       try{
           int num1 = 12;
           int num2 = 0;
           int res = num1/num2;
       }
     catch(ArithmeticException ex){
         System.out.println("hmm");
     }
  }

}

public class TestTrace
{

  public static void main ( String[] args )
  {
    CallEg eg = new CallEg();   // use default constructor
    try
    {
      eg.methodA();
    }
    catch ( ArithmeticException oops )
    {
       oops.printStackTrace();
    }

  }

}