//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int n1=0,n2=1,n3,count=10;
        System.out.println(n1+""+n2);
        for(int i=2;i<=count;i++){
        n3=n1+n2;
        System.out.println(""+n3);
        n1=n2;
        n2=n3;

                    }
    }
}