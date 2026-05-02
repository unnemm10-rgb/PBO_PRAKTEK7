public class Main {
    public static void main(String[] args) {
        StudentRegistration reg = new StudentRegistration();

        try {
            // Uji coba sukses
            reg.register("Budi", 20);

            // Uji coba nama kosong
            reg.register("", 22);

            // Uji coba umur di bawah 16
            reg.register("Siti", 15);

        } catch (InvalidNameException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (InvalidAgeException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
