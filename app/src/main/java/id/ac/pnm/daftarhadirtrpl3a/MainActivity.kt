package id.ac.pnm.daftarhadirtrpl3a

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val textViewUserName = findViewById<TextView>(R.id.textView)
        val email: String = intent.getStringExtra("username") ?: ""
        textViewUserName.text = "Hello, $email"

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerViewMahasiswa)
        recyclerView.layoutManager = LinearLayoutManager(this) 
        recyclerView.adapter = MahasiswaAdapter(getMahasiswa())
        
        
    }

    fun getMahasiswa(): List<Mahasiswa> {
        val data = mutableListOf<Mahasiswa>()
        data.add(
            Mahasiswa(
                "ALAN HERVA IKHSAN SAPUTRA",
                "244311001", Status.HADIR
            )
        )

        data.add(
            Mahasiswa(
                "ALVIAN DWIKY PUTRA SANTOSO",
                "244311002", Status.HADIR
            )
        )

        data.add(
            Mahasiswa(
                "ALVINA NUR LAILA ANGGRAINI",
                "244311003", Status.HADIR
            )
        )

        data.add(
            Mahasiswa(
                "ANGGI WAHYU SAPUTRA",
                "244311004", Status.HADIR
            )
        )

        data.add(
            Mahasiswa(
                "ARIE DWI SULISTYO",
                "244311005", Status.HADIR
            )
        )

        data.add(
            Mahasiswa(
                "AZZA AULIYAUL FITRI",
                "244311006", Status.HADIR
            )
        )

        data.add(
            Mahasiswa(
                "DAVIN RAFAEL SURYATMOKO",
                "244311007", Status.HADIR
            )
        )

        data.add(
            Mahasiswa(
                "DEA RIFTYA ANANDA",
                "244311008", Status.HADIR
            )
        )

        data.add(
            Mahasiswa(
                "DHEANDRA KHAIRUNNISA PAMBUDI",
                "244311009", Status.HADIR
            )
        )

        data.add(
            Mahasiswa(
                "DILA ALIF REGITA",
                "244311010", Status.HADIR
            )
        )

        data.add(
            Mahasiswa(
                "DZAKWAN DARIS FAKHRUDDIN",
                "244311011", Status.HADIR
            )
        )

        data.add(
            Mahasiswa(
                "EDWIN NUR CAHYO",
                "244311012", Status.HADIR
            )
        )

        data.add(
            Mahasiswa(
                "ERLANGGA DEANDA CHANDRA SETYA",
                "244311013", Status.HADIR
            )
        )

        data.add(
            Mahasiswa(
                "FATHUR ROSHIN HADDINANTA",
                "244311014", Status.HADIR
            )
        )

        data.add(
            Mahasiswa(
                "JIMLI DWI ASSIDDIQI",
                "244311015", Status.HADIR
            )
        )

        data.add(
            Mahasiswa(
                "JULYO FIRNANDA",
                "244311016", Status.HADIR
            )
        )

        data.add(
            Mahasiswa(
                "KEVIN RAFAEL SURYATMOKO",
                "244311017", Status.HADIR
            )
        )

        data.add(
            Mahasiswa(
                "MUHAMMAD RIFQI MAULANA",
                "244311018", Status.HADIR
            )
        )

        data.add(
            Mahasiswa(
                "MUHAMMAD ROFIQUL ANAM",
                "244311019", Status.HADIR
            )
        )

        data.add(
            Mahasiswa(
                "MUHAMMAD ROSYID RIDLO ABDILLAH",
                "244311020", Status.HADIR
            )
        )

        data.add(
            Mahasiswa(
                "MUHSYAM FAHRIEL SEPTIANSYAH",
                "244311021", Status.HADIR
            )
        )

        data.add(
            Mahasiswa(
                "NADIA TIFARA SIDIQ",
                "244311022", Status.HADIR
            )
        )

        data.add(
            Mahasiswa(
                "PRIMA AFDA MUKHLISAN",
                "244311024", Status.HADIR
            )
        )

        data.add(
            Mahasiswa(
                "RAYYAN AFIF",
                "244311025", Status.HADIR
            )
        )

        data.add(
            Mahasiswa(
                "RIZA HANAFI",
                "244311026", Status.HADIR
            )
        )

        data.add(
            Mahasiswa(
                "SATRIYO WICAKSONO YUNAN MUBAROK",
                "244311027", Status.HADIR
            )
        )

        data.add(
            Mahasiswa(
                "SUQYA ROHMATIN",
                "244311028", Status.HADIR
            )
        )

        data.add(
            Mahasiswa(
                "TAKERU PUTRA NOJIMA",
                "244311029", Status.HADIR
            )
        )

        data.add(
            Mahasiswa(
                "VICKY RIZKYANTO",
                "244311030", Status.HADIR
            )
        )
        return data
    }
}