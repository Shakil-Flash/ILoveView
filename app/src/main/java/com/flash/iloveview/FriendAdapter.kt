package com.flash.iloveview

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.flash.iloveview.Friend
import com.flash.iloveview.databinding.ItemsBinding




class FriendAdapter(
    private val friendList: List<Friend>
): RecyclerView.Adapter<FriendAdapter.FriendViewHolder>() {
    inner class FriendViewHolder(val binding: ItemsBinding):
            RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FriendViewHolder {
        val binding = ItemsBinding.inflate(LayoutInflater.from(parent.context),parent, false)
        return FriendViewHolder(binding)
    }


    override fun onBindViewHolder(holder: FriendViewHolder, position: Int) {
        val friend = friendList[position]
        holder.binding.nameTv.text = friend.name
        holder.binding.messageTv.text = friend.message
        holder.binding.circleImg.setImageResource(friend.image)

        }

    override fun getItemCount(): Int = friendList.size
}


