package com.gymforu.app.ui.more
 
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.gymforu.app.databinding.FragmentDonationsBinding
import com.google.android.material.snackbar.Snackbar
import com.gymforu.app.R
 
class DonationsFragment : Fragment() {
    private var _binding: FragmentDonationsBinding? = null
    private val binding get() = _binding!!
 
    // *** Replace these with your actual UPI / links ***
    private val UPI_ID = "6303945563@axl"
    private val PAYPAL = "https://paypal.me/ajaylinktopay"
    private val BUY_COFFEE = "https://buymeacoffee.com/yourname"
 
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDonationsBinding.inflate(inflater, container, false)
        return binding.root
    }
 
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
 
        // UPI — opens any UPI app on device
        binding.btnUpi.setOnClickListener {
            val uri = Uri.parse(
                "upi://pay?pa=$UPI_ID&pn=GymForU&tn=SupportDev&am=49&cu=INR")
            val intent = Intent(Intent.ACTION_VIEW, uri)
            // Note: resolveActivity check is legacy, more robust to try-catch or query intent
            try {
                startActivity(intent)
            } catch (e: Exception) {
                showSnack("No UPI app found")
            }
        }
 
        // PayPal
        binding.btnPaypal.setOnClickListener {
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(PAYPAL)))
        }
 
        // Buy Me a Coffee
        binding.btnCoffee.setOnClickListener {
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(BUY_COFFEE)))
        }
 
        // Copy UPI ID
        binding.tvUpiId.setOnLongClickListener {
            val clipboard = requireContext()
                .getSystemService(android.content.Context.CLIPBOARD_SERVICE)
                    as android.content.ClipboardManager
            clipboard.setPrimaryClip(
                android.content.ClipData.newPlainText("UPI", UPI_ID))
            showSnack("UPI ID copied!")
            true
        }
    }
 
    private fun showSnack(msg: String) {
        Snackbar.make(binding.root, msg, Snackbar.LENGTH_SHORT)
            .setAnchorView(requireActivity().findViewById(R.id.bottom_nav))
            .show()
    }
 
    override fun onDestroyView() { super.onDestroyView(); _binding = null }
}
