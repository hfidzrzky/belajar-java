package pertemuan7;

public class MovieTicket {
    private String title;
    private double price;
    private int ticketCount;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(int price) {
        if(price >= 0) {
            this.price = price;
        } else {
            System.out.println("Error: Harga tiket tidak boleh negatif!");
        }
    }

    public int getTicketCount() {
        return ticketCount;
    }

    public void setTicketCount(int ticketCount) {
        if(ticketCount > 0) {
            this.ticketCount = ticketCount;
        } else {
            System.out.println("Error: Jumlah tiket minimum adalah 1!");
        }
    }

    public double calculateTotal() {
        return price * ticketCount;
    }

    public static void main(String[] args) {
        MovieTicket ticket = new MovieTicket();

        ticket.setTitle("KHOAS THE MOVIE");
        ticket.setPrice(15000);
        ticket.setTicketCount(5);

        System.out.println("===== Detail Pemesanan Platform Sinemus =====");
        System.out.printf("Film         : %s %n", ticket.getTitle());
        System.out.printf("Harga        : %s %n", ticket.getPrice());
        System.out.printf("Kuantitas    : %s %n", ticket.getTicketCount());
        System.out.printf("Total        : %s %n", ticket.calculateTotal());
        System.out.println("=============================================");

        System.out.println("\n----- Uji Validasi Setter -----");
        ticket.setTicketCount(-5);
        ticket.setPrice(-10000);
    }
}
