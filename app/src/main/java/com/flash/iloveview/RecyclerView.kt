package com.flash.iloveview

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.flash.iloveview.databinding.ActivityRecyclerViewBinding

class RecyclerView : AppCompatActivity() {
    private lateinit var binding: ActivityRecyclerViewBinding
    private lateinit var friendAdapter: FriendAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityRecyclerViewBinding.inflate(layoutInflater)
        setContentView(binding.root)


        val friendList = listOf(
            Friend("Aminul Islam Munna", "I'm a good Teacher", R.drawable.sir),
            Friend("Aminul Islam Munna", "I'm a good Teacher...!", R.drawable.img),
            Friend("Aminul Islam Munna", "I'm a good Teacher...!", R.drawable.sir),
            Friend("Aminul Islam Munna", "I'm a good Teacher", R.drawable.sir),
            Friend("Aminul Islam Munna", "I'm a good Teacher...!", R.drawable.img),
            Friend("Aminul Islam Munna", "I'm a good Teacher...!", R.drawable.sir),
            Friend("Aminul Islam Munna", "I'm a good Teacher", R.drawable.sir),
            Friend("Aminul Islam Munna", "I'm a good Teacher...!", R.drawable.img),
            Friend("Aminul Islam Munna", "I'm a good Teacher...!", R.drawable.sir),
            Friend("Aminul Islam Munna", "I'm a good Teacher", R.drawable.sir),
            Friend("Aminul Islam Munna", "I'm a good Teacher...!", R.drawable.img),
            Friend("Aminul Islam Munna", "I'm a good Teacher...!", R.drawable.sir),
            Friend("Aminul Islam Munna", "I'm a good Teacher", R.drawable.sir),
            Friend("Aminul Islam Munna", "I'm a good Teacher...!", R.drawable.sir),
            Friend("Aminul Islam Munna", "I'm a good Teacher...!", R.drawable.sir),
            Friend("Aminul Islam Munna", "I'm a good Teacher", R.drawable.sir),
            Friend("Aminul Islam Munna", "I'm a good Teacher...!", R.drawable.img),
            Friend("Aminul Islam Munna", "I'm a good Teacher...!", R.drawable.sir),
            Friend("Aminul Islam Munna", "I'm a good Teacher", R.drawable.sir),
            Friend("Aminul Islam Munna", "I'm a good Teacher...!", R.drawable.img),
            Friend("Aminul Islam Munna", "I'm a good Teacher...!", R.drawable.sir),
            Friend("Aminul Islam Munna", "I'm a good Teacher", R.drawable.sir),
            Friend("Aminul Islam Munna", "I'm a good Teacher...!", R.drawable.sir),
            Friend("Aminul Islam Munna", "I'm a good Teacher...!", R.drawable.sir),
            Friend("Aminul Islam Munna", "I'm a good Teacher", R.drawable.sir),
            Friend("Aminul Islam Munna", "I'm a good Teacher...!", R.drawable.sir),
            Friend("Aminul Islam Munna", "I'm a good Teacher...!", R.drawable.sir),
            Friend("Aminul Islam Munna", "I'm a good Teacher", R.drawable.sir),
            Friend("Aminul Islam Munna", "I'm a good Teacher...!", R.drawable.sir),
            Friend("Aminul Islam Munna", "I'm a good Teacher...!", R.drawable.sir),
            Friend("Aminul Islam Munna", "I'm a good Teacher", R.drawable.sir),
            Friend("Aminul Islam Munna", "I'm a good Teacher...!", R.drawable.sir),
            Friend("Aminul Islam Munna", "I'm a good Teacher...!", R.drawable.sir),
            Friend("Aminul Islam Munna", "I'm a good Teacher", R.drawable.sir),
            Friend("Aminul Islam Munna", "I'm a good Teacher...!", R.drawable.sir),
            Friend("Aminul Islam Munna", "I'm a good Teacher...!", R.drawable.sir),
            Friend("Aminul Islam Munna", "I'm a good Teacher", R.drawable.sir),
            Friend("Aminul Islam Munna", "I'm a good Teacher...!", R.drawable.sir),
            Friend("Aminul Islam Munna", "I'm a good Teacher...!", R.drawable.sir),
        )

        friendAdapter = FriendAdapter(friendList)
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = friendAdapter
    }
}