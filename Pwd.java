package Tp7V2;

import java.util.ArrayList;
import java.util.List;

public class Pwd extends CommandeAbstraite {
    public Pwd() {
        super("pwd", "pwd", "affiche le dossier courant");
    }

    @Override
    public List<String> execute(String[] args, List<String> entree, Shell shell) throws CommandeException {
        if (args.length != 0) {
            throw new CommandeException("Pwd n'accepte pas un fichier");
        }
        List<String> sortie = new ArrayList<>();
        sortie.add(shell.display(shell.current));
        return sortie;
    }
}
