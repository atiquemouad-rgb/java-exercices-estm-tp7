package Tp7V2;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Ls extends CommandeAbstraite {
    public Ls() {
        super("ls", "ls [chemin]", "liste le contenu d'un dossier");
    }

    @Override
    public List<String> execute(String[] args, List<String> entree, Shell shell) throws CommandeException {
        File cherche;
        try {
            if (args.length == 0) {
                cherche = shell.current;
            } else {
                cherche = shell.resolve(args[0]);
            }
        } catch (IOException e) {
            throw new CommandeException("Erreur lors d la realisation de chemin");
        }

        if (cherche == null) {
            throw new CommandeException("Acces interdit en de dehors de la racine");
        }
        if (!cherche.exists()) {
            throw new CommandeException("n'existe pas");
        }
        List<String> sortie = new ArrayList<>();
        if (cherche.isFile()) {
            sortie.add(cherche.getName() + " [File]");
        }

        if (cherche.isDirectory() && cherche.listFiles() != null) {
            File[] liste = cherche.listFiles();
            Arrays.sort(liste);
            for (File i : liste) {
                if (i.isFile()) {
                    sortie.add(i.getName() + " [File]");
                } else {
                    sortie.add(i.getName() + " [Dir]");
                }
            }
        }
        return sortie;
    }
}
