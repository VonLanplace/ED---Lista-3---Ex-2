package controller;

public class Scare{
  public static int count(int number, int digit){
    if (number <= 0) return 0;
    int rem = number % 10;
    number /= 10;
    if (rem == digit) return 1 + count(number,digit);
    return count(number,digit);
  }
}
