class GetterSetterMethod{
    private int Password;
    // create methods

    // create setter method
    public void setPassword(int p){
        Password = p;
    }
    // create getter method
    public int getPassword(){
        return Password;
    }

    public static void main(String[] args) { 
        // create object of the class

        GetterSetterMethod g = new GetterSetterMethod();
        g.setPassword(3535);
        System.out.println("Password =" + g.getPassword());

        
    }
}