package com.hadezacademy.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.hadezacademy.R
import com.hadezacademy.adapters.ModuleAdapter
import com.hadezacademy.utils.MockDataManager

class ModuleFragment : Fragment() {

    private lateinit var rvModules: RecyclerView
    private lateinit var moduleAdapter: ModuleAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_modules, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        rvModules = view.findViewById(R.id.rv_modules)
        setupRecyclerView()
    }

    private fun setupRecyclerView() {
        val moduleList = MockDataManager.getModuleList()
        moduleAdapter = ModuleAdapter(moduleList)

        rvModules.layoutManager = LinearLayoutManager(requireContext())
        rvModules.adapter = moduleAdapter
    }
}
