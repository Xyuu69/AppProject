package com.hadezacademy.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.hadezacademy.R
import com.hadezacademy.adapters.NewsAdapter
import com.hadezacademy.utils.MockDataManager

class NewsFragment : Fragment() {

    private lateinit var rvNews: RecyclerView
    private lateinit var newsAdapter: NewsAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_news, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        rvNews = view.findViewById(R.id.rv_news)
        setupRecyclerView()
    }

    private fun setupRecyclerView() {
        val newsList = MockDataManager.getNewsList()
        newsAdapter = NewsAdapter(newsList)

        rvNews.layoutManager = LinearLayoutManager(requireContext())
        rvNews.adapter = newsAdapter
    }
}
