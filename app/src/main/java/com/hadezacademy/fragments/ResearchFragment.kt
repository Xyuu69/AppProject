package com.hadezacademy.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.hadezacademy.R
import com.hadezacademy.adapters.ResearchAdapter
import com.hadezacademy.utils.MockDataManager

class ResearchFragment : Fragment() {

    private lateinit var rvResearch: RecyclerView
    private lateinit var researchAdapter: ResearchAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_research, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        rvResearch = view.findViewById(R.id.rv_research)
        setupRecyclerView()
    }

    private fun setupRecyclerView() {
        val researchList = MockDataManager.getResearchList()
        researchAdapter = ResearchAdapter(researchList)

        rvResearch.layoutManager = LinearLayoutManager(requireContext())
        rvResearch.adapter = researchAdapter
    }
}
