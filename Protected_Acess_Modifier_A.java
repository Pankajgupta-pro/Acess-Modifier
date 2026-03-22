
class Father{
    protected void showAtmPin(){
        int atmPin = 2323;
        System.out.println("Atm pin :" + atmPin);
    }

}
class Child extends Father{
    void showChild(){
        System.out.println("this is child class");
    }
    
}

class Protected_Acess_Modifier_A{
    public static void main(String[]args){
        Child c = new Child();
        c.showAtmPin();


    }
}