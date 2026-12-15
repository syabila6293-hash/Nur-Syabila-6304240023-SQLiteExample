package com.example.sqliteexample

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.sqliteexample.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var studentDBHelper: StudentDBHelper
    private lateinit var studentAdapter: StudentAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        studentDBHelper = StudentDBHelper(this)

        // Menyiapkan RecyclerView
        studentAdapter = StudentAdapter(arrayListOf()) { student ->
            val intent = Intent(this, UpdateActivity::class.java)
            intent.putExtra("student", student)
            startActivity(intent)
        }

        binding.rvStudents.layoutManager = LinearLayoutManager(this)
        binding.rvStudents.adapter = studentAdapter

        // Tombol pencarian mahasiswa
        binding.btnCari.setOnClickListener {
            val nama = binding.etNama.text.toString().trim()

            if (nama.isEmpty()) {
                Toast.makeText(
                    this,
                    "Silakan masukkan nama terlebih dahulu!",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            val students = studentDBHelper.searchStudentByName(nama)

            studentAdapter.updateData(students)

            binding.tvHasilPencarian.text =
                "Ditemukan ${students.size} mahasiswa"
        }

        // Tombol tambah mahasiswa
        binding.btnTambah.setOnClickListener {
            startActivity(
                Intent(this, CreateActivity::class.java)
            )
        }

        // Refresh daftar mahasiswa
        binding.swipeRefresh.setOnRefreshListener {
            loadAllData()
        }
    }

    private fun loadAllData() {
        val students = studentDBHelper.readStudents()

        studentAdapter.updateData(students)

        binding.tvHasilPencarian.text =
            "Total ${students.size} mahasiswa"

        binding.swipeRefresh.isRefreshing = false
    }

    override fun onResume() {
        super.onResume()
        loadAllData()
    }

    override fun onDestroy() {
        studentDBHelper.close()
        super.onDestroy()
    }
}
