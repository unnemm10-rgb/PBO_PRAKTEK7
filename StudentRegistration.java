public class StudentRegistration {

    // Method register dengan validasi
    public void register(String nama, int umur) throws InvalidNameException, InvalidAgeException {
        // Validasi nama kosong
        if (nama.isEmpty()) {
            // Bomb meledak karena nama kosong
            throw new InvalidNameException("Nama tidak boleh kosong!");
        }

        // Validasi umur tidak logis
        if (umur < 16 || umur > 60) {
            // Bomb meledak karena umur tidak memenuhi syarat
            throw new InvalidAgeException("Umur tidak memenuhi syarat Universitas!");
        }

        // Jika lolos validasi
        System.out.println("Pendaftaran Mahasiswa " + nama + " Berhasil!");
    }
}
