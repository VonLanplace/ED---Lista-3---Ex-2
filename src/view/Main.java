package view;

import controller.Scare;
import java.util.Scanner;

public class Main{
  public static int input(String text, int min, int max){
    Scanner in = new Scanner(System.in);
    while(true){
      System.out.println(text);
      int input = in.nextInt();
      if(input < max || input > min) return input;
      System.out.println("Valor inválido | " +min +" < N < " +max +"!");
    }
  }
  public static void main(String args[]){
    Scare sc = new Scare();

    int number = input("Insira um número.",10,999999);
    int digit = input("Insira um número.",0,9);

    System.out.println("O digito " +digit +" aparece " +sc.count(number,digit) +" vezes");
  }
}
