package Tp7V2;

import java.util.List;

public abstract class CommandeAbstraite implements Commande {

    protected String name;
    protected String usage;
    protected String description;

    public CommandeAbstraite(String name, String usage, String description) {
        this.name = name;
        this.usage = usage;
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public String getUsage() {
        return usage;
    }

    public String getDescription() {
        return description;
    }

    // chaque commande doit définir son propre comportement
    public abstract List<String> execute(String[] args, List<String> entree, Shell shell) throws CommandeException;
}
