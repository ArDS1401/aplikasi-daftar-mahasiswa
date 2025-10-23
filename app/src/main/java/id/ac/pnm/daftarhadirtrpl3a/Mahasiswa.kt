package id.ac.pnm.daftarhadirtrpl3a

data class Mahasiswa (
    val nama: String,
    val nim: String,
    val status: Status
)

enum class Status(val keterangan: String) {
    HADIR("Hadir"),
    IZIN("Izin"),
    SAKIT("Sakit"),
    ALPA("Alpa")
}
