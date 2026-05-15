public class Main {
    public static void main(String[] args) {


        //noral calculator 
        VeryAdvancedCalc  cal = new VeryAdvancedCalc();
        int r1=cal.add(13,12);
        int r2=cal.sub(13,12);
        int r3=cal.multi(13,12);
        int r4=cal.division(13, 12);
        double r5= cal.power(13, 12);



        System.out.println("r1 = " + r1 + " r2= " + r2 + " r3 = " + r3 + " r4= " + r4 + " r5= " + r5); 
    }
    
}
