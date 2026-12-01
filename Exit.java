package Tp7V2;

import java.util.ArrayList;
import java.util.List;

public class Exit extends CommandeAbstraite {
    public Exit() {
        super("exit", "exit", "quitte le mini-shell");
    }

    @Override
    public List<String> execute(String[] args, List<String> entree, Shell shell) throws CommandeException {
        if (args.length != 0) {
            throw new CommandeException("Cette commande porte juste un seul argument");
        }
        String reponse = shell.ask("Voulez quitter le programme (o/n)");
        if (reponse.equalsIgnoreCase("o")) {
            shell.start = false;
            return new ArrayList<>();
        }
        shell.start = true;
        return new ArrayList<>();
    }
}
