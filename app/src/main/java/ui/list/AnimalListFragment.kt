package com.example.billetera.ui.list

import android.os.Bundle
import android.view.View
import android.widget.ProgressBar
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.billetera.R
import com.example.billetera.util.Resource

class AnimalListFragment : Fragment(R.layout.fragment_animal_list) {

    private val viewModel: AnimalListViewModel by viewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val recyclerView = view.findViewById<RecyclerView>(R.id.recyclerAnimals)
        val progressBar = view.findViewById<ProgressBar>(R.id.progressBar)
        val tvError = view.findViewById<TextView>(R.id.tvError)

        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        viewModel.animalsState.observe(viewLifecycleOwner) { state ->
            when (state) {
                is Resource.Loading -> {
                    progressBar.visibility = View.VISIBLE
                    tvError.visibility = View.GONE
                }
                is Resource.Success -> {
                    progressBar.visibility = View.GONE
                    recyclerView.adapter = AnimalAdapter(state.data) { animal ->
                        val bundle = Bundle().apply {
                            putInt("animalId", animal.id)
                            putString("animalName", animal.nombre)
                        }
                        findNavController().navigate(
                            R.id.action_animalListFragment_to_animalDetailFragment,
                            bundle
                        )
                    }
                }
                is Resource.Error -> {
                    progressBar.visibility = View.GONE
                    tvError.visibility = View.VISIBLE
                    tvError.text = state.message
                }
            }
        }
    }
}