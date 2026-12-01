package Tp7V2;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Touch extends CommandeAbstraite {
    public Touch() {
        super("touch", "touch <fichier>", "crée un fichier vide");
    }

    @Override
    public List<String> execute(String[] args, List<String> entree, Shell shell) throws CommandeException {
        File cible;
        try {
            if (args.length == 0) {
                throw new CommandeException("touch doit porte un autre argument");
            } else {
                cible = shell.resolve(args[0]);
            }
        } catch (IOException e) {
            throw new CommandeException("Erreur :" + e.getMessage());
        }

        if (cible == null) {
            throw new CommandeException("Accès interdit en dehors de la racine");
        }
        if (!cible.getParentFile().exists()) {
            throw new CommandeException("Dossier n'existe pas");
        }
        if (!cible.exists()) {
            try {
                cible.createNewFile();
            } catch (IOException e) {
                throw new CommandeException("Erreur dans la creation de fichier");
            }
        } else {
            throw new CommandeException("Ce fichier deja existe");
        }
        return new ArrayList<>();
    }
}
