/**
 * Kelas  merepresentasikan sebuah film dengan atribut
 *  * judul, tahun rilis, rating, dan genre.
 *  * Kelas ini juga menyediakan metode untuk menentukan kategori rating
 *  * dan status usia film (modern atau jadul).
 */
class Film {
    private static final int batas_tahun_klasik = 2000;

    private final String judul;
    private final int tahunRilis;
    private final double rating;
    private final String genre;

    /**
     *
     * @param judul judul film
     * @param tahunRilis tahun rilis film tidak boleh lebih dari sama dengan 1945
     * @param rating nilai rating film (0.0 - 10.00)
     * @param genre jenis genre film cth : aksi,drama, komedi
     * @throws IllegalArgumentException menandakan jika tahun dan rating film tidak valid.
     */
    public Film(String judul, int tahunRilis, double rating, String genre) {
        if (tahunRilis <= 1945 || rating < 0.0 || rating > 10.0) {
            throw new IllegalArgumentException("Data film tidak valid, periksa tahun dan rating!.");
        }

        this.judul = judul;
        this.tahunRilis = tahunRilis;
        this.rating = rating;
        this.genre = genre;
    }

    /**
     * Menentukan kategori film berdasarkan rating yang di input
     * @return String kategori "Sangat Rekomendasi", "Rekomendasi", "Biasa saja", atau "Jelek".
     */
    public String getKategoriRating() {
        if (rating >= 8.5) {
            return "Sangat Rekomendasi.";
        }else if ((rating >= 7.0)){
            return "Rekomendasi.";
        }else if (rating >= 5.0){
            return "Biasa saja";
        }else {
            return "Jelek";
        }
    }

    /**
     * Menentukan film yg dimasukan termasuk jadul atau modern
     * @return Jadul jika yang dimasukan film tahun dibawah 2000
     */

    public String getStatusUsia(){
        if (tahunRilis < batas_tahun_klasik){
            return "Jadul";
        }else {
            return "Modern";
        }
    }

    /**
     * Mengembalikan String berdasarkan informasi yang dimasukan user
     * @return String String berisi judul, tahun, genre, rating, kategori rating, dan status usia film.
     */

    @Override
    public String toString(){
        String output = "";
        output += "Hasil Klasifikasi Genre Film: ";
        output += "\nJudul: " + this.judul + "("+ this.tahunRilis + ")";
        output += "\nGenre: " + this.genre;
        output += "\nRating: " + String.format("%.1f", this.rating);
        output += "\nKategori Rating: " + getKategoriRating();
        output += "\nStatus Usia Film: " + getStatusUsia();
        return output;

    }

}