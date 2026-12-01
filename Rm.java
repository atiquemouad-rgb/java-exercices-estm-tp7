package Tp7V2;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Rm extends CommandeAbstraite {
    public Rm() {
        super("rm", "rm <cible>", "supprime un fichier ou un dossier");
    }

    @Override
    public List<String> execute(String[] args, List<String> entree, Shell shell) throws CommandeException {
        File cible;
        try {
            if (args.length == 0) {
                throw new CommandeException("Cette commande prend un autre argument");
            } else {
                cible = shell.resolve(args[0]);
            }
        } catch (IOException e) {
            throw new CommandeException("Erreur :" + e.getMessage());
        }
        if (cible == null) {
            throw new CommandeException("Acces interdit en de dehors de la racine");
        }
        if (!cible.exists()) {
            throw new CommandeException("Impossible de suprrimer un fichier inexistant");
        }
        // interdit sur le dossier courant ou un de ses parents (la racine en fait partie)
        if (shell.current.toPath().startsWith(cible.toPath())) {
            throw new CommandeException("Impossible de suprrimer le dossier courant ou un de ses parents");
        }

        List<String> sortie = new ArrayList<>();
        String reponse = shell.ask("Supprimer " + shell.display(cible) + " ? (o/n)");
        if (reponse.equalsIgnoreCase("o")) {
            int nombre = supprimer(cible);
            sortie.add(nombre + " élément(s) supprimé(s)");
        } else {
            sortie.add("Suppression annulée");
        }
        return sortie;
    }

    // suppression récursive : on vide d'abord le dossier, puis on supprime le dossier lui-même
    // condition d'arrêt : un fichier ou un dossier vide (rien à parcourir)
    private int supprimer(File f) {
        int nombre = 0;
        if (f.isDirectory()) {
            File[] contenu = f.listFiles();
            if (contenu != null) {
                for (File enfant : contenu) {
                    nombre += supprimer(enfant);
                }
            }
        }
        if (f.delete()) {
            nombre++;
        }
        return nombre;
    }
}
