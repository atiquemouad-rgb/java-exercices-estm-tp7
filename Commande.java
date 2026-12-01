package Tp7V2;

import java.util.List;

public interface Commande {
    String getName();
    String getUsage();
    String getDescription();
    // entree : les lignes envoyées par la commande précédente du pipe (null si la commande est la première)
    // retour : les lignes produites par la commande (jamais null)
    List<String> execute(String[] args, List<String> entree, Shell shell) throws CommandeException;
}
