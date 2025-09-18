package org.example;

public class App {
    public static void main(String[] args) {
      Shuffler shuffler = new Shuffler();
      Integer[] cards = shuffler.set_up_cards(52);
      for (Integer card : cards) {
          System.out.println(card);
      }
    }
}
