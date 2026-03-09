public class calc {
    private int number1;
    private int number2;

    public calc(){
        this(0,0);
    }

    public calc(int a, int b){
        number1 = a;
        number2 = b;
    }
    public int penjumlahan(){
        return number1 + number2;
    }

    public int tambah() {
        return penjumlahan();
    }

    public int getNumber1() {
        return number1;
    }

    public int getNumber2() {
        return number2;
    }

    public void setNumber1(int number1) {
        this.number1 = number1;
    }

    public void setNumber2(int number2) {
        this.number2 = number2;
    }
    public boolean cekEven (int number){return number%2==0; }
}
