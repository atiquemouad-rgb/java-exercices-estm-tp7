package Tp7V2;

import java.io.File;
import java.io.IOException;

public class Main {
    public static void main(String[] args) throws CommandeException {
        try {
            File root = new File("src/Tp7V2/wokspace");
            Shell sh1 = new Shell(root);
            sh1.start();
        } catch (IOException e) {
            throw new CommandeException("erreur dans le shell");
        }
    }
}
