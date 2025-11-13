package com.example.newsapp.adapters

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.example.newsapp.fragments.androidFragment
import com.example.newsapp.fragments.samsungFragment
import com.example.newsapp.fragments.teslaFragment

class ViewPagerAdapter(activity: FragmentActivity) : FragmentStateAdapter(activity) {
    override fun getItemCount(): Int =3

    override fun createFragment(position: Int): Fragment {
       return when(position){
           0 -> teslaFragment()
           1 -> samsungFragment()
           2 -> androidFragment()
           else -> teslaFragment()
       }
    }
}