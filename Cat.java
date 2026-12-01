package Tp7V2;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

public class Cat extends CommandeAbstraite {
    public Cat() {
        super("cat", "cat <fichier>", "affiche le contenu d'un fichier");
    }

    @Override
    public List<String> execute(String[] args, List<String> entree, Shell shell) throws CommandeException {
        File scan;
        try {
            if (args.length == 0) {
                throw new CommandeException("Cette commande doit prendre un deuxieme argument");
            } else {
                scan = shell.resolve(args[0]);
            }
        } catch (IOException e) {
            throw new CommandeException("Erreur dans la creation");
        }

        if (scan == null) {
            throw new CommandeException("ce fichier est en dehors dans notre racine");
        }
        if (!scan.exists()) {
            throw new CommandeException("ce fichier ne existe pas");
        }
        if (!scan.isFile()) {
            throw new CommandeException("ce n'est pas un fichier");
        }

        try {
            return new ArrayList<>(Files.readAllLines(scan.toPath()));
        } catch (IOException e) {
            throw new CommandeException("Erreur dans la lecture");
        }
    }
}
