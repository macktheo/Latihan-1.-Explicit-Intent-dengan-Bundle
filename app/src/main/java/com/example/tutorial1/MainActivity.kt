package com.example.tutorial1

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.CheckBox
import android.widget.EditText
import android.widget.RadioGroup
import android.widget.Spinner
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlin.jvm.java

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Data Spinner
        val spinner = findViewById<Spinner>(R.id.spProdi)
        val prodilist = arrayOf("Teknik Informatika", "Teknik Mesin", "Teknik Mekatronika")

        spinner.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            prodilist
        )
    }

    fun kirimBundle(view: View) {
        // Mengambil input Nama
        val nama = findViewById<EditText>(R.id.etNama).text.toString()

        // Mengambil input Prodi dari Spinner
        val prodi = findViewById<Spinner>(R.id.spProdi).selectedItem.toString()

        // Mengambil input Jenjang dari RadioGroup
        val rgJenjang = findViewById<RadioGroup>(R.id.rgJenjang)
        val jenjang = when (rgJenjang.checkedRadioButtonId) {
            R.id.rbD3 -> "D3"
            R.id.rbD4 -> "D4"
            else -> "Tidak dipilih"
        }

        // Mengambil input Beasiswa dari CheckBox
        val beasiswa = findViewById<CheckBox>(R.id.cbBeasiswa).isChecked

        // Membuat Bundle untuk membungkus data
        val bundle = Bundle().apply {
            putString("NAMA", nama)
            putString("PRODI", prodi)
            putString("JENJANG", jenjang)
            putBoolean("BEASISWA", beasiswa)
        }

        // Berpindah ke ResultActivity sambil membawa data Bundle
        val intent = Intent(this, ResultActivity::class.java)
        intent.putExtras(bundle)
        startActivity(intent)
    }
}