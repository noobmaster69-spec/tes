public class MainClass {
    public static void main(String[] args) {
       
        System.out.println("====DATA MAHASISWA====");
        Mahasiswa m = new Mahasiswa("FANATHA REMO", 19, "5002251170", 2025);
        m.infoMahasiswa();
        System.out.println("");
        System.out.println("====DATA DOSEN====");
        Dosen d = new Dosen("MOHAMMAD IQBAL Ph.D", 40, 198501, "Lab PMBD", "ALPRO II");
        d.infoDosen();
        System.out.println("");
        System.out.println("====DATA TEKNISI====");
        Teknisi t = new Teknisi("Joko", 30, 199505, "SKPB", "Admin Jaringan");
        t.infoTeknisi();
    }
}

public class Orang {
    protected String nama;
    protected int usia;

    public Orang(String n, int u) {
        this.nama = n;
        this.usia = u;
    }

    public void info() {
        System.out.println("Nama : " + nama);
        System.out.println("Usia : " + usia + " tahun");
    }
}

public class Mahasiswa extends Orang {
    protected String NRP;
    protected int angkatan;

    public Mahasiswa(String nama, int usia, String nrp, int angk) {
        super(nama, usia);
        this.NRP = nrp;
        this.angkatan = angk;
    }

    public void infoMahasiswa() {
        info(); 
        System.out.println("NRP  : " + NRP);
        System.out.println("Angk : " + angkatan);
    }
}

public class Pegawai extends Orang {
    protected int NIP;
    protected String ruangan;

    public Pegawai(String nama, int usia, int nip, String rg) {
        super(nama, usia);
        this.NIP = nip;
        this.ruangan = rg;
    }

    public void infoPegawai() {
        info(); 
        System.out.println("NIP  : " + NIP);
        System.out.println("Unit : " + ruangan);
    }
}

public class Dosen extends Pegawai {
    protected String matakuliah;

    public Dosen(String nama, int usia, int nip, String ktr, String mk) {
        super(nama, usia, nip, ktr);
        this.matakuliah = mk;
    }

    public void infoDosen() {
        infoPegawai();
        System.out.println("Ajar : " + matakuliah);
    }
}

public class Teknisi extends Pegawai {
    protected String tugas;

    public Teknisi(String nama, int usia, int nip, String ktr, String tgs) {
        super(nama, usia, nip, ktr);
        this.tugas = tgs;
    }

    public void infoTeknisi() {
        infoPegawai();
        System.out.println("Job  : " + tugas);
    }
}
