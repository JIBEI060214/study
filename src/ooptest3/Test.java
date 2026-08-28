package ooptest3;
import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Laptop laptop=new Laptop();
        Pad pad=new Pad();
        int choice,choice1,choice2;
        SmartPhone phone=new SmartPhone();
        do {
            System.out.println("===WELCOME TO SMART-DEVICE SHOP===");
            System.out.println("1.添加设备");
            System.out.println("2.展示正在售出的设备");
            System.out.println("3.更改已有的设备");
            System.out.println("4.退出");
            System.out.println("请选择你要做的事情");
            choice= sc.nextInt();
            switch (choice){
                case 1:
                    do {
                        System.out.println("----请输入你要添加的设备类型---");
                        System.out.println("1.手机");
                        System.out.println("2.笔记本电脑");
                        System.out.println("3.平板");
                        System.out.println("4.退出");
                        choice1= sc.nextInt();
                        switch (choice1){
                            case 1:
                                System.out.println("请输入手机的牌子");
                                String name1= sc.next();
                                System.out.println("请输入手机的价格");
                                double payment1= sc.nextDouble();
                                phone.brank=name1;
                                phone.price=payment1;
                                System.out.println("已添加");
                                break;
                            case 2:
                                System.out.println("请输入笔记本电脑的牌子");
                                String name2= sc.next();
                                System.out.println("请输入笔记本电脑的价格");
                                double payment2= sc.nextDouble();
                                laptop.brank=name2;
                                laptop.price=payment2;
                                System.out.println("已添加");
                                break;
                            case 3:
                                System.out.println("请输入平板的牌子");
                                String name3= sc.next();
                                System.out.println("请输入平板的价格");
                                double payment3= sc.nextDouble();
                                pad.brank=name3;
                                pad.price=payment3;
                                System.out.println("已添加");
                                break;
                            case 4:
                                System.out.println("-----退出并选择下一个你要做的事情-----");
                                break;
                        }
                    }while (choice1!=4);
                    break;
                case 2:
                    System.out.println("手机品牌："+phone.brank+"价格："+phone.price);
                    System.out.println("笔记本电脑品牌："+laptop.brank+"价格："+laptop.price);
                    System.out.println("平板品牌："+pad.brank+"价格："+pad.price);
                    System.out.println("价格查询完毕，请选择下一项你要做的");
                    break;
                case 3:
                    do {
                        System.out.println("----请输入你要更改的设备类型---");
                        System.out.println("1.手机");
                        System.out.println("2.笔记本电脑");
                        System.out.println("3.平板");
                        System.out.println("4.退出");
                        choice2= sc.nextInt();
                        switch (choice2){
                            case 1:
                                System.out.println("请输入更改的手机的牌子");
                                String name1= sc.next();
                                System.out.println("请输入更改的手机的价格");
                                double payment1= sc.nextDouble();
                                phone.brank=name1;
                                phone.price=payment1;
                                System.out.println("已更改");
                                break;
                            case 2:
                                System.out.println("请输入更改的笔记本电脑的牌子");
                                String name2= sc.next();
                                System.out.println("请输入更改的笔记本电脑的价格");
                                double payment2= sc.nextDouble();
                                laptop.brank=name2;
                                laptop.price=payment2;
                                System.out.println("已更改");
                                break;
                            case 3:
                                System.out.println("请输入更改的平板的牌子");
                                String name3= sc.next();
                                System.out.println("请输入更改的平板的价格");
                                double payment3= sc.nextDouble();
                                pad.brank=name3;
                                pad.price=payment3;
                                System.out.println("已更改");
                                break;
                            case 4:
                                System.out.println("-----退出-----");
                                break;
                        }
                    }while (choice2!=4);
                    break;
                case 4:
                    System.out.println("=====退出=====");
                    break;
            }
        }while (choice!=4);
    }
}