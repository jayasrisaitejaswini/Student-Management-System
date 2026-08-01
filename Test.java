class Test {

    static void static1() {
        System.out.println("static1");
    }

    static void static2() {
        System.out.println("static2");
    }

    static void static3() {
        System.out.println("static3");
    }

    static void static4() {
        System.out.println("static4");
}
static void static5() {
        System.out.println("static5");
    }

   

    void nonstatic1() {
        System.out.println("nonstatic1");
    }
  void nonstatic2() {
        System.out.println("nonstatic2");
    }
  void nonstatic3() {
        System.out.println("nonstatic3");
    }
  void nonstatic4() {
        System.out.println("nonstatic4");
    }
  void nonstatic5() {
        System.out.println("nonstatic5");
    }

  

    public static void main(String[] args) {

    
      Test obj1 = new Test();
Test obj2 = new Test();

Test.static1();
Test.static2();
Test.static3();
Test.static4();
Test.static5();

System.out.println();

obj1.nonstatic1();

obj1.nonstatic2();

obj1.nonstatic3();

obj1.nonstatic4();

obj1.nonstatic5();

System.out.println();

obj2.nonstatic1();

obj2.nonstatic2();

obj2.nonstatic3();

obj2.nonstatic4();

obj2.nonstatic5();

       
       
    }
}

    

