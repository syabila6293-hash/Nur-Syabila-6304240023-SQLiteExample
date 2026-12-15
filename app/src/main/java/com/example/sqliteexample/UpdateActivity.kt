package com.example.sqliteexample

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.sqliteexample.databinding.ActivityUpdateBinding

class UpdateActivity : AppCompatActivity() {

    private lateinit var binding: ActivityUpdateBinding
    private lateinit var studentDBHelper: StudentDBHelper
    private lateinit var student: StudentModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityUpdateBinding.inflate(layoutInflater)
        setContentView(binding.root)

        studentDBHelper = StudentDBHelper(this)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        binding.toolbar.setNavigationOnClickListener {
            finish()
        }

        // Menerima data mahasiswa dari MainActivity
        val selectedStudent = intent.getParcelableExtra<StudentModel>("student")

        if (selectedStudent == null) {
            Toast.makeText(
                this,
                "Data mahasiswa tidak ditemukan!",
                Toast.LENGTH_SHORT
            ).show()
            finish()
            return
        }

        student = selectedStudent

        // Menampilkan data mahasiswa
        binding.etNIM.setText(student.nim)
        binding.etNama.setText(student.name)
        binding.etUmur.setText(student.age)

        // NIM tidak dapat diubah
        binding.etNIM.isEnabled = false

        binding.btnUpdate.setOnClickListener {
            updateStudent()
        }

        binding.btnHapus.setOnClickListener {
            confirmDelete()
        }
    }

    private fun updateStudent() {
        val nim = binding.etNIM.text.toString()
        val name = binding.etNama.text.toString()
        val age = binding.etUmur.text.toString()

        if (name.isEmpty() || age.isEmpty()) {
            Toast.makeText(
                this,
                "Silakan masukkan nama dan umur!",
                Toast.LENGTH_SHORT
            ).show()
            return
        }

        val updatedStudent = StudentModel(
            nim = nim,
            name = name,
            age = age
        )

        val updateCount = studentDBHelper.updateStudent(updatedStudent)

        if (updateCount > 0) {
            Toast.makeText(
                this,
                "Data mahasiswa berhasil diperbarui!",
                Toast.LENGTH_SHORT
            ).show()
            finish()
        } else {
            Toast.makeText(
                this,
                "Data mahasiswa gagal diperbarui!",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    private fun confirmDelete() {
        AlertDialog.Builder(this)
            .setTitle("Konfirmasi Hapus Data")
            .setMessage("Apakah Anda yakin ingin menghapus data mahasiswa ini?")
            .setPositiveButton("Ya") { _, _ ->

                val deleteCount = studentDBHelper.deleteStudent(student.nim)

                if (deleteCount > 0) {
                    Toast.makeText(
                        this,
                        "Data mahasiswa berhasil dihapus!",
                        Toast.LENGTH_SHORT
                    ).show()
                    finish()
                } else {
                    Toast.makeText(
                        this,
                        "Data mahasiswa gagal dihapus!",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
            .setNegativeButton("Tidak", null)
            .show()
    }

    override fun onDestroy() {
        studentDBHelper.close()
        super.onDestroy()
    }
}
