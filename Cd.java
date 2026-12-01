package Tp7V2;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Cd extends CommandeAbstraite {
    public Cd() {
        super("cd", "cd [chemin]", "change le dossier courant");
    }

    @Override
    public List<String> execute(String[] args, List<String> entree, Shell shell) throws CommandeException {
        File cible;
        try {
            if (args.length == 0) {
                cible = shell.root;
            } else {
                cible = shell.resolve(args[0]);
            }
        } catch (IOException e) {
            throw new CommandeException("Erreur lors d la realisation de chemin");
        }
        if (cible == null) {
            throw new CommandeException("Acces interdit en de dehors de la racine");
        }
        if (!cible.exists()) {
            throw new CommandeException("Ce fichier n'existe pas");
        }
        if (cible.isFile()) {
            throw new CommandeException("N'est pas un fichier");
        }
        shell.setCurrent(cible);
        return new ArrayList<>();
    }
}
