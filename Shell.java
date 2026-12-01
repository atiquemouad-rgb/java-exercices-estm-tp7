package Tp7V2;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Scanner;

public class Shell {
    File root;
    File current;
    boolean start = true;
    LinkedHashMap<String, Commande> commands = new LinkedHashMap<>();
    ArrayList<String> history = new ArrayList<>();
    Scanner scanner = new Scanner(System.in);

    public Shell(File root) throws IOException {
        this.root = root.getCanonicalFile();
        this.current = root.getCanonicalFile();
        add(new Help());
        add(new Ls());
        add(new Cd());
        add(new Mkdir());
        add(new Pwd());
        add(new Cat());
        add(new Touch());
        add(new Rm());
        add(new History());
        add(new Find());
        add(new Grep());
        add(new Exit());
    }

    public void setCurrent(File f) {
        current = f;
    }

    public void add(Commande c) {
        if (c == null) {
            return;
        }
        commands.put(c.getName(), c);
    }

    public File resolve(String path) throws IOException {
        File cible;
        if (path.startsWith("/")) {
            cible = new File(root, path.substring(1)).getCanonicalFile();
        } else {
            cible = new File(current, path).getCanonicalFile();
        }

        if (!cible.toPath().startsWith(root.toPath())) {
            return null;
        }
        return cible;
    }

    public String display(File f) {
        if (f.equals(root)) {
            return "/";
        }
        String relatif = root.toPath().relativize(f.toPath()).toString().replace("\\", "/");
        return "/" + relatif;
    }

    // exécute une ligne : elle peut contenir plusieurs commandes séparées par |
    public void executeLine(String line) throws CommandeException {
        String[] segments = line.split("\\|", -1);
        List<String> sortie = null;           // sortie de la commande précédente
        for (String segment : segments) {
            String texte = segment.trim();
            if (texte.isEmpty()) {
                throw new CommandeException("commande vide dans le pipe");
            }
            String[] table = texte.split("\\s+");
            String key = table[0];
            String[] args = Arrays.copyOfRange(table, 1, table.length);
            Commande c = commands.get(key);
            if (c == null) {
                throw new CommandeException("commande inconnue : " + key + " (tapez help)");
            }
            sortie = c.execute(args, sortie, this);   // la sortie devient l'entrée de la suivante
        }
        // seule la sortie de la dernière commande est affichée
        if (sortie != null) {
            for (String l : sortie) {
                System.out.println(l);
            }
        }
    }

    public String ask(String question) {
        System.out.println(question);
        return scanner.nextLine().trim();
    }

    public void start() {
        System.out.println("Mini-CLI - tapez help pour la liste des commandes");
        String line;
        while (start) {
            System.out.print("mini-cli:" + display(current) + "> ");
            line = scanner.nextLine();
            if (line.trim().isEmpty()) {
                continue;
            }
            history.add(line);

            try {
                executeLine(line);
            } catch (CommandeException e) {
                System.out.println("Erreur : " + e.getMessage());
            }
        }
    }
}
