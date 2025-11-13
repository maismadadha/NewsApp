package com.example.newsapp.fragments

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.Observer

import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.newsapp.R
import com.example.newsapp.adapters.TeslaNewsAdapter
import com.example.newsapp.databinding.FragmentAndroidBinding
import com.example.newsapp.databinding.FragmentSamsungBinding
import com.example.newsapp.databinding.FragmentTeslaBinding
import com.example.newsapp.viewModel.HomeViewModel


class samsungFragment : Fragment() {
    private lateinit var binding: FragmentSamsungBinding
    private lateinit var viewModel: HomeViewModel
    private lateinit var adapter: TeslaNewsAdapter


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        viewModel = ViewModelProvider(this)[HomeViewModel::class.java]
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentSamsungBinding.inflate(inflater, container, false)
        return binding.root
    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel.getNews("samsung")
        observeNews()


    }


    private fun observeNews() {
        viewModel.observeNewsLiveData().observe(viewLifecycleOwner, Observer
        { NewsResponse ->
            val article = NewsResponse.articles ?: emptyList()
         //   adapter = TeslaNewsAdapter(article)

            binding.newsRecyclerView.adapter = adapter
            binding.newsRecyclerView.layoutManager = LinearLayoutManager(requireContext())

        })
    }

}
