package com.example.newsapp.fragments

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.newsapp.R
import com.example.newsapp.adapters.TeslaNewsAdapter
import androidx.lifecycle.Observer
import com.example.newsapp.databinding.FragmentAndroidBinding
import com.example.newsapp.databinding.FragmentTeslaBinding
import com.example.newsapp.viewModel.HomeViewModel


class androidFragment : Fragment() {
    private lateinit var binding: FragmentAndroidBinding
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
        binding = FragmentAndroidBinding.inflate(inflater, container, false)
        return binding.root
    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel.getNews("android")
        observeNews()


    }

    private fun observeNews() {
        viewModel.observeNewsLiveData().observe(viewLifecycleOwner, Observer
        { NewsResponse ->
            val article = NewsResponse.articles ?: emptyList()
            Log.d("ITEEMMSs" , article.count().toString())
          //  adapter = TeslaNewsAdapter(article)

            binding.newsRecyclerView.adapter = adapter
            binding.newsRecyclerView.layoutManager = LinearLayoutManager(requireContext())

        })
    }

}


