public class NilaiMahasiswa extends Mahasiswa {

    private int nilai;
    private String grade;
    private String status;

    public void setNilai(int nilai) {
        this.nilai = nilai;
    }

    public void hitungGrade() {

        if (nilai < 0 || nilai > 100) {
            grade = "Error";
            status = "Input nilai anda salah";
        } 
        else if (nilai >= 80) {
            grade = "A";
            status = "Lulus";
        } 
        else if (nilai >= 70) {
            grade = "B";
            status = "Lulus";
        } 
        else if (nilai >= 60) {
            grade = "C";
            status = "Lulus";
        } 
        else if (nilai >= 50) {
            grade = "D";
            status = "Tidak Lulus";
        } 
        else {
            grade = "E";
            status = "Tidak Lulus";
        }
    }

    public void tampilHasil() {
        tampilMahasiswa();
        System.out.println("Nilai : " + nilai);

        if (grade.equals("Error")) {
            System.out.println(status);
        } else {
            System.out.println("Grade : " + grade);
            System.out.println("Status: " + status);
        }
    }
}