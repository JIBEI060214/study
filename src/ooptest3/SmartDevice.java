package ooptest3;

public class SmartDevice {
    String brank;
    double price;
    public double payment(){
        if(price<=00&price>0){
            return price*1.0;
        }
        else if(price>1000&&price<=5000){
            return price*0.9;
        } else if (price>5000&&price<=10000) {
            return price*0.8;
        }
        else if(price>10000){
            return price*0.7;
        }
        else {
            return price= 0;
        }
    }
}
