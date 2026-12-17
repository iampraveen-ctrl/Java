class Config {

    static String name;
    static String version;
    static int sessions;

    static {

        name = "MyApplication";
        version = "1.0";
        sessions = 100;

        System.out.println("Configuration Loaded");
    }

    static void display() {

        System.out.println("Name: " + name);
        System.out.println("Version: " + version);
        System.out.println("Sessions: " + sessions);
    }

    static void checkVersion(String v) {

        if (version.equals(v)) {
            System.out.println("Version Supported");
        } else {
            System.out.println("Version Not Supported");
        }
    }

    public static void main(String[] args) {

        Config.display();

        Config.checkVersion("1.0");
    }
}