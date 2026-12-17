class User {

    String name;
    int attempts = 0;
    boolean locked = false;

    static int limit;

    static {

        limit = 3;
        System.out.println("Security Policy Loaded");
    }

    User(String name) {
        this.name = name;
    }

    void wrongPassword() {

        if (checkLogin(this)) {

            attempts++;

            System.out.println(name + " Wrong Password");

            if (attempts == limit) {

                locked = true;
                System.out.println(name + " Account Locked");
            }
        }
    }

    static boolean checkLogin(User u) {

        return !u.locked;
    }

    void correctPassword() {

        if (checkLogin(this)) {

            System.out.println(name + " Login Successful");
        } else {

            System.out.println(name + " Account Locked");
        }
    }

    public static void main(String[] args) {

        User u1 = new User("Praveen");
        User u2 = new User("Arun");
        User u3 = new User("Kumar");

        u1.correctPassword();

        u2.wrongPassword();
        u2.wrongPassword();
        u2.wrongPassword();
        u2.correctPassword();

        u3.wrongPassword();
        u3.correctPassword();
    }
}