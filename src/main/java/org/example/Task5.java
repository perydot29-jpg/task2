package org.example;

import java.util.Objects;
import java.util.Scanner;

public class Task5 implements Task{
    static int time;
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        Task5 task5=new Task5();

        while (true){
            System.out.println("Запустить таймер start");
            System.out.println("Oстановить таймер stop");
            if(Objects.equals(scanner.nextLine(), "start")){
                System.out.println("На сколько поставить таймер");
                time=scanner.nextInt();
                task5.start();
                System.out.println("Таймер остановлен");
            } else if (Objects.equals(scanner.nextLine(), "stop")) {
                task5.stop();
                System.out.println("Таймер остановлен");
            }
            else {System.out.println("Неверная команда");}
        }
    }
    @Override
    public void start(){
        while (time!=0){
            System.out.println(time--);
            try{
            Thread.sleep(1000);}
            catch (InterruptedException e){}
        }
    }

    @Override
    public void stop() {
        time=0;
    }
}
