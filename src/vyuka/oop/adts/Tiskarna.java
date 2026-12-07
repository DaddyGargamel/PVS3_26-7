package vyuka.oop.adts;

import java.util.LinkedList;
import java.util.Queue;

public class Tiskarna {

    public static void main(String[] args) {
        // ÚKOL 2: naplnění fronty (add pro první dvě, offer pro zbytek)
        Queue<PrintJob> queue = new LinkedList<>();
        Queue<PrintJob> urgentQueue = new LinkedList<>(); // ÚKOL 7: přednostní fronta
        Queue<PrintJob> done = new LinkedList<>();

        queue.add(new PrintJob("Petr", "Smlouva.pdf", 3, 2));
        queue.add(new PrintJob("Jana", "Report.docx", 8, 3));
        queue.offer(new PrintJob("Karel", "Faktura.pdf", 2, 1));
        queue.offer(new PrintJob("Eva", "Prezentace.pptx", 6, 3));
        queue.offer(new PrintJob("Tomáš", "Poznámky.txt", 4, 1));
        // ÚKOL 7: urgentní úloha jde do urgentní fronty
        urgentQueue.offer(new PrintJob("Šéf", "Nabídka.pdf", 5, 2, true));

        System.out.println("Počet úloh ve frontě: " + (queue.size() + urgentQueue.size()));

        Printer printer = new Printer(12, 30); // málo papíru, ať se doplňuje

        // ÚKOL 3 + 5 + 7: round-robin tisk
        while (!queue.isEmpty() || !urgentQueue.isEmpty()) {
            // urgentní fronta má přednost
            Queue<PrintJob> current = urgentQueue.isEmpty() ? queue : urgentQueue;

            // ÚKOL 5: peek() jen nahlédne, nic neodebere
            System.out.println("Na řadě je: " + current.peek().getOwner());

            PrintJob job = current.poll(); // teď teprve odebereme

            // ÚKOL 4: kontrola zdrojů a případné doplnění
            if (!printer.canPrint(job)) {
                printer.refill();
                System.out.println("  >> Tiskárna doplněna");
            }
            printer.print(job);
            System.out.println("  " + job);

            if (job.isFinished()) {
                System.out.println("  Hotovo: " + job.getDocument());
                done.offer(job);
            } else {
                current.offer(job); // zpět na konec své fronty
            }
        }

        // ÚKOL 6: pořadí dokončení
        System.out.println("\nPořadí dokončení:");
        int poradi = 1;
        while (!done.isEmpty()) {
            System.out.println(poradi + ". " + done.poll());
            poradi++;
        }
        System.out.println("Počet doplnění tiskárny: " + Printer.refillCount);
    }
}

class PrintJob {
    private String owner;
    private String document;
    private int totalPages;
    private int printedPages;
    private int tonerPerPage;
    private boolean urgent; // ÚKOL 7

    public PrintJob(String owner, String document, int totalPages, int tonerPerPage) {
        this(owner, document, totalPages, tonerPerPage, false);
    }

    public PrintJob(String owner, String document, int totalPages, int tonerPerPage, boolean urgent) {
        this.owner = owner;
        this.document = document;
        this.totalPages = totalPages;
        this.tonerPerPage = tonerPerPage;
        this.urgent = urgent;
        this.printedPages = 0;
    }

    public String getOwner() { return owner; }
    public String getDocument() { return document; }
    public int getTotalPages() { return totalPages; }
    public int getPrintedPages() { return printedPages; }
    public int getTonerPerPage() { return tonerPerPage; }
    public boolean isUrgent() { return urgent; }

    public void printOnePage() {
        printedPages++;
    }

    public boolean isFinished() {
        return printedPages >= totalPages;
    }

    @Override
    public String toString() {
        return "PrintJob{" +
                "owner='" + owner + '\'' +
                ", document='" + document + '\'' +
                ", printedPages=" + printedPages + "/" + totalPages +
                (urgent ? ", URGENT" : "") +
                '}';
    }
}

class Printer {
    private int paper;
    private int toner;
    private final int MAX_PAPER;
    private final int MAX_TONER;
    public static int refillCount;

    public Printer(int paper, int toner) {
        this.paper = paper;
        this.toner = toner;
        MAX_PAPER = paper;
        MAX_TONER = toner;
    }

    public boolean canPrint(PrintJob job) {
        return paper >= 1 && toner >= job.getTonerPerPage();
    }

    public void print(PrintJob job) {
        paper--;
        toner -= job.getTonerPerPage();
        job.printOnePage();
    }

    public void refill() {
        paper = MAX_PAPER;
        toner = MAX_TONER;
        refillCount++;
    }
}