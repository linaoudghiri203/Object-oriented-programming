package Library;


import java.io.*;
public class Serialization {
    // Save media collection to  file
    public static void serializeMediaCollection(Mediaitem mediaCollection, String filename) throws IOException {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(filename))) {
            out.writeObject(mediaCollection); } }
            
    // Load collection from  file
    public static Mediaitem deserializeMediaCollection(String filename) throws IOException, ClassNotFoundException {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(filename))) {
            return (Mediaitem) in.readObject();
        }
    }
}