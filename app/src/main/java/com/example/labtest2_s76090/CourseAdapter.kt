package com.example.labtest2_s76090

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.labtest2_s76090.databinding.ItemCourseBinding

class CourseAdapter(
    private val items: List<Course>,
    private val onClick: (Course) -> Unit
) : RecyclerView.Adapter<CourseAdapter.CourseViewHolder>() {

    class CourseViewHolder(val binding: ItemCourseBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CourseViewHolder {
        val binding = ItemCourseBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CourseViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CourseViewHolder, position: Int) {
        val course = items[position]
        holder.binding.textCode.text = course.code
        holder.binding.textName.text = course.name
        holder.binding.textCredits.text = holder.itemView.context.getString(R.string.credit_hours, course.credits)
        holder.binding.root.setOnClickListener { onClick(course) }
    }

    override fun getItemCount(): Int = items.size
}
