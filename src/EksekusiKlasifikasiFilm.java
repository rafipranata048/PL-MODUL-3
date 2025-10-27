import java.util.Scanner;

/**
 *  Kelas  EksekusiKlasifikasiFilm berfungsi sebagai titik awal
 *   program untuk melakukan klasifikasi film berdasarkan input pengguna.
 *
 *   <p>Program ini akan meminta pengguna untuk memasukkan data film berupa
 *   judul, tahun rilis, rating, dan genre, kemudian akan menampilkan hasil
 *   klasifikasi berdasarkan kategori rating dan status usia film.</p>
 *
 *   Jika data yang dimasukkan tidak valid (misalnya rating di luar 0–10 atau
 *   tahun rilis tidak wajar), maka akan muncul pesan kesalahan melalui
 *   {IllegalArgumentException}.
 *
 */
public class EksekusiKlasifikasiFilm {

    /**
     *  Metode utama yang mengeksekusi program klasifikasi film.
     *      *
     *      * Metode ini menggunakan {@link java.util.Scanner} untuk menerima input
     *      * dari pengguna, membuat objek Film , dan menampilkan hasil
     *      * klasifikasi film ke konsol.
     * @param args argumen baris perintah tidak digunakan
     */

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Klasifikasi Genre Film");

        try {
            System.out.print("Masukan Judul Film: ");
            String judul = scanner.nextLine();
            System.out.print("Masukan Tahun Rilis: ");
            int tahunRilis = scanner.nextInt();
            System.out.print("Masukan Rating (1,0 - 10,0): ");
            double rating = scanner.nextDouble();
            scanner.nextLine();
            System.out.print("Masukan Genre Film: ");
            String genre = scanner.nextLine();

            Film filmBaru = new Film(judul, tahunRilis, rating, genre);

            System.out.println(filmBaru);

        }catch (IllegalArgumentException e){
            System.err.println("Gagal membuat objek film: " + e.getMessage());
        }catch (Exception e){
            System.err.println("Terjadi Kesalahan Input Data. ");
        }finally {
            scanner.close();
        }
        System.out.println("FILM BERHASIL DITAMBAHKAN !!!");
    }
}
