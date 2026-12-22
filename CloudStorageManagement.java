
class CloudFile {
    double storageSize;
    final double MAX_FILE_SIZE = 1000;

    CloudFile(double storageSize) {
        this.storageSize = storageSize;
    }

    void validateFile() {
        if (storageSize > 0 && storageSize <= MAX_FILE_SIZE) {
            System.out.println("File validation successful");
        } else {
            System.out.println("Invalid file size");
        }
    }

    double calculateStorageCost() {
        return 0;
    }

    void displayDetails() {
        System.out.println("Storage Size: " + storageSize + " MB");
        System.out.println("Storage Cost: Rs. " + calculateStorageCost());
    }
}

class ImageFile extends CloudFile {

    ImageFile(double storageSize) {
        super(storageSize);
    }

    @Override
    double calculateStorageCost() {
        return storageSize * 0.50;
    }
}

class VideoFile extends CloudFile {

    VideoFile(double storageSize) {
        super(storageSize);
    }

    @Override
    double calculateStorageCost() {
        return storageSize * 1.50;
    }
}

class DocumentFile extends CloudFile {

    DocumentFile(double storageSize) {
        super(storageSize);
    }

    @Override
    double calculateStorageCost() {
        return storageSize * 0.25;
    }
}

public class CloudStorageManagement {
    public static void main(String[] args) {

        ImageFile image = new ImageFile(100);
        VideoFile video = new VideoFile(500);
        DocumentFile document = new DocumentFile(200);

        System.out.println("IMAGE FILE");
        image.validateFile();
        image.displayDetails();

        System.out.println();

        System.out.println("VIDEO FILE");
        video.validateFile();
        video.displayDetails();

        System.out.println();

        System.out.println("DOCUMENT FILE");
        document.validateFile();
        document.displayDetails();
    }
}
