package com.example.submissionsuitmedia.Adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.submissionsuitmedia.Data.UserData
import com.example.submissionsuitmedia.databinding.UserListBinding

class UserAdapter : RecyclerView.Adapter<UserAdapter.UserViewHolder>() {

    private val listUser = ArrayList<UserData>()

    private var onItemClickCallback: ((String) -> Unit)? = null

    fun setOnItemClickCallback(onItemClick: (String) -> Unit) {
        this.onItemClickCallback = onItemClick

    }

    fun setList(users: List<UserData>) {
        listUser.clear()
        listUser.addAll(users)
        notifyDataSetChanged()
    }

    fun addList(users: List<UserData>) {
        val startPosition = listUser.size
        listUser.addAll(users)
        notifyItemRangeInserted(startPosition, users.size)
    }

    inner class UserViewHolder(private val binding: UserListBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(user: UserData) {
            binding.tvUsername.text = "${user.firstName} ${user.lastName}"
            binding.tvEmail.text = user.email

            Glide.with(itemView.context)
                .load(user.avatar)
                .circleCrop()
                .into(binding.circleImageView)

            itemView.setOnClickListener {
                onItemClickCallback?.invoke("${user.firstName} ${user.lastName}")
            }
        }
    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): UserAdapter.UserViewHolder {
        val binding = UserListBinding.inflate(LayoutInflater.from(parent.context),parent,false)
        return UserViewHolder(binding)
    }

    override fun onBindViewHolder(holder: UserAdapter.UserViewHolder, position: Int) {
        holder.bind(listUser[position])
    }

    override fun getItemCount(): Int = listUser.size


}


