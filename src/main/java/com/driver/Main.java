package com.driver;

public class Main {
  public static void main(String args[]){
    RWOnly object = new RWOnly();
    //object.name = "Editing name";  -> error : name has a private acces;
    System.out.println(object.getName());
    object.setName("Gunjari Anoogna");
    System.out.println(object.getName());
  }
}
