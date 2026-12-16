class Institution {

    Institution() {
        System.out.println("Institution created");
    }

    void close() {
        System.out.println("Institution cleaned");
    }
}

class College extends Institution {

    College() {
        System.out.println("College created");
    }

    void close() {
        System.out.println("College cleaned");
        super.close();
    }
}

class Department extends College {

    Department() {
        System.out.println("Department created");
    }

    void close() {
        System.out.println("Department cleaned");
        super.close();
    }

    public static void main(String[] args) {

        Department d = new Department();

        d.close();
    }
}