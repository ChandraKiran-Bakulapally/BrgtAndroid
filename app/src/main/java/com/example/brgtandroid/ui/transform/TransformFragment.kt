package com.example.brgtandroid.ui.transform

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.brgtandroid.R
import com.example.brgtandroid.databinding.FragmentTransformBinding

/**
 * Home Fragment for Blue Ribbon Bus replica.
 * Showcases the hero section and welcome message.
 */
class TransformFragment : Fragment() {

    private var _binding: FragmentTransformBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentTransformBinding.inflate(inflater, container, false)
        
        // Handle "Book Now" click
        binding.root.findViewById<View>(R.id.btn_book_now)?.setOnClickListener {
            findNavController().navigate(R.id.nav_booking)
        }

        return binding.root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}