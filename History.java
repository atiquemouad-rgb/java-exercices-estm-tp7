package Tp7V2;

import java.util.ArrayList;
import java.util.List;

public class History extends CommandeAbstraite {
    public History() {
        super("history", "history", "affiche l'historique des commandes exécutées");
    }

    @Override
    public List<String> execute(String[] args, List<String> entree, Shell shell) throws CommandeException {
        if (args.length > 0) {
            throw new CommandeException("cette commande ne doit pas prendre deux argument");
        }
        List<String> sortie = new ArrayList<>();
        int i = 0;
        for (String line : shell.history) {
            sortie.add(i + " " + line);
            i++;
        }
        return sortie;
    }
}
