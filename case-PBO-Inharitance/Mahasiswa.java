public class Mahasiswa {
    protected String nim;
    protected String nama;

    public void setDataMahasiswa(String nim, String nama) {
        this.nim = nim;
        this.nama =nama;
    }
    
    public void tampilMahasiswa(){
        System.out.println("NIM ; " + nim);
        System.out.println("nama : " + nama);
    }
}