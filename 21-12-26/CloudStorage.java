abstract class File {

    double size;
    static final double MAX_SIZE = 100;

    File(double size) {
        this.size = size;
    }

    void validate() {
        if (size <= MAX_SIZE) {
            System.out.println("File Valid");
        } else {
            System.out.println("File Too Large");
        }
    }

    abstract void calculateCost();
}

class ImageFile extends File {

    ImageFile(double size) {
        super(size);
    }

    void calculateCost() {
        System.out.println("Image Cost: " + (size * 2));
    }
}

class VideoFile extends File {

    VideoFile(double size) {
        super(size);
    }

    void calculateCost() {
        System.out.println("Video Cost: " + (size * 5));
    }
}

class DocumentFile extends File {

    DocumentFile(double size) {
        super(size);
    }

    void calculateCost() {
        System.out.println("Document Cost: " + (size * 1));
    }
}

public class CloudStorage{

    public static void main(String[] args) {

        File f;

        f = new ImageFile(10);
        f.validate();
        f.calculateCost();

        System.out.println();

        f = new VideoFile(20);
        f.validate();
        f.calculateCost();

        System.out.println();

        f = new DocumentFile(5);
        f.validate();
        f.calculateCost();
    }
}