//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        pilhaD p = new pilhaD();

        p.push(12);
        p.push(1);
        p.push(23);
        p.push(34);

        p.colsult();

        p.pop();

        p.colsult();


    }
}