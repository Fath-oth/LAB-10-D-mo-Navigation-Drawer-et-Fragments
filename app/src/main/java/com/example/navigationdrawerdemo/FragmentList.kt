package com.example.navigationdrawerdemo

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.fragment.app.Fragment

class FragmentList : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val view = inflater.inflate(R.layout.fragment_list, container, false)
        val listView = view.findViewById<ListView>(R.id.list_view)
        val items = listOf("Élément 1", "Élément 2", "Élément 3", "Élément 4", "Élément 5")
        listView.adapter = ArrayAdapter(requireContext(), android.R.layout.simple_list_item_1, items)
        return view
    }
}
