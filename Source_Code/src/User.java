public abstract class User {

    private String userName;

    public User(String userName) {
        this.userName = userName;
    }

    // Setter methods.

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUserName() {
        return userName;
    }

    // Requires both Customer and Staff provide their own implementations.
    // Additionally, abstract method is used to make sure that the concrete class
    // implements it. For example, the Customer and Employee has different version
    // of the method.
    public abstract void displayMenu();

}
