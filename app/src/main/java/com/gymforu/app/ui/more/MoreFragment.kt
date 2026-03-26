package com.gymforu.app.ui.more
 
import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.gymforu.app.R
import com.gymforu.app.databinding.FragmentMoreBinding
 
class MoreFragment : Fragment(R.layout.fragment_more) {
    private var _binding: FragmentMoreBinding? = null
    private val binding get() = _binding!!
 
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentMoreBinding.bind(view)
 
        binding.btnSettings.setOnClickListener {
            findNavController().navigate(R.id.settingsFragment)
        }
 
        binding.btnDonations.setOnClickListener {
            findNavController().navigate(R.id.donationsFragment)
        }
 
        binding.btnAbout.setOnClickListener {
            // Placeholder for About
        }
    }
 
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
