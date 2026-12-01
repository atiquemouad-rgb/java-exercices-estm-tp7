package Tp7V2;

import java.util.ArrayList;
import java.util.List;

public class Help extends CommandeAbstraite {

    public Help() {
        super("help", "help [commande]", "affiche l'aide");
    }

    @Override
    public List<String> execute(String[] args, List<String> entree, Shell shell) throws CommandeException {
        List<String> sortie = new ArrayList<>();
        if (args.length == 1) {
            Commande c = shell.commands.get(args[0]);
            if (c == null) {
                throw new CommandeException("commande inconnue : " + args[0] + " (tapez help)");
            }
            sortie.add(String.format("%-10s %-20s %-10s", c.getName(), c.getUsage(), c.getDescription()));
            return sortie;
        }
        sortie.add("Commades disponibles : ");
        for (Commande c : shell.commands.values()) {
            sortie.add(String.format("%-10s %-20s %-10s", c.getName(), c.getUsage(), c.getDescription()));
        }
        return sortie;
    }
}
