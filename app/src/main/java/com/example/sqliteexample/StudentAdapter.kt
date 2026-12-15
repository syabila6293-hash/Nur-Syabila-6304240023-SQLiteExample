package com.example.sqliteexample

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.sqliteexample.databinding.ItemListStudentBinding

class StudentAdapter(
    private val students: ArrayList<StudentModel>,
    private val onClick: (StudentModel) -> Unit
) : RecyclerView.Adapter<StudentAdapter.StudentViewHolder>() {

    inner class StudentViewHolder(
        private val binding: ItemListStudentBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(student: StudentModel) {
            binding.tvNIM.text = student.nim
            binding.tvNama.text = student.name

            binding.root.setOnClickListener {
                onClick(student)
            }
        }
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): StudentViewHolder {
        val binding = ItemListStudentBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return StudentViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: StudentViewHolder,
        position: Int
    ) {
        holder.bind(students[position])
    }

    override fun getItemCount(): Int = students.size

    fun updateData(newStudents: List<StudentModel>) {
        students.clear()
        students.addAll(newStudents)
        notifyDataSetChanged()
    }
}
