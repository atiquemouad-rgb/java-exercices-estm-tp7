package Tp7V2;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Find extends CommandeAbstraite {
    public Find() {
        super("find", "find <motif> [chemin]", "cherche les fichiers et dossiers dont le nom contient le motif");
    }

    @Override
    public List<String> execute(String[] args, List<String> entree, Shell shell) throws CommandeException {
        if (args.length < 1 || args.length > 2) {
            throw new CommandeException("usage : " + getUsage());
        }
        String motif = args[0];
        File depart;
        try {
            if (args.length == 2) {
                depart = shell.resolve(args[1]);
            } else {
                depart = shell.current;
            }
        } catch (IOException e) {
            throw new CommandeException("Erreur lors d la realisation de chemin");
        }
        if (depart == null) {
            throw new CommandeException("Acces interdit en de dehors de la racine");
        }
        if (!depart.exists()) {
            throw new CommandeException("dossier introuvable : " + args[1]);
        }
        if (!depart.isDirectory()) {
            throw new CommandeException("pas un dossier : " + args[1]);
        }

        List<String> sortie = new ArrayList<>();
        chercher(depart, motif, shell, sortie);
        sortie.add(sortie.size() + " résultat(s)");
        return sortie;
    }

    // parcours récursif de toute l'arborescence
    // condition d'arrêt : un fichier, ou un dossier sans contenu
    private void chercher(File dossier, String motif, Shell shell, List<String> sortie) {
        File[] contenu = dossier.listFiles();
        if (contenu == null) {
            return;
        }
        Arrays.sort(contenu);
        for (File f : contenu) {
            if (f.getName().contains(motif)) {
                sortie.add(shell.display(f));
            }
            if (f.isDirectory()) {
                chercher(f, motif, shell, sortie);
            }
        }
    }
}
