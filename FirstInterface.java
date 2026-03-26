interface FirstInterface{
    public void myMethod();
}
interface SecondInterface{
    public void myMethod();
}
class Democlass implements FirstInterface, SecondInterface{
    public void myMethod(){
        System.out.println("my 1 method");
    }
    public void myOtherMethod(){
        System.out.println("MY other method");
    }
}
class Main{
    public static void main(string[]args){
        Democlass myObj = new Democlass();
        myObj.myMethod();
        myObj.myOtherMethod();
    }
}
