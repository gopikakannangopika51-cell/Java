import java.io.FileNotFoundException;

public class ExceptionEx2 {
    public static void main(String[] args) throws FileNotFoundException{
        FileReder f=new FileReder(fileName:"Test.txt");

        int mark=30;
        if(mark<40){
            throw new ArithmeticException("mark are lesser fail")
        }

    }
}
