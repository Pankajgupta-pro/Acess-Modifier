
class Pin{
    private int pin =2323;
    private void showPin(){
        System.out.println("pin is :" + pin);
    }
    void verify(){
        showPin();
    }

}
class Private_Acess_Modifier{
    public static void main(String[]args){
        Pin a = new Pin();
        a.verify();

    }
}