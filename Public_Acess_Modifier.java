class Info{
    String name;
    double mobile_number;
    public void showDetail(){
        System.out.println("Name:" + name +     "\n Mobile no.:" + mobile_number);

    }
}
class Public_Acess_Modifier{
    public static void main(String[]args){
        Info i = new Info();
        i.name ="Pankaj";
        i.mobile_number = 1234567890;
        i.showDetail();

    }
}