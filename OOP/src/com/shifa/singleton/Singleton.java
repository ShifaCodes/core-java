package com.shifa.singleton;

import com.shifa.access.A;

public class Singleton {
  private Singleton () {

    }
    private static Singleton instance;

  public static Singleton getInstance() {
      //check wheter the obj is created or not
      if (instance == null) {
          instance = new Singleton();

      } return instance;

  }
}
