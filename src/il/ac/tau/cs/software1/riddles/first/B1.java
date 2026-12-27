package il.ac.tau.cs.software1.riddles.first;

public class B1 extends A1 {
	@Override
    public String foo(){
        C1 cNew = new C1();
        String newFoo = cNew.foo();
        int length = newFoo.length();
        String string = newFoo.substring(0,length-1);
        return string;
    }
}
