package Tp7V2;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Mkdir extends CommandeAbstraite {
    public Mkdir() {
        super("mkdir", "mkdir <chemin>", "crée un dossier");
    }

    @Override
    public List<String> execute(String[] args, List<String> entree, Shell shell) throws CommandeException {
        File cible;
        try {
            if (args.length >= 1) {
                cible = shell.resolve(args[0]);
            } else {
                throw new CommandeException("aucun file n'est specifier");
            }
        } catch (IOException e) {
            throw new CommandeException("Erreur lors d la realisation de chemin");
        }
        if (cible == null) {
            throw new CommandeException("Acces interdit en de dehors de la racine");
        }

        if (!cible.exists()) {
            cible.mkdir();
        } else {
            throw new CommandeException("Creation ehouer");
        }
        return new ArrayList<>();
    }
}
