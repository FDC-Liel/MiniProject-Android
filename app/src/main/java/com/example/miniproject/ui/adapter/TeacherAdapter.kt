package com.example.miniproject.ui.adapter

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import com.example.miniproject.data.model.Teacher
import com.example.miniproject.R
import com.example.miniproject.databinding.ItemTeacherBinding
import com.example.miniproject.ui.view.TeacherDetailActivity
import com.example.miniproject.utils.loadUrl

class TeacherAdapter(
    private var teachers: List<Teacher>
) : RecyclerView.Adapter<TeacherAdapter.TeacherViewHolder>() {

    inner class TeacherViewHolder(val binding: ItemTeacherBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TeacherViewHolder {
        val binding = ItemTeacherBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return TeacherViewHolder(binding)
    }

    override fun onBindViewHolder(holder: TeacherViewHolder, position: Int) {
        val teacher = teachers[position]
        val binding = holder.binding

        // Name and Age
        binding.txtName.text = teacher.nameEng ?: teacher.name
        val ageText = teacher.age?.toString() ?: "--"
        binding.txtAge.text = holder.itemView.context.getString(R.string.teacher_age_format, ageText)

        // Country
        binding.txtCountry.text = teacher.countryName ?: "Unknown"

        // Rating + Lessons + Coin
        binding.txtRating.text = teacher.rating?.toString() ?: "-"
        binding.txtLessons.text = teacher.lessons.toString()
        binding.txtCoins.text = teacher.coin.toString()

        // Profile Image
        binding.imgTeacher.loadUrl(teacher.imageMain, R.drawable.fairytail)

        // Flag image (optional)
        binding.imgFlag.loadUrl(teacher.countryImage, R.drawable.fairytail_flag)

        // Tag visibility
        binding.tagForKids.visibility = if (teacher.suitableForChildrenFlg == 1) View.VISIBLE else View.GONE
        binding.tagDiscount.visibility = if (teacher.callanDiscountFlg) View.VISIBLE else View.GONE

        // Favorite icon state
        binding.btnFavorite.setImageResource(
            if (teacher.favorite == 1) R.drawable.heart_filled_icon
            else R.drawable.heart_icon
        )

        // Click → Open TeacherDetailActivity
        binding.root.setOnClickListener {
            val context = it.context
            val intent = Intent(context, TeacherDetailActivity::class.java).apply {
                putExtra("teacher_name", teacher.nameEng ?: teacher.name)
                putExtra("teacher_country_name", teacher.countryName)
                putExtra("teacher_rating", teacher.rating?.toString())
                putExtra("kid_rating", teacher.kidsRating?.toString())
                putExtra("favorite_count", teacher.favoriteCount.toString())
                putExtra("teacher_lessons", teacher.lessons.toString())
                putExtra("teacher_image", teacher.imageMain)
                putExtra("teacher_country_flag", teacher.countryImage)
                putExtra("teacher_age", teacher.age?.toString())
                putExtra("teacher_message", teacher.messageEng ?: teacher.message)
            }
            context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int = teachers.size

    // ✅ --- START: THE IMPROVED PART ---

    // 1. Create a DiffUtil.Callback class
    private class TeacherDiffCallback(
        private val oldList: List<Teacher>,
        private val newList: List<Teacher>
    ) : DiffUtil.Callback() {

        override fun getOldListSize(): Int = oldList.size
        override fun getNewListSize(): Int = newList.size

        // Called to decide if two items are the same. Use a unique ID.
        override fun areItemsTheSame(oldItemPosition: Int, newItemPosition: Int): Boolean {
            return oldList[oldItemPosition].id == newList[newItemPosition].id
        }

        // Called to decide if the contents of two items are the same.
        override fun areContentsTheSame(oldItemPosition: Int, newItemPosition: Int): Boolean {
            return oldList[oldItemPosition] == newList[newItemPosition]
        }
    }

    // 2. Create the new, efficient updateData function
    fun updateData(newList: List<Teacher>) {
        val diffCallback = TeacherDiffCallback(this.teachers, newList)
        val diffResult = DiffUtil.calculateDiff(diffCallback)

        this.teachers = newList // Update the internal list
        diffResult.dispatchUpdatesTo(this) // Dispatch the specific updates to the adapter
    }

    // --- END: THE IMPROVED PART ---
}