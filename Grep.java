package Tp7V2;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

public class Grep extends CommandeAbstraite {
    public Grep() {
        super("grep", "grep [-i] <mot> <fichier>", "affiche les lignes qui contiennent le mot");
    }

    private boolean contient(String ligne, String mot, boolean ignorer) {
        if (ignorer) {
            return ligne.toLowerCase().contains(mot.toLowerCase());
        }
        return ligne.contains(mot);
    }

    @Override
    public List<String> execute(String[] args, List<String> entree, Shell shell) throws CommandeException {
        boolean ignorer = false;
        int debut = 0;
        if (args.length > 0 && args[0].equals("-i")) {
            ignorer = true;
            debut = 1;
        }
        int reste = args.length - debut;
        List<String> sortie = new ArrayList<>();

        // cas du pipe : le mot seul, on filtre les lignes reçues
        if (entree != null) {
            if (reste != 1) {
                throw new CommandeException("usage : grep [-i] <mot>  (dans un pipe)");
            }
            String mot = args[debut];
            for (String ligne : entree) {
                if (contient(ligne, mot, ignorer)) {
                    sortie.add(ligne);
                }
            }
            return sortie;
        }

        // cas normal : le mot et le fichier
        if (reste != 2) {
            throw new CommandeException("usage : " + getUsage());
        }
        String mot = args[debut];
        String chemin = args[debut + 1];
        File fichier;
        try {
            fichier = shell.resolve(chemin);
        } catch (IOException e) {
            throw new CommandeException("Erreur lors d la realisation de chemin");
        }
        if (fichier == null) {
            throw new CommandeException("Acces interdit en de dehors de la racine");
        }
        if (!fichier.exists()) {
            throw new CommandeException("fichier introuvable : " + chemin);
        }
        if (!fichier.isFile()) {
            throw new CommandeException("pas un fichier : " + chemin);
        }

        List<String> lignes;
        try {
            lignes = Files.readAllLines(fichier.toPath());
        } catch (IOException e) {
            throw new CommandeException("Erreur dans la lecture");
        }
        int nombre = 0;
        for (int i = 0; i < lignes.size(); i++) {
            if (contient(lignes.get(i), mot, ignorer)) {
                sortie.add(String.format("%3d: %s", i + 1, lignes.get(i)));
                nombre++;
            }
        }
        sortie.add(nombre + " ligne(s)");
        return sortie;
    }
}
