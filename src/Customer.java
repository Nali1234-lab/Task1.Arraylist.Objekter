public class Customer {
    // 1.a
    private String firstName; //1.d private attributter
    private String lastName;
    private String userName;
    private int id;
    static int counter;
    public Customer(String firstName,String lastName, String userName){
        //1.b
        this.firstName= firstName;
        this.lastName=lastName;
        this.userName= userName;
        counter++; // 1.c
        this.id=counter;

    }
    public void setfirstName(String firstName){
        this.firstName=firstName;
    }
    public void setlastName(String lastName) {
        this.lastName = lastName;
    }
    public void setuserName(String userName) {
        this.userName = userName;
    }
    public void setid(int id){
        this.id=id;
    }
    public String getfirstName(){
        return firstName;
    }
    public String getlastName(){
        return lastName;

    }
    public String getuserName(){
        return userName;

    }
    public int getid(){
        return id;
    }
    public String toString(){
        return "firstName: "+ firstName+ ", lastName: "+ lastName+ ", userName: "+ userName +", id: " +id;
    }


}
