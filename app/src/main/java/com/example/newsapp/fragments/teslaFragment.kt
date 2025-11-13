package com.example.newsapp.fragments

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.bumptech.glide.Glide
import com.example.newsapp.R
import com.example.newsapp.activities.webView
import com.example.newsapp.adapters.NewsListener
import com.example.newsapp.adapters.TeslaNewsAdapter
import com.example.newsapp.databinding.FragmentTeslaBinding
import com.example.newsapp.pojo.Article
import com.example.newsapp.pojo.NewsResponse
import com.example.newsapp.viewModel.HomeViewModel


class teslaFragment : Fragment() {
    private lateinit var binding: FragmentTeslaBinding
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
        binding = FragmentTeslaBinding.inflate(inflater, container, false)
        return binding.root
    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel.getNews("tesla")
        observeNews()



    }



    private fun observeNews() {
        viewModel.observeNewsLiveData().observe(viewLifecycleOwner, Observer
        { NewsResponse ->
            val article = NewsResponse.articles ?: emptyList()
            adapter = TeslaNewsAdapter(article , object : NewsListener {
                override fun onNewsClick(article: Article) {
                    val intent = Intent(requireContext(), webView::class.java)
                    intent.putExtra("url", article.url)
                    startActivity(intent)
                }

                override fun onTitleClick(title: String) {
                    Toast.makeText(requireContext(), title, Toast.LENGTH_SHORT).show()
                }
            })


            binding.newsRecyclerView.adapter = adapter
            binding.newsRecyclerView.layoutManager = LinearLayoutManager(requireContext())



        })
    }

}


//
//    override fun onCreateView(
//        inflater: LayoutInflater, container: ViewGroup?,
//        savedInstanceState: Bundle?
//    ): View? {
//        binding = FragmentTeslaBinding.inflate(inflater, container, false)
//        return binding.root
//    }
//
//    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
//        super.onViewCreated(view, savedInstanceState)
//    viewModel= ViewModelProvider(this)[HomeViewModel::class.java]
//
//        viewModel.newsLiveData.observe(viewLifecycleOwner) { newsResponse ->
//            val article=newsResponse.articles ?: emptyList()
//            Log.d("TeslaFragment", "Articles size: ${article.size}")
//            val adapter = TeslaNewsAdapter(article)
//            binding.newsRecyclerView.adapter = adapter
//        }
//        viewModel.getNews("tesla")
//
//
//    }
//
//    override fun onDestroyView() {
//        super.onDestroyView()
//        _binding = null
//    }
//
//
//}